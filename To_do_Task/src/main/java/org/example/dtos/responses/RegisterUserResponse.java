package org.example.dtos.responses;

import lombok.Data;

@Data
public class RegisterUserResponse {
    private String  UserId;
    private String  firstName;
    private String  lastName;
    private String  userName;
    private String  email;
    private String  message;
}
