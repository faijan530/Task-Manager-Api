package com.example.controller;
import com.example.model.Task;
import com.example.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired private TaskService taskService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.create(task));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/admin/delete-all")
    public ResponseEntity<?> adminDeleteAll() {
        taskService.deleteAll();
        return ResponseEntity.ok("Deleted");
    }
}
