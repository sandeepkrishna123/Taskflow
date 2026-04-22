package com.example.Taskflow.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskflow.dto.TaskRequest;
import com.example.Taskflow.dto.TaskResponse;
import com.example.Taskflow.model.Task;
import com.example.Taskflow.model.User;
import com.example.Taskflow.service.OpenAiService;
import com.example.Taskflow.service.TaskService;
import com.example.Taskflow.service.Userservice;

@RestController
@RequestMapping("api/Task")
public class Taskcontroller {
@Autowired
TaskService taskService;
@Autowired
Userservice userService;
@PostMapping("/add")
public TaskResponse addTask(@RequestBody TaskRequest request) {
	 String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();
	    User user = userService.findByEmail(email);
	    Task task=new Task();
	    task.setTitle(request.getTitle());
	    task.setDescription(request.getDescription());
	    task.setPriority(request.getPriority());
	    task.setDeadline(LocalDate.parse(request.getDeadline()));
	    task.setStatus(request.getStatus());
	    task.setUser(user);

	    Task saved = taskService.addTask(task);
	    return mapToResponse(saved);
}
private TaskResponse mapToResponse(Task task) {

    TaskResponse res = new TaskResponse();

    res.setId(task.getId());
    res.setTitle(task.getTitle());
    res.setDescription(task.getDescription());
    res.setPriority(task.getPriority());
    res.setDeadline(task.getDeadline());
    res.setStatus(task.getStatus());

    return res;
}
@GetMapping("/getall")
public List<TaskResponse> getall(){

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    List<Task> tasks = taskService.getTasksByUser(email);

    return tasks.stream()
            .map(this::mapToResponse)
            .toList();
}
@PutMapping("/update/{id}")
public Task updatetask(@PathVariable int id,@RequestBody Task task) {
	String email=SecurityContextHolder.getContext().getAuthentication().getName();
	return taskService.updateTask(id,task,email);
}
@DeleteMapping("/delete/{id}")
public Task deletetask(@PathVariable int id) {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    return taskService.deleteTask(id, email);
}
@GetMapping("/tasks")
public Page<Task> getTasks(
        @RequestParam int page,
        @RequestParam int size,
        @RequestParam(defaultValue = "id") String sortBy
) {
    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    return taskService.getTasksPaged(email, page, size, sortBy);
}
@GetMapping("/ai/recommend/{id}")
public String getAIRecommendation(@PathVariable int id) {

    Task task = taskService.getById(id);

    return OpenAiService.getTasksuggestion(
            task.getTitle(),
            task.getDescription(),
            task.getPriority(),
            task.getDeadline().toString()
    );
}

}
