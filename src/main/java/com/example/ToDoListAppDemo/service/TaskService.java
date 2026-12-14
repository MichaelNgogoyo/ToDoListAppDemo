package com.example.ToDoListAppDemo.service;

import com.example.ToDoListAppDemo.dto.TaskStatistics;
import com.example.ToDoListAppDemo.enums.TaskPriority;
import com.example.ToDoListAppDemo.enums.TaskStatus;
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
        /*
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

        return TaskResponse.from(updatedTask);
    }

    //DELETE A TASK
    public void deleteTask(Long id){

        Task task = findTaskById(id);

        taskRepository.delete(task);
    }

    //UPDATE STATUS
    public TaskResponse updatetaskStatus(
            Long id,
            TaskStatus status
    ){
        Task task = findTaskById(id);

        task.setTaskStatus(status);

        return TaskResponse.from(taskRepository.saveAndFlush(task));
    }

    //filter tasks implementation
    @Transactional
    public List<TaskResponse> filterTasks(
            TaskStatus status,
            TaskPriority priority
    ){
        List<Task> tasks;

        if (status != null && priority != null){
            tasks = taskRepository.findByTaskStatusAndPriority(status, priority);
        }else if(status != null){
            tasks = taskRepository.findByTaskStatus(status);
        } else if (priority != null) {
            tasks = taskRepository.findByPriority(priority);
        }else{
            tasks = taskRepository.findAll();
        }

        /**
         * FILTER WORKS WELL*/

        return tasks.stream()
                .map(TaskResponse::from)
                .toList();
    }

    /**
     * IMPLEMENT SEARCH FUNCTIONALITY
     * @author apperstar
     * */

    @Transactional
    public List<TaskResponse> searchTasks(String keyword){
        return taskRepository
                .findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(TaskResponse::from)
                .toList();
    }

    @Transactional
    public TaskStatistics getStatistics(){
        long total = taskRepository.count();

        long pending = taskRepository.countByTaskStatus(
                TaskStatus.PENDING
        );

        long inProgress = taskRepository.countByTaskStatus(TaskStatus.IN_PROGRESS);

        long completed = taskRepository.countByTaskStatus(TaskStatus.COMPLETE);

        //The statement below reads if total is equal to 0, then completion rate is =
        // 0 else you calculate completed value  by 100.0 (DOUBLE) and divide by total.
        double completionRate = total == 0 ? 0 : (completed * 100.0) / total;

        return new TaskStatistics(
                total,
                pending,
                inProgress,
                completed,
                completionRate
        );

    }


}
