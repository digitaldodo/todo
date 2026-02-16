package com.example.todo2.controller;

import com.example.todo2.model.ToDoModel;
import com.example.todo2.service.ToDoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    // CREATE
    @PostMapping
    public ToDoModel createToDo(@RequestBody ToDoModel toDo) {
        return toDoService.createToDo(toDo);
    }

    // READ ALL
    @GetMapping
    public List<ToDoModel> getAllToDos() {
        return toDoService.getAllToDos();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ToDoModel getToDoById(@PathVariable String id) {
        return toDoService.getToDoById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ToDoModel updateToDo(@PathVariable String id, @RequestBody ToDoModel toDo) {
        return toDoService.updateToDo(id, toDo);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteToDo(@PathVariable String id) {
        toDoService.deleteToDo(id);
    }
}
