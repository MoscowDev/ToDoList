package com.Moscow.ToDoList.controllers;

import com.Moscow.ToDoList.data.models.ToDoStatus;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.service.ToDoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    // Create a todo for a user
    @PostMapping("/user/{email}")
    public ToDoResponse createTodo(
            @PathVariable String email,
            @RequestBody ToDoRequest request) {

        return toDoService.createTodo(email, request);
    }

    // Update todo status
    @PatchMapping("/{id}/status")
    public ToDoResponse updateStatus(
            @PathVariable String id,
            @RequestParam ToDoStatus status) {

        return toDoService.updateStatus(id, status);
    }

    // Get all todos for a user
    @GetMapping("/user/{email}")
    public List<ToDoResponse> getTodosByUser(@PathVariable String email) {
        return toDoService.getTodosByUser(email);
    }

    // Delete a todo
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable String id) {
        toDoService.deleteTodo(id);
    }
}
