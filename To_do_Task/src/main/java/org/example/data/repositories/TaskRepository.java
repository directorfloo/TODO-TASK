package org.example.data.repositories;

import org.example.data.models.TodoTask;
import org.example.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository  extends MongoRepository<TodoTask, String> {
    List<TodoTask> findByOwner(User user);
}
