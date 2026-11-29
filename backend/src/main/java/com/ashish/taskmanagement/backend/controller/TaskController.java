package com.ashish.taskmanagement.backend.controller;

import com.ashish.taskmanagement.backend.model.TaskItemEntity;
import com.ashish.taskmanagement.backend.repository.TaskItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskItemRepository taskItemRepository;

    public TaskController(TaskItemRepository taskItemRepository) {
        this.taskItemRepository = taskItemRepository;
    }

    @GetMapping
    public List<TaskItemEntity> getAllTasks() {
        return taskItemRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<TaskItemEntity> createTask(@RequestBody TaskItemEntity task) {
        if (task.getId() == null || task.getId().isEmpty()) {
            task.setId(UUID.randomUUID().toString());
        }
        TaskItemEntity saved = taskItemRepository.save(task);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TaskItemEntity> updateTaskStatus(@PathVariable String id, @RequestParam String status) {
        return taskItemRepository.findById(id).map(task -> {
            task.setStatus(status);
            return ResponseEntity.ok(taskItemRepository.save(task));
        }).orElse(ResponseEntity.notFound().build());
    }
}
