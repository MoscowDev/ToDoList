package com.Moscow.ToDoList.dtos.requests;

import com.Moscow.ToDoList.data.models.ToDoStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ToDoRequest {
    private String title;
    private String description;
    private ToDoStatus status;
    private String id;
    private LocalDateTime dueDate;

}
