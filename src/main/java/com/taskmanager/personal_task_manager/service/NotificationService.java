package com.taskmanager.personal_task_manager.service;

import java.time.LocalDateTime;

import com.taskmanager.personal_task_manager.model.Task;

public class NotificationService {

	public void sendReminder(Task task) {
		if(task.getDueDate() != null && task.getDueDate().isAfter(LocalDateTime.now())) {
			System.out.println("Reminder: Task '" + task.getTitle() + "' is due on " + task.getDueDate());
		}
	}
	
	public void sendOverdueAlert(Task task) {
		if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDateTime.now())) {
			System.out.println("Alert: Task '" + task.getTitle() + "' is OVERDUE! (Due: " + task.getDueDate() + ")");
		}
	}
	
}
