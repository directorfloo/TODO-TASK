package org.example.dtos.requests;

import lombok.Data;
import org.example.data.models.Status;
import org.example.data.models.User;


@Data
public class AddTaskRequest {
    private String  taskId;
    private String  taskName;
    private String  taskDescription;
    private String status;
    private String  taskType;
    private String  priority;
    private String taskStartTime;
    private String taskEndTime;
    private String  userId;
}
