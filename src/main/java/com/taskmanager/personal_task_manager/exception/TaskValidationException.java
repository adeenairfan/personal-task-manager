package com.taskmanager.personal_task_manager.exception;

@SuppressWarnings("serial")
public class TaskValidationException extends Exception {
    public TaskValidationException(String message) {
        super(message);
    }
}
