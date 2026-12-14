package com.example.ToDoListAppDemo.dto;

import com.example.ToDoListAppDemo.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest (
        @NotNull(message = "Status is required")
        TaskStatus status
){

}
