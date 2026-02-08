package com.Moscow.ToDoList.dtos.responses;

import lombok.Data;

@Data
public class UserResponse {
    public String name;
    public String email;
    public String password;
    public String id;

}
