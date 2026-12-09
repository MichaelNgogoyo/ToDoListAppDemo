package com.example.ToDoListAppDemo.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id){
        super("task not Found with ID: "+ id);
    }
}
