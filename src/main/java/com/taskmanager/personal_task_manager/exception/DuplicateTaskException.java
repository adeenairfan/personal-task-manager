package com.taskmanager.personal_task_manager.exception;

@SuppressWarnings("serial")
public class DuplicateTaskException extends Exception {
    public DuplicateTaskException(String message) {
        super(message);
    }
}
