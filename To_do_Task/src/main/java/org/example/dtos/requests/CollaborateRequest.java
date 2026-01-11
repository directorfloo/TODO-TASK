package org.example.dtos.requests;

import lombok.Data;

@Data
public class CollaborateRequest {
    private String taskId;
    private String email;
}
