package com.example.ToDoListAppDemo.controller;

import com.example.ToDoListAppDemo.dto.TaskRequest;
import com.example.ToDoListAppDemo.dto.TaskResponse;
import com.example.ToDoListAppDemo.service.TaskService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    //dependency is Task Service
    private final TaskService taskService;


    //inject the dependency using Constructor injection
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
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
    //we implement the functionality from service class
    @GetMapping
    public List<TaskResponse> getALlTasks(){
        return taskService.getAlltasks();

        //LET US TEST THE IMPLEMENTATION

        //THAT A WIN FOR GETTING ALL TASKS (TWO APIS DONE)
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


}
