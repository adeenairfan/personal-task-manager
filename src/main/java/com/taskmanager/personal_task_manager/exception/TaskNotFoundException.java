package com.taskmanager.personal_task_manager.exception;

@SuppressWarnings("serial")
public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(String message) {
        super(message);
    }
}

