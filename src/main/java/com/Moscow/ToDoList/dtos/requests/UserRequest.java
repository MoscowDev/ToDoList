package com.Moscow.ToDoList.dtos.requests;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserRequest {
    public String name;
    public String email;
    public String password;
    public String id;
    private LocalDateTime dueDate;

}
