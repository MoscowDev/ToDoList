package com.Moscow.ToDoList.service;

import com.Moscow.ToDoList.data.models.ToDoStatus;
import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;

import java.util.List;

public interface ToDoService {
    ToDoResponse createTodo(String id, ToDoRequest request);

    ToDoResponse updateStatus(String id, ToDoStatus toDoStatus);

    void deleteTodo(String id);

    List<ToDoResponse> getTodosByUser(String email);
}
