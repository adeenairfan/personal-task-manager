package com.taskmanager.personal_task_manager.model;

import java.time.LocalDateTime;

import com.taskmanager.personal_task_manager.model.Category;
import com.taskmanager.personal_task_manager.model.Priority;
import com.taskmanager.personal_task_manager.model.Status;

@SuppressWarnings("unused")

public class Task {
	
	private String taskId;
	private String title;
	private String description;
	private LocalDateTime dueDate;
	private Priority priority;
	private Status status;
	private Category category;
	private LocalDateTime createdDate;
	private LocalDateTime lastModifiedDate;
	
	public Task(String taskId, String title, String description, LocalDateTime dueDate, Priority priority, Status status, Category category, LocalDateTime createdDate, LocalDateTime lastModifiedDate) {
	 
		this.taskId = taskId;
		this.title = title;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority;
		this.status = status;
		this.category = category;
		this.createdDate = createdDate;
		this.lastModifiedDate = lastModifiedDate;	
		
	}
	
	
	public String getTaskId() { 
		return taskId;
		}
	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public LocalDateTime getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDateTime dueDate){
		this.dueDate = dueDate;
	}
	
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	
	public LocalDateTime getLastModifiedDate() {
		return lastModifiedDate;
	}
	public void setLastModifiedDate(LocalDateTime lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}
	
	@Override
	
	public String toString() {
        return "Task{" +
                "taskId='" + taskId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                ", priority=" + priority +
                ", status=" + status +
                ", category=" + (category != null ? category.getName() : "None") +
                ", createdDate=" + createdDate +
                ", lastModifiedDate=" + lastModifiedDate +
                '}';		
		
		
	}
	
}
