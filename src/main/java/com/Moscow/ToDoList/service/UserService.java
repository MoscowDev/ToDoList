package com.Moscow.ToDoList.service;

import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.requests.UserRequest;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import com.Moscow.ToDoList.dtos.responses.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse addUser(UserRequest userRequest);

    UserResponse addTask(String email, ToDoRequest toDoRequest);

    UserResponse deleteTask(String email, String taskId);

    UserResponse findUserByEmail(String email);

    List<ToDoResponse> viewTasks(String email);
}
