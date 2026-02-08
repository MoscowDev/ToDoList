package com.Moscow.ToDoList.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class ToDo {

    @Id
    private String id;
    private String title;
    private String description;
    private ToDoStatus status;
    private User user;
    private LocalDateTime dueDate;

}
