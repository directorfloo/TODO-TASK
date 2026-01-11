package org.example.services;

import org.example.dtos.requests.*;
import org.example.dtos.responses.*;

public interface UserService  {
    RegisterUserResponse registerUser(RegisterUserRequest request);
     AuthenticationResponse authenticate(AuthenticationRequest request);
    AddTaskResponse addTask(AddTaskRequest request);
    EditTaskResponse editTask(EditTaskRequest request);
    CollaborateResponse collaborate(CollaborateRequest request);
    DeleteTaskResponse deleteTask(DeleteTaskRequest request);
    ViewTaskResponse viewTask(ViewTaskRequest request);
    ViewAllTaskResponse viewAllTask(ViewAllTaskRequest request);
    NotificationServiceResponse notification(NotificationServiceRequest  request);

}
