package com.Moscow.ToDoList.service;

import com.Moscow.ToDoList.data.models.ToDo;
import com.Moscow.ToDoList.data.models.ToDoStatus;
import com.Moscow.ToDoList.data.repositories.ToDoRepository;
import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoServiceImpl implements ToDoService {

    private final ToDoRepository toDoRepository;

    public ToDoServiceImpl(ToDoRepository toDoRepository) {
        this.toDoRepository = toDoRepository;
    }

    @Override
    public ToDoResponse createTodo(String userId, ToDoRequest request) {
        ToDo toDo = new ToDo();
        toDo.setDueDate(request.getDueDate());
        toDo.setTitle(request.getTitle());
        toDo.setDescription(request.getDescription());
        toDo.setStatus(request.getStatus());

        ToDo saved = toDoRepository.save(toDo);

        ToDoResponse response = new ToDoResponse();
        response.setDueDate(saved.getDueDate());
        response.setId(saved.getId());
        response.setTitle(saved.getTitle());
        response.setDescription(saved.getDescription());
        response.setStatus(saved.getStatus());

        return response;
    }

    @Override
    public ToDoResponse updateStatus(String id, ToDoStatus toDoStatus) {
        ToDo toDo = toDoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found"));

        toDo.setStatus(toDoStatus);
        ToDo updated = toDoRepository.save(toDo);

        ToDoResponse response = new ToDoResponse();
        response.setId(updated.getId());
        response.setTitle(updated.getTitle());
        response.setDescription(updated.getDescription());
        response.setStatus(updated.getStatus());

        return response;
    }

    @Override
    public void deleteTodo(String id) {
        ToDo todo = toDoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found"));

        toDoRepository.delete(todo);
    }


    @Override
    public List<ToDoResponse> getTodosByUser(String email) {
        return toDoRepository.findByUserEmail(email);
    }


}
