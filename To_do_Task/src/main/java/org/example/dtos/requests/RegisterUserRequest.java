package org.example.dtos.requests;

import lombok.Data;

@Data
public class RegisterUserRequest {
    private String  id;
    private String  firstName;
    private String  lastName;
    private String  userName;
    private String  email;
    private String  password;
    private String  ConfirmedPassword;

}
