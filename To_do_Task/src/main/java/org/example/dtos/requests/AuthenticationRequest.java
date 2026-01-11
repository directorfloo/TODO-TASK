package org.example.dtos.requests;

import lombok.Data;

@Data
public class AuthenticationRequest {
    private String  userName;
    private String  password;
}
