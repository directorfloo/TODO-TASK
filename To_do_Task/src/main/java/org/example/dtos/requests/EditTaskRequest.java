package org.example.dtos.requests;

import lombok.Data;
import org.example.data.models.Priority;
import org.example.data.models.Status;

import java.time.LocalDateTime;
@Data
public class EditTaskRequest {
    private String  taskId;
    private String  taskName;
    private String  taskDescription;
    private  String status;
    private String  taskType;
    private String priority;
    private String taskStartTime;
    private String taskEndTime;
}
