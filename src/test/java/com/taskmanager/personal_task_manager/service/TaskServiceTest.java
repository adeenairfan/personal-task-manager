package com.taskmanager.personal_task_manager.service;

import com.taskmanager.personal_task_manager.exception.*;
import com.taskmanager.personal_task_manager.model.*;
import com.taskmanager.personal_task_manager.repository.TaskRepository;
import com.taskmanager.personal_task_manager.util.TaskValidator;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class TaskServiceTest {

    private TaskService taskService;
    private TaskRepository taskRepository;
    private Category testCategory;

    @BeforeMethod
    public void setUp() {
        taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository, new TaskValidator());
        testCategory = new Category(UUID.randomUUID().toString(), "Work", "Work related tasks");
    }

    @AfterMethod
    public void tearDown() {
        taskRepository.clear();
    }

    @Test(groups = {"taskOperations"}, priority = 1)
    public void testCreateTask() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Task 1", "Desc",
                LocalDateTime.now().plusDays(1), Priority.HIGH, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);
        Assert.assertEquals(taskService.getTaskById(task.getTaskId()).getTitle(), "Task 1");
    }

    @Test(groups = {"taskOperations"}, dependsOnMethods = "testCreateTask", priority = 2)
    public void testUpdateTask() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Task 2", "Desc",
                LocalDateTime.now().plusDays(1), Priority.LOW, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);

        task.setTitle("Updated Task 2");
        taskService.updateTask(task.getTaskId(), task);

        Assert.assertEquals(taskService.getTaskById(task.getTaskId()).getTitle(), "Updated Task 2");
    }

    @Test(groups = {"validation"}, expectedExceptions = DuplicateTaskException.class, priority = 3)
    public void testDuplicateTaskThrowsException() throws Exception {
        String id = UUID.randomUUID().toString();
        Task task1 = new Task(id, "Duplicate Task", "Desc",
                LocalDateTime.now().plusDays(1), Priority.MEDIUM, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task1);

        Task task2 = new Task(id, "Duplicate Task 2", "Desc",
                LocalDateTime.now().plusDays(1), Priority.MEDIUM, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task2); // Should throw DuplicateTaskException
    }

    @Test(groups = {"filtering"}, priority = 4)
    public void testGetTasksByStatus() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Task 3", "Desc",
                LocalDateTime.now().plusDays(1), Priority.MEDIUM, Status.IN_PROGRESS,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);

        Assert.assertEquals(taskService.getTasksByStatus(Status.IN_PROGRESS).size(), 1);
    }
}

