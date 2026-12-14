package com.example.ToDoListAppDemo.repository;

import com.example.ToDoListAppDemo.enums.TaskPriority;
import com.example.ToDoListAppDemo.enums.TaskStatus;
import com.example.ToDoListAppDemo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository  extends JpaRepository<Task, Long> {

    List<Task> findByTaskStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    long countByTaskStatus(TaskStatus status);

    List<Task> findByTaskStatusAndPriority (
            TaskStatus status,
            TaskPriority priority
    );

    List<Task> findByTitleContainingIgnoreCase (String keyword);


}
