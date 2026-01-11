package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
public class TodoTask {

    @Id
    private String  taskId;
    private String  taskName;
    private String  taskDescription;
    private  Status  status;
    private String  taskType;
    private Priority  priority;
    private LocalDateTime taskStartTime;
    private LocalDateTime taskEndTime;
  private List<User> collaborators = new ArrayList<>();
  private User owner;
  private String  userId;
}
