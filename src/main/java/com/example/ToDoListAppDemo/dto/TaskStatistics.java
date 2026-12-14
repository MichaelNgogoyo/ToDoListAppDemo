package com.example.ToDoListAppDemo.dto;

public record TaskStatistics(
        long totalTasks,
        long pendingTasks,
        long inProgressTasks,
        long completedTasks,
        double completionRate
)   {
}
