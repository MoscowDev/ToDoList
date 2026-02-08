package com.Moscow.ToDoList.controllers;

import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.requests.UserRequest;
import com.Moscow.ToDoList.dtos.responses.UserResponse;
import com.Moscow.ToDoList.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public UserResponse registerUser(@RequestBody UserRequest userRequest) {
        return userService.addUser(userRequest);
    }

    @PostMapping("/{email}/tasks")
    public UserResponse addTaskToUser(
            @PathVariable String email,
            @RequestBody ToDoRequest toDoRequest
    ) {
        return userService.addTask(email, toDoRequest);
    }

    @DeleteMapping("/{email}/tasks/{taskId}")
    public void deleteTask(
            @PathVariable String email,
            @PathVariable String taskId
    ) {
        userService.deleteTask(email, taskId);
    }

    @GetMapping("/{email}")
    public UserResponse getUserByEmail(@PathVariable String email) {
        return userService.findUserByEmail(email);
    }
}
