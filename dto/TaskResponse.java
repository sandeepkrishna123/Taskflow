package com.example.Taskflow.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TaskResponse {
	 private Integer id;
	    private String title;
	    private String description;
	    private String priority;
	    private LocalDate deadline;
	    private String status;
}
