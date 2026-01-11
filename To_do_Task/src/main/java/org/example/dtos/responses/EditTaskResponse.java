package org.example.dtos.responses;

import lombok.Data;

@Data
public class EditTaskResponse {
    private String  message;
    private String  taskName;
    private String  taskDescription;
    private  String status;
    private String  taskType;
    private String priority;
    private String taskStartTime;
    private String taskEndTime;

}
