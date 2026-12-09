package com.example.ToDoListAppDemo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Map;

/**
 * IMPLEMENTING GLOBAL EXCEPTION HANDLER
 * @author = Apperstar
 *
 * */
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(TaskNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleTaskNotFound(TaskNotFoundException ex){


      return ResponseEntity
              .status(HttpStatus.NOT_FOUND)
              .body(Map.of(
                      "message", ex.getMessage()
              ));

  }

}
