package com.example.ToDoListAppDemo.controller;

import com.example.ToDoListAppDemo.dto.TaskRequest;
import com.example.ToDoListAppDemo.dto.TaskResponse;
import com.example.ToDoListAppDemo.dto.UpdateStatusRequest;
import com.example.ToDoListAppDemo.enums.TaskPriority;
import com.example.ToDoListAppDemo.enums.TaskStatus;
import com.example.ToDoListAppDemo.service.TaskService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    //dependency is Task Service
    private final TaskService taskService;
    private final StandardServletMultipartResolver standardServletMultipartResolver;


    //inject the dependency using Constructor injection
    public TaskController(TaskService taskService, StandardServletMultipartResolver standardServletMultipartResolver) {
        this.taskService = taskService;
        this.standardServletMultipartResolver = standardServletMultipartResolver;
    }

    //create Task api
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request){
        //@Valid annotation triggers validation
        //@RequestBody it converts incoming JSOn into Java data
        return taskService.createTask(request);
    }

    //implement read all tasks from db and display as JSON
    //Here we go again
    //we implement the functionality from service class with FILTER
    @GetMapping
    public List<TaskResponse> getALlTasks(
            @RequestParam(required = false)TaskStatus status,
            @RequestParam(required = false)TaskPriority priority){
        return taskService.filterTasks(status, priority);
    }

    //GET TASK USING ITS ID
    @GetMapping("{id}")
    public TaskResponse getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);
    }

    //UPDATE TASK
    @PutMapping("{id}")
    public TaskResponse updateTask(@Valid @PathVariable Long id, TaskRequest request){

        return taskService.updateTask(id, request);

    }

    //HELLO OWEN, HOW DO WE UPDATE TASK FROM INTELLIJ INBUILT HTTPCLIENT?

    /**So our update function works as expected
    **/

    //LETS IMPLEMENT DELETE FUNCTIONALITY, DELETE A TASK (WE START IN SERVICE LAYER)
    //LETS IMPLEMENT IT HERE

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

    //LETS TEST THIS

    //LETS US NOW ADD ANOTHER FUNCTIONALITY, (UPDATE STATUS OF A TASK)
    @PatchMapping("/{id}/status")
    public TaskResponse updateTaskStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request
            ){
        return taskService.updatetaskStatus(
                id,
                request.status()
        );
    }

    //implement search
    @GetMapping("/search")
    public List<TaskResponse> searchTasks(
            @RequestParam String keyword
    ){
        return taskService.searchTasks(keyword);
    }

    //LET IS CREATE DASHBOARD STATISTICS



}
