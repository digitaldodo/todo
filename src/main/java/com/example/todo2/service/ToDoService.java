package com.example.todo2.service;

import com.example.todo2.model.ToDoModel;
import com.example.todo2.repository.ToDoRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {

    private final ToDoRepo toDoRepo;

    public ToDoService(ToDoRepo toDoRepo) {
        this.toDoRepo = toDoRepo;
    }

    // Create
    public ToDoModel createToDo(ToDoModel toDo) {
        toDo.setCompleted(false);
        return toDoRepo.save(toDo);
    }

    // Read All
    public List<ToDoModel> getAllToDos() {
        return toDoRepo.findAll();
    }

    // Read One
    public ToDoModel getToDoById(String id) {
        return toDoRepo.findById(id).orElse(null);
    }

    // Update
    public ToDoModel updateToDo(String id, ToDoModel updatedToDo) {
        updatedToDo.setId(id);
        return toDoRepo.save(updatedToDo);
    }

    // Delete
    public void deleteToDo(String id) {
        toDoRepo.deleteById(id);
    }
}
