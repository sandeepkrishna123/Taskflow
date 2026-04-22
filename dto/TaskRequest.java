package com.example.Taskflow.dto;

import lombok.Data;

@Data
public class TaskRequest {
	private String title;
    private String description;
    private String priority;
    private String deadline;
    private String status;
    
 
}
