package com.example.ToDoListAppDemo.dto;

import com.example.ToDoListAppDemo.enums.TaskPriority;
import com.example.ToDoListAppDemo.enums.TaskStatus;
import com.example.ToDoListAppDemo.model.Task;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskResponse(

        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
    public static TaskResponse from(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getTaskStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt()

        );
    }
}
