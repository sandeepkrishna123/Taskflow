package com.example.Taskflow.service;


import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.Taskflow.model.Task;
import com.example.Taskflow.repositry.TaskRepo;

@Service
public class TaskService {
@Autowired
TaskRepo taskRepo;
public Task addTask(Task task) {
	return taskRepo.save(task);
}
public List<Task> getTasksByUser(String email){
    return taskRepo.findByUser_Email(email);
}
public Task updateTask(Integer id,Task updatedtask,String email) {
	Task existingTask=taskRepo.findById(id).orElseThrow();
	if(!existingTask.getUser().getEmail().equals(email)) {
		throw new RuntimeException("you cant change tasks");
	}
	existingTask.setTitle(updatedtask.getTitle());
	existingTask.setDescription(updatedtask.getDescription());
    existingTask.setPriority(updatedtask.getPriority());
    existingTask.setDeadline(updatedtask.getDeadline());
    existingTask.setStatus(updatedtask.getStatus());
    return taskRepo.save(existingTask);
}
public Task deleteTask(Integer id, String email) {

    Task task = taskRepo.findById(id).orElseThrow();

    if (!task.getUser().getEmail().equals(email)) {
        throw new RuntimeException("You can't delete this task");
    }

    taskRepo.delete(task);
    return task;
}
public List<Task> getalltasks(){
	return taskRepo.findAll();
	}
public Page<Task> getTasksPaged(String email, int page, int size, String sortBy) {

    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

    return taskRepo.findByUser_Email(email, pageable);
}
public List<Task> gettask(String email, String status, String priority){

    if(status != null){
        return taskRepo.findByUser_EmailAndStatus(email, status);
    }

    if(priority != null){
        return taskRepo.findByUser_EmailAndPriority(email, priority);
    }

    return taskRepo.findByUser_Email(email);
}
public Task getById(int id) {
	return taskRepo.findById(id).orElseThrow();
}


}
