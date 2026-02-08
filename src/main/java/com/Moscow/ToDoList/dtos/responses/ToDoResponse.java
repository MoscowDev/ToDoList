package com.Moscow.ToDoList.dtos.responses;

import com.Moscow.ToDoList.data.models.ToDoStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ToDoResponse {
    private String id;
    private String title;
    private String description;
    private ToDoStatus status;
    private LocalDateTime dueDate;
}
