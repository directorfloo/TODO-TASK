package org.example.utils;

import org.example.data.models.Priority;
import org.example.data.models.Status;
import org.example.data.models.TodoTask;
import org.example.data.models.User;
import org.example.dtos.requests.AddTaskRequest;
import org.example.dtos.requests.DeleteTaskRequest;
import org.example.dtos.requests.RegisterUserRequest;
import org.example.dtos.responses.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Mapper {

    private static final DateTimeFormatter INPUT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private static final DateTimeFormatter STORAGE_FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");


    public static User map(RegisterUserRequest request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setUserName(request.getUserName());
        user.setConfirmedPassword(request.getConfirmedPassword());
        return user;


    }

    public static RegisterUserResponse map(User savedUser) {
        RegisterUserResponse response = new RegisterUserResponse();
        response.setMessage("Register Successfully");
        response.setUserId(savedUser.getUserId());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setEmail(savedUser.getEmail());
        response.setUserName(savedUser.getUserName());
        return response;

    }

    public static AuthenticationResponse mapToAuthenticate() {
        AuthenticationResponse response = new AuthenticationResponse();
        response.setMessage("Login successfully");
        return response;

    }
    public static TodoTask map(AddTaskRequest request){



        TodoTask task =new TodoTask();

        task.setTaskName(request.getTaskName());
        task.setTaskDescription(request.getTaskDescription());
        task.setStatus(Status.valueOf(request.getStatus().toUpperCase()));
        task.setPriority(Priority.valueOf(request.getPriority().toUpperCase()));
        task.setTaskType(request.getTaskType());
        task.setUserId(request.getUserId());
        task.setTaskStartTime(LocalDateTime.parse(request.getTaskStartTime()));
        task.setTaskEndTime(LocalDateTime.parse(request.getTaskEndTime()));


        return task;

    }
    public  static AddTaskResponse mapAddTask(TodoTask savedTask){
        AddTaskResponse response = new AddTaskResponse();
        response.setTaskId(savedTask.getTaskId());
        response.setTaskName(savedTask.getTaskName());
        response.setTaskDescription(savedTask.getTaskDescription());
        response.setPriority(savedTask.getPriority() +" ");
        response.setStatus(savedTask.getStatus() + " ");
        response.setTaskType(savedTask.getTaskType());
        response.setTaskStartTime(savedTask.getTaskStartTime() +"");
        response.setTaskEndTime(savedTask.getTaskEndTime() + " ");

        return  response;

    }
    public  static CollaborateResponse  mapCollaborate(){
        CollaborateResponse response = new CollaborateResponse();
        response.setMessage("Collaborate Successfully");
        return response;
    }
    public static DeleteTaskResponse mapRemoveTask(){
        DeleteTaskResponse response = new DeleteTaskResponse();
        response.setMessage("Delete Successfully");
        return response;
    }
    public static ViewTaskResponse mapViewTask(TodoTask savedTask){
        ViewTaskResponse response = new ViewTaskResponse();
        response.setTaskName(savedTask.getTaskName());
        response.setTaskDescription(savedTask.getTaskDescription());
        response.setStatus(savedTask.getStatus() + " ");
        response.setPriority(savedTask.getPriority() +" ");
        response.setTaskType(savedTask.getTaskType());
        response.setTaskStartTime(savedTask.getTaskStartTime() + " ");
        response.setTaskEndTime(savedTask.getTaskEndTime() + " ");
        return response;

    }
    public static ViewAllTaskResponse mapViewAllTask(List<TodoTask> tasks) {
        ViewAllTaskResponse response = new ViewAllTaskResponse();
        response.setTasks(tasks);
        return response;
    }
    public static NotificationServiceResponse mapNotification(){
        NotificationServiceResponse response = new NotificationServiceResponse();
        response.setMessage("Do well to complete your tasks");
        return response;
    }
    public static EditTaskResponse mapEditTask(TodoTask editTask){
      EditTaskResponse editTaskResponse = new EditTaskResponse();
        editTaskResponse.setMessage("Edited Successfully");
        editTaskResponse.setTaskName( editTask.getTaskName());
        editTaskResponse.setTaskDescription( editTask.getTaskDescription());
        editTaskResponse.setStatus( editTask.getStatus().toString());
        editTaskResponse.setPriority( editTask.getPriority().toString());
        editTaskResponse.setTaskType( editTask.getTaskType());
        editTaskResponse.setTaskStartTime( editTask.getTaskStartTime() +" ");
        editTaskResponse.setTaskEndTime( editTask.getTaskEndTime() + " ");

      return editTaskResponse;
    }




}