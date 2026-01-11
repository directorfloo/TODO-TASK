package org.example.dtos.responses;

import lombok.Data;
import org.example.data.models.TodoTask;

import java.util.List;

@Data
public class ViewAllTaskResponse {
    private List<TodoTask> tasks;
}
