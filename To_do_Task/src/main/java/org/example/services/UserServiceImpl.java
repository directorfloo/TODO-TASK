package org.example.services;

import org.example.data.models.Priority;
import org.example.data.models.Status;
import org.example.data.models.TodoTask;
import org.example.data.models.User;
import org.example.data.repositories.TaskRepository;
import org.example.data.repositories.UserRepository;
import org.example.dtos.requests.*;
import org.example.dtos.responses.*;
import org.example.exceptions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import static org.example.utils.Mapper.*;

@Service
public class UserServiceImpl implements  UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;


    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest request) {

        User users = map(request);
        User savedUser = userRepository.save(users);
        return map(savedUser);

    }


    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        User user = userRepository.findByUserName(request.getUserName());
        if (user == null) {
            throw new InvalidCredentials("Invalid Credentials");
        }

        if (!request.getPassword().equals(user.getPassword())) {
            throw new InvalidCredentials("Invalid Credentials");
        }
        return mapToAuthenticate();

    }


    @Override
    public AddTaskResponse addTask(AddTaskRequest request) {
        TodoTask task = map(request);
        TodoTask savedTask = taskRepository.save(task);
        return mapAddTask(savedTask);
    }

    @Override
    public EditTaskResponse editTask(EditTaskRequest request) {
        Optional<TodoTask> task = taskRepository.findById(request.getTaskId());
        if (!task.isPresent()) {
            throw new TaskNotFound("Task not found");
        }
        if (request.getTaskName() != null && !request.getTaskName().isEmpty()) {
            task.get().setTaskName(request.getTaskName());
        }
        if (request.getTaskDescription() != null && !request.getTaskDescription().isEmpty()) {
            task.get().setTaskDescription(request.getTaskDescription());
        }
        if (request.getPriority() != null && !request.getPriority().isEmpty()) {
            task.get().setPriority(Priority.valueOf(request.getPriority().toUpperCase()));
        }
        if (request.getStatus() != null && !request.getStatus().isEmpty()) {
            task.get().setStatus(Status.valueOf(request.getStatus().toUpperCase()));
        }
        if (request.getTaskType() != null && !request.getTaskType().isEmpty()) {
            task.get().setTaskType(request.getTaskType());
        }
        if (request.getTaskStartTime() != null && !request.getTaskStartTime().isEmpty()) {
            task.get().setTaskStartTime(LocalDateTime.parse(request.getTaskStartTime()));

        }

        if (request.getTaskEndTime() != null && !request.getTaskEndTime().isEmpty()) {
            task.get().setTaskEndTime(LocalDateTime.parse(request.getTaskEndTime()));
        }

        TodoTask editedTask = taskRepository.save(task.get());
        return mapEditTask(editedTask);

    }

    @Override
    public CollaborateResponse collaborate(CollaborateRequest request) {

        User user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new NoEmailFound("Email not found");
        }

        Optional<TodoTask> task = taskRepository.findById(request.getTaskId());
        if (task.isEmpty()) {
            throw new TaskNotFound("Task not found");
        }

        if (task.get().getCollaborators().contains(user)) {
            throw new InvalidCredentials("Invalid Credentials");
        }
        task.get().getCollaborators().add(user);
        taskRepository.save(task.get());
        return mapCollaborate();

    }

    @Override
    public DeleteTaskResponse deleteTask(DeleteTaskRequest request) {
        Optional<TodoTask> task = taskRepository.findById(request.getTaskId());
        if (!task.isPresent()) {
            throw new TaskNotFound("Task not found");
        }
        taskRepository.deleteById(request.getTaskId());
        return mapRemoveTask();
    }

    @Override
    public ViewTaskResponse viewTask(ViewTaskRequest request) {
        Optional<TodoTask> task = taskRepository.findById(request.getTaskId());
        if (!task.isPresent()) {
            throw new TaskNotFound("Task not found");
        }
        return mapViewTask(task.get());
    }

    @Override
    public ViewAllTaskResponse viewAllTask(ViewAllTaskRequest request) {
        Optional<User> user = userRepository.findById(request.getUserId());
        if (!user.isPresent()) {
            throw new UserNotFound("User not found");


        }
        List<TodoTask> tasks = taskRepository.findByOwner(user.get());
        if (tasks.isEmpty()) {
            throw new TaskNotFound("No task found");
        }

        return mapViewAllTask(tasks);


    }

    @Override
    public NotificationServiceResponse notification(NotificationServiceRequest request) {
        LocalDate tomorrow = LocalDate.now().plusDays(1);

        List<TodoTask> tasks = taskRepository.findAll();

        for (TodoTask task : tasks) {

            if (task.getStatus() != Status.COMPLETED &&
                    LocalDateTime.parse(request.getTaskEndTime())
                            .toLocalDate()
                            .equals(tomorrow)) {

                throw new taskNotCompleted(task.getTaskName());
            }

        }
        return mapNotification();
    }
}