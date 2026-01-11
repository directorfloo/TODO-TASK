package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
@Data
@Document(collection = "users")
public class User {

    @Id
    private String  userId;
    private String  firstName;
    private String  lastName;

    @Indexed(unique = true)
    private String  userName;
    private String  email;
    private String  password;
    private String  ConfirmedPassword;
    private List<TodoTask> tasks;



    }

