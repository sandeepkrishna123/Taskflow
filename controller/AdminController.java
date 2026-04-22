package com.example.Taskflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskflow.model.Task;
import com.example.Taskflow.model.User;
import com.example.Taskflow.service.TaskService;
import com.example.Taskflow.service.Userservice;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private Userservice userService;

    @Autowired
    private TaskService taskService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getallusers();
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return taskService.getalltasks();
    }
}