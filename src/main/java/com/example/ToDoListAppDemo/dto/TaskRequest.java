package com.example.ToDoListAppDemo.dto;

import com.example.ToDoListAppDemo.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskRequest (

    @NotBlank(message = "Title is required")
    @Size(max = 150)
    String title,

    String description,

    @NotNull(message = "Priority is required")
    TaskPriority priority,

    LocalDate dueDate


){}
