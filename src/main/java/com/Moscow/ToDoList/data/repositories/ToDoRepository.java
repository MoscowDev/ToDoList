package com.Moscow.ToDoList.data.repositories;

import com.Moscow.ToDoList.data.models.ToDo;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ToDoRepository extends MongoRepository<ToDo, String> {
    List<ToDoResponse> findByUserEmail(String email);
}
