package org.example.controllers;

import org.example.dtos.requests.*;
import org.example.dtos.responses.*;
import org.example.exceptions.TodoTaskManagementException;
import org.example.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1")
public class UserController {


   @Autowired
  private UserService userService;

     @PostMapping ("/registerUser")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserRequest registerUserRequest){
         try {
             return new  ResponseEntity<>(new ApiResponse(true, userService.registerUser(registerUserRequest)),HttpStatus.CREATED);
         } catch (TodoTaskManagementException e){
             return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
         }
    }
    @PostMapping ("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest authenticationRequest){
         try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.authenticate(authenticationRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping ("/addTask")
   public ResponseEntity<?> addTask(@RequestBody AddTaskRequest addTaskRequest){
    try {
        return new  ResponseEntity<>(new ApiResponse(true, userService.addTask(addTaskRequest)),HttpStatus.CREATED);
    } catch (TodoTaskManagementException e){
        return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
    }

    }
    @PutMapping ("/editTask")
    public ResponseEntity<?> editTask(@RequestBody EditTaskRequest editTaskRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.editTask(editTaskRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/collaborate")
    public ResponseEntity<?> collaborate(@RequestBody CollaborateRequest collaborateRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.collaborate(collaborateRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/deleteTask")
    public ResponseEntity<?> deleteTask(@RequestBody DeleteTaskRequest deleteTaskRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.deleteTask(deleteTaskRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/viewTask")
    public ResponseEntity<?> viewTask(@RequestBody ViewTaskRequest viewTaskRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.viewTask(viewTaskRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/viewAllTask")
    public ResponseEntity<?> viewAllTask(@RequestBody ViewAllTaskRequest viewAllTaskRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.viewAllTask(viewAllTaskRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/notification")
    public ResponseEntity<?> notification(@RequestBody NotificationServiceRequest  notificationServiceRequest){
        try {
            return new  ResponseEntity<>(new ApiResponse(true, userService.notification(notificationServiceRequest)),HttpStatus.CREATED);
        } catch (TodoTaskManagementException e){
            return new  ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
