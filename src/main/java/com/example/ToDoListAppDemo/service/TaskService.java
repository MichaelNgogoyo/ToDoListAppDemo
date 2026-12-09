package com.example.ToDoListAppDemo.service;

import com.example.ToDoListAppDemo.exception.TaskNotFoundException;

import com.example.ToDoListAppDemo.dto.TaskRequest;
import com.example.ToDoListAppDemo.dto.TaskResponse;
import com.example.ToDoListAppDemo.model.Task;
import com.example.ToDoListAppDemo.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class TaskService {

    //add dependency here
    private final TaskRepository taskRepository;


    //constructor injection
    public TaskService(TaskRepository repository) {
        this.taskRepository = repository;
    }

    //let us now add a method to create a task and see how it will work
    public TaskResponse createTask(TaskRequest request){
        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());

        Task savedTask = taskRepository.save(task);

        return TaskResponse.from(savedTask);
    }

    //seems there are some upgrades {Hope this works out as expected}
    @Transactional
    public List<TaskResponse> getAlltasks(){

        //we will get a List of all available tasks later on we shall filter
        List<Task> tasks = taskRepository.findAll();

        List<TaskResponse> responses = new ArrayList<>();

        //implement for loop now {several methods can be applied}
        /***
         * I SHALL GET A MICROPHON VERY SOON, MY PC MIC IS VERY POOR
         * */

        for(Task task : tasks){
            TaskResponse response = TaskResponse.from(task);

            responses.add(response);
        }

        //NB: we can use stream but lets go with foreach loop
        //ask any question

        return responses;
    }

    //LET GET TASK BY ID NOW
    private Task findTaskById(Long id){
        return taskRepository.findById(id)
                .orElseThrow(
                        () -> new TaskNotFoundException(id)
                );
    }

    @Transactional
    public TaskResponse getTaskById(Long id){
        Task task = findTaskById(id);
        return TaskResponse.from(task);
    }

    //update a task
    public TaskResponse updateTask(Long id, TaskRequest request){
        Task task = findTaskById(id);

        task.setTitle(request.title());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
        task.setDescription(request.description());

        Task updatedTask = taskRepository.saveAndFlush(task);

        return TaskResponse.from(task);
    }

    //DELETE A TASK
    public void deleteTask(Long id){

        Task task = findTaskById(id);

        taskRepository.delete(task);
    }
}
