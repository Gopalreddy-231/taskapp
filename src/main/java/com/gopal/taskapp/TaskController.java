package com.gopal.taskapp;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    public TaskRepository taskRepository;
    // This is a Controller class
    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required = false) Boolean completed){
        if(completed==null){
            return taskRepository.findAll();
        }else{
            return taskRepository.findByCompleted(completed);
        }
    }
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task){
        return taskRepository.save(task);
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody Task task){
        Task existingTask=taskRepository.findById(id).orElseThrow();
        existingTask.setCompleted(task.isCompleted());
        return taskRepository.save(existingTask);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        System.out.println("deleted");
    }
    @GetMapping("/{id}")
    public Task getuser(@PathVariable Long id){
        return taskRepository.findById(id).orElseThrow();
    }

}
