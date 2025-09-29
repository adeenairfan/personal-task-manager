package com.taskmanager.personal_task_manager.exception;

@SuppressWarnings("serial")
public class InvalidDateException extends Exception {
    public InvalidDateException(String message) {
        super(message);
    }
}
