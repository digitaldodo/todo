package com.example.todo2.repository;

import com.example.todo2.model.ToDoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ToDoRepo extends MongoRepository<ToDoModel, String> {
}
