package com.taskmanager.personal_task_manager.util;

import com.taskmanager.personal_task_manager.exception.TaskValidationException;
import com.taskmanager.personal_task_manager.model.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.util.UUID;

public class TaskValidatorTest {

    private TaskValidator taskValidator;
    private Task validTask;

    @BeforeMethod
    public void setUp() {
        taskValidator = new TaskValidator();
        validTask = new Task(
                UUID.randomUUID().toString(),
                "Valid Task",
                "Description",
                LocalDateTime.now().plusDays(1),
                Priority.MEDIUM,
                Status.PENDING,
                new Category(UUID.randomUUID().toString(), "Work", "Work category"),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    @Test
    public void testValidTaskPassesValidation() throws TaskValidationException {
        taskValidator.validate(validTask);
        Assert.assertTrue(true, "Valid task should pass validation");
    }

    @Test(expectedExceptions = TaskValidationException.class)
    public void testNullTaskThrowsException() throws TaskValidationException {
        taskValidator.validate(null);
    }

    @Test(expectedExceptions = TaskValidationException.class)
    public void testEmptyTitleThrowsException() throws TaskValidationException {
        validTask = new Task(validTask.getTaskId(), "", "Desc",
                validTask.getDueDate(), validTask.getPriority(),
                validTask.getStatus(), validTask.getCategory(),
                validTask.getCreatedDate(), validTask.getLastModifiedDate());
        taskValidator.validate(validTask);
    }

    @Test(expectedExceptions = TaskValidationException.class)
    public void testNullDueDateThrowsException() throws TaskValidationException {
        validTask = new Task(validTask.getTaskId(), "Title", "Desc",
                null, validTask.getPriority(),
                validTask.getStatus(), validTask.getCategory(),
                validTask.getCreatedDate(), validTask.getLastModifiedDate());
        taskValidator.validate(validTask);
    }

    @Test(expectedExceptions = TaskValidationException.class)
    public void testNullPriorityThrowsException() throws TaskValidationException {
        validTask = new Task(validTask.getTaskId(), "Title", "Desc",
                validTask.getDueDate(), null,
                validTask.getStatus(), validTask.getCategory(),
                validTask.getCreatedDate(), validTask.getLastModifiedDate());
        taskValidator.validate(validTask);
    }

    @Test(expectedExceptions = TaskValidationException.class)
    public void testNullStatusThrowsException() throws TaskValidationException {
        validTask = new Task(validTask.getTaskId(), "Title", "Desc",
                validTask.getDueDate(), validTask.getPriority(),
                null, validTask.getCategory(),
                validTask.getCreatedDate(), validTask.getLastModifiedDate());
        taskValidator.validate(validTask);
    }
}
