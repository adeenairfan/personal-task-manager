package com.taskmanager.personal_task_manager.util;

import com.taskmanager.personal_task_manager.exception.TaskValidationException;
import com.taskmanager.personal_task_manager.model.Task;

public class TaskValidator {

    public void validate(Task task) throws TaskValidationException {
        if (task == null) {
            throw new TaskValidationException("Task cannot be null.");
        }
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new TaskValidationException("Task title cannot be empty.");
        }
        if (task.getDueDate() == null) {
            throw new TaskValidationException("Task due date cannot be null.");
        }
        if (task.getPriority() == null) {
            throw new TaskValidationException("Task priority must be set.");
        }
        if (task.getStatus() == null) {
            throw new TaskValidationException("Task status must be set.");
        }
    }
}
