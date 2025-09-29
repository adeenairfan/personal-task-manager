package com.taskmanager.personal_task_manager.service;

import com.taskmanager.personal_task_manager.exception.*;
import com.taskmanager.personal_task_manager.model.*;
import com.taskmanager.personal_task_manager.repository.TaskRepository;
import com.taskmanager.personal_task_manager.util.DateValidator;
import com.taskmanager.personal_task_manager.util.TaskValidator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class TaskService {
	
	private final TaskRepository taskRepository;
	private final TaskValidator taskValidator;
	
	public TaskService(TaskRepository taskRepository, TaskValidator taskValidator) {
		this.taskRepository = taskRepository;
		this.taskValidator = taskValidator;
	}
	
	public Task createTask(Task task) throws DuplicateTaskException, InvalidDateException, TaskValidationException{
		taskValidator.validate(task);
		
		if(taskRepository.exists(task.getTaskId())) {
		  throw new DuplicateTaskException("Task with ID " + task.getTaskId() + " already exists.");
		}
		
		if(!DateValidator.isValidFutureDate(task.getDueDate())) {
			throw new InvalidDateException("Invalid due date: " + task.getDueDate());
		}
		
		taskRepository.save(task);
		return task;
	}
	

	    public Task updateTask(String taskId, Task updatedTask) throws TaskNotFoundException {
	        Task existing = taskRepository.findById(taskId);
	        if (existing == null) {
	            throw new TaskNotFoundException("Task with ID " + taskId + " not found.");
	        }

	        updatedTask.setTaskId(taskId);
	        updatedTask.setLastModifiedDate(LocalDateTime.now());
	        taskRepository.save(updatedTask);
	        return updatedTask;
	    }

	    public void deleteTask(String taskId) throws TaskNotFoundException {
	        if (!taskRepository.exists(taskId)) {
	            throw new TaskNotFoundException("Task with ID " + taskId + " not found.");
	        }
	        taskRepository.delete(taskId);
	    }

	    public Task getTaskById(String taskId) throws TaskNotFoundException {
	        Task task = taskRepository.findById(taskId);
	        if (task == null) {
	            throw new TaskNotFoundException("Task with ID " + taskId + " not found.");
	        }
	        return task;
	    }

	    public List<Task> getTasksByStatus(Status status) {
	        return taskRepository.findAll().stream()
	                .filter(task -> task.getStatus() == status)
	                .collect(Collectors.toList());
	    }

	    public List<Task> getTasksByPriority(Priority priority) {
	        return taskRepository.findAll().stream()
	                .filter(task -> task.getPriority() == priority)
	                .collect(Collectors.toList());
	    }

	    public List<Task> getTasksByCategory(String categoryId) {
	        return taskRepository.findAll().stream()
	                .filter(task -> task.getCategory() != null &&
	                        task.getCategory().getCategoryId().equals(categoryId))
	                .collect(Collectors.toList());
	    }

	    public List<Task> getOverdueTasks() {
	        LocalDateTime now = LocalDateTime.now();
	        return taskRepository.findAll().stream()
	                .filter(task -> task.getDueDate() != null && task.getDueDate().isBefore(now))
	                .collect(Collectors.toList());
	    }
	}


