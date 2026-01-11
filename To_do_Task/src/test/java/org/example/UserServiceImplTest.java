package org.example;
import org.example.data.models.Priority;
import org.example.data.models.Status;
import org.example.data.models.TodoTask;
import org.example.data.models.User;
import org.example.data.repositories.TaskRepository;
import org.example.data.repositories.UserRepository;
import org.example.dtos.requests.*;
import org.example.dtos.responses.*;
import org.example.exceptions.InvalidCredentials;
import org.example.exceptions.taskNotCompleted;
import org.example.services.UserService;
import org.example.services.UserServiceImpl;
import org.example.utils.Mapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*; ;


@SpringBootTest(classes = Main.class)

public class UserServiceImplTest {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserService userService;

    @BeforeEach
    void setUp(){

    }
    @Test
    void registerUserTest(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setUserName("johnDoe");
        request.setEmail("johnDoe@gmail.com");
        request.setPassword("John123@");
        request.setConfirmedPassword("John123@");

        User user =Mapper.map(request);
        assertEquals("John", user.getFirstName());
        assertEquals("Doe", user.getLastName());
        assertEquals("johnDoe", user.getUserName());
        assertEquals("johnDoe@gmail.com", user.getEmail());
        assertEquals("John123@", user.getPassword());
        assertEquals("John123@", user.getConfirmedPassword());

    }
    @Test
    void registerUserTest2(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setUserName("johnDoe");
        request.setEmail("johnDoe@gmail.com");
        request.setPassword("John123@");
        request.setConfirmedPassword("John123@");

        User user =Mapper.map(request);

        assertNotEquals("Joh", user.getFirstName());
        assertNotEquals("De", user.getLastName());
        assertNotEquals("joDoe", user.getUserName());
        assertNotEquals("johnoe@gmail.com", user.getEmail());
        assertNotEquals("Joh123@", user.getPassword());
        assertNotEquals("Jo123@", user.getConfirmedPassword());

    }
    @Test
    void RegisterUserResponse(){
     User savedUser = new User();
        savedUser.setUserId("001");
        savedUser.setFirstName("John");
        savedUser.setLastName("Doe");
        savedUser.setUserName("johnDoe");
        savedUser.setEmail("johnDoe@gmail.com");

        RegisterUserResponse response = Mapper.map(savedUser);
        assertEquals("001",response.getUserId());
        assertEquals("John",response.getFirstName());
        assertEquals("Doe",response.getLastName());
        assertEquals("johnDoe",response.getUserName());
        assertEquals("johnDoe@gmail.com",response.getEmail());






    }
    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
    }
    @Test
    void authenticateTestSuccess(){


        User user = new User();
        user.setUserName("johnDoe");
        user.setPassword("John123@");

        userRepository.save(user);

        AuthenticationRequest request = new AuthenticationRequest();
        request.setUserName("johnDoe");
        request.setPassword("John123@");


        AuthenticationResponse response = userService.authenticate(request);
        assertEquals("Login successfully",response.getMessage());


    }
    @Test
    void authenticateTestSuccess2(){


        User user = new User();
        user.setUserName("johnDoe");
        user.setPassword("John123@");

        userRepository.save(user);

        AuthenticationRequest request = new AuthenticationRequest();
        request.setUserName("johnDoe");
        request.setPassword("John123");

        InvalidCredentials exception = assertThrows(InvalidCredentials.class, () -> userService.authenticate(request));
        assertEquals("Invalid Credentials",exception.getMessage());


    }
    @Test
    void authenticateTestSuccess3(){
        AuthenticationRequest request = new AuthenticationRequest();
        request.setUserName("johnDoe");
        request.setPassword("John123");

        InvalidCredentials exception = assertThrows(InvalidCredentials.class, () -> userService.authenticate(request));
        assertEquals("Invalid Credentials",exception.getMessage());
    }

    @Test
    void addTaskTest(){
        AddTaskRequest request = new AddTaskRequest();

        request.setTaskName("Write Tests");
        request.setTaskDescription("Write unit tests for mapper");
        request.setStatus("IN_PROGRESS");
        request.setPriority("high");
        request.setTaskType("PERSONAL");
        request.setTaskStartTime("2026-01-05T14:30");
        request.setTaskEndTime("2026-03-05T16:45");

        TodoTask task = Mapper.map(request);

        assertEquals("Write Tests", task.getTaskName());
        assertEquals("Write unit tests for mapper", task.getTaskDescription());
        assertEquals(Status.IN_PROGRESS, task.getStatus());
        assertEquals(Priority.HIGH, task.getPriority());
        assertEquals("PERSONAL", task.getTaskType());
        assertEquals("05-01-2026 14:30", task.getTaskStartTime());
        assertEquals("05-03-2026 16:45", task.getTaskEndTime());





    }
    @Test
    void addTaskTest2(){

        TodoTask task = new TodoTask();
        task.setTaskId("001");
        task.setTaskName("Write Tests");
        task.setTaskDescription("Write unit tests for mapper");
        task.setStatus(Status.COMPLETED);
        task.setPriority(Priority.MEDIUM);
        task.setTaskType("PERSONAL");
        task.setTaskStartTime("2026-01-05T14:30");
        task.setTaskEndTime("2026-03-05T16:45");



        AddTaskResponse response = Mapper.mapAddTask(task);

        assertEquals("001", response.getTaskId());
        assertEquals("Write Tests", response.getTaskName());
        assertEquals("Write unit tests for mapper", response.getTaskDescription());
        assertEquals("COMPLETED ", response.getStatus());
        assertEquals("MEDIUM ", response.getPriority());
        assertEquals("PERSONAL", response.getTaskType());
        assertEquals("2026-01-05T14:30", task.getTaskStartTime());
        assertEquals("2026-03-05T16:45", task.getTaskEndTime());



    }
    @Test
    void editTaskTest(){
        TodoTask task = new TodoTask();
        task.setTaskId("001");
        task.setTaskName("Old Name");
        task.setTaskDescription("old task");
        task.setPriority(Priority.LOW);
        task.setStatus(Status.NOT_STARTED);
        task.setTaskType("PERSONAL");
        task.setTaskStartTime("2026-01-05T14:30");
        task.setTaskEndTime("2026-03-05T16:45");

       taskRepository.save(task);

        EditTaskRequest request = new EditTaskRequest();
         request.setTaskId("001");
        request.setTaskName("new Name");
        request.setTaskDescription("new task");
        request.setPriority("high");
        request.setStatus("IN_PROGRESS");
        request.setTaskType("PERSONAL");
        request.setTaskStartTime("2026-02-05T14:30");
        request.setTaskEndTime("2026-04-05T16:45");


        EditTaskResponse response = userService.editTask(request);

        assertEquals("new Name", response.getTaskName());
        assertEquals("new task", response.getTaskDescription());
        assertEquals("HIGH", response.getPriority());
        assertEquals("IN_PROGRESS",response.getStatus());
        assertEquals("PERSONAL", response.getTaskType());
        assertEquals("Edited Successfully",response.getMessage());
        assertEquals("2026-02-05T14:30", response.getTaskStartTime());
        assertEquals("2026-04-05T16:45",response.getTaskEndTime());


    }
    @Test
    void collaborateTest(){
     User user = new  User();
     user.setEmail("oluchi@gmail.com");
     userRepository.save(user);

      TodoTask task = new TodoTask();
        task.setTaskId("task-001");
        task.setCollaborators(new ArrayList<>());
        taskRepository.save(task);

        CollaborateRequest request = new CollaborateRequest();
        request.setEmail("oluchi@gmail.com");
        request.setTaskId("task-001");

        CollaborateResponse response = userService.collaborate(request);

        assertEquals("Collaborate Successfully", response.getMessage());
        assertFalse(task.getCollaborators().contains(user));


    }

    @Test
    void deleteTaskTest(){

        TodoTask task = new TodoTask();
        task.setTaskId("task-001");
        taskRepository.save(task);

        DeleteTaskRequest request = new DeleteTaskRequest();
        request.setTaskId("task-001");

        DeleteTaskResponse response = userService.deleteTask(request);

        assertEquals("Delete Successfully", response.getMessage());
        assertTrue(taskRepository.findById("task-001").isEmpty());



    }
    @Test
    void viewTaskTest(){
        TodoTask task = new TodoTask();
        task.setTaskId("task-001");
        task.setTaskName("Write Tests");
        task.setTaskDescription("Write unit tests");
        task.setStatus(Status.COMPLETED);
        task.setPriority(Priority.HIGH);
        task.setTaskType("PERSONAL");
        task.setTaskStartTime("2026-01-05T14:30");
        task.setTaskEndTime("2026-03-05T14:30");

        taskRepository.save(task);

        ViewTaskRequest request = new ViewTaskRequest();
        request.setTaskId("task-001");

        ViewTaskResponse response = userService.viewTask(request);

        assertEquals("Write Tests", response.getTaskName());
        assertEquals("Write unit tests", response.getTaskDescription());
        assertEquals("COMPLETED ", response.getStatus());
        assertEquals("HIGH ", response.getPriority());
        assertEquals("PERSONAL", response.getTaskType());
        assertEquals("2026-01-05T14:30", response.getTaskStartTime());
        assertEquals("2026-03-05T14:30",response.getTaskEndTime());


    }
    @Test
    void viewAllTaskTest(){

        User user = new User();
        user.setUserId("user-001");
        userRepository.save(user);

        TodoTask task1 = new TodoTask();
        task1.setTaskId("task-001");
        task1.setOwner(user);
        task1.setTaskName("Task One");
        task1.setStatus(Status.IN_PROGRESS);
        task1.setPriority(Priority.HIGH);
        task1.setTaskStartTime("2026-01-05T14:30");
        task1.setTaskEndTime("2026-03-05T14:30");

        TodoTask task2 = new TodoTask();
        task2.setTaskId("task-002");
        task2.setOwner(user);
        task2.setTaskName("Task Two");
        task2.setStatus(Status.COMPLETED);
        task2.setPriority(Priority.LOW);
        task2.setTaskStartTime("2026-01-05T14:30");
        task2.setTaskEndTime("2026-03-05T14:30");

        taskRepository.save(task1);
        taskRepository.save(task2);

        ViewAllTaskRequest request = new ViewAllTaskRequest();
        request.setUserId("user-001");

        ViewAllTaskResponse response = userService.viewAllTask(request);


        assertEquals(2, response.getTasks().size());

    }
    @Test
    void notificationTest(){
        TodoTask task = new TodoTask();
        task.setTaskName("My Task");
        task.setStatus(Status.COMPLETED);
        task.setTaskEndTime(LocalDate.now().plusDays(1).atTime(14, 30).toString());

        taskRepository.save(task);

        NotificationServiceRequest request = new NotificationServiceRequest();
        NotificationServiceResponse response = userService.notification(request);


        assertEquals("Do well to complete your tasks", response.getMessage());

    }

}



