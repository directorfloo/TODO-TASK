package org.example.dtos.requests;

import lombok.Data;

@Data
public class NotificationServiceRequest {
    private String  taskId;
    private String taskEndTime;
}
