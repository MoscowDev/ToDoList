package com.Moscow.ToDoList.service;

import com.Moscow.ToDoList.data.models.ToDo;
import com.Moscow.ToDoList.data.models.ToDoStatus;
import com.Moscow.ToDoList.data.models.User;
import com.Moscow.ToDoList.data.repositories.ToDoRepository;
import com.Moscow.ToDoList.data.repositories.UserRepository;
import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.requests.UserRequest;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import com.Moscow.ToDoList.dtos.responses.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ToDoRepository toDoRepository;

    public UserServiceImpl(UserRepository userRepository, ToDoRepository toDoRepository) {
        this.userRepository = userRepository;
        this.toDoRepository = toDoRepository;
    }

    @Override
    public UserResponse addUser(UserRequest request) {
        User existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser != null) {
            throw new IllegalArgumentException("User already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());

        return response;
    }

    @Override
    public UserResponse addTask(String userEmail, ToDoRequest request) {
        User user = userRepository.findByEmail(userEmail);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        ToDo task = new ToDo();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        ToDo savedTask = toDoRepository.save(task);

        // make sure user task list exists
        if (user.getTasks() == null) {
            user.setTasks(new java.util.ArrayList<>());
        }

        user.getTasks().add(savedTask);
        userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }

    @Override
    public UserResponse deleteTask(String email, String taskId) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        ToDo task = toDoRepository.findById(taskId).orElse(null);
        if (task != null) {
            user.getTasks().remove(task);
            toDoRepository.delete(task);
            userRepository.save(user);
        }

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }

    @Override
    public UserResponse findUserByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new IllegalArgumentException("User not found with email: " + email);
        }

        UserResponse response = new UserResponse();
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }

    @Override
    public List<ToDoResponse> viewTasks(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        return user.getTasks()
                .stream()
                .map(task -> {
                    ToDoResponse response = new ToDoResponse();
                    response.setId(task.getId());
                    response.setTitle(task.getTitle());
                    response.setDescription(task.getDescription());
                    response.setStatus(task.getStatus());
                    response.setDueDate(task.getDueDate());
                    return response;
                })
                .toList();
    }



}
