package com.taskmanager.personal_task_manager.service;


import com.taskmanager.personal_task_manager.exception.*;
import com.taskmanager.personal_task_manager.model.*;
import com.taskmanager.personal_task_manager.repository.TaskRepository;
import com.taskmanager.personal_task_manager.util.DateValidator;
import com.taskmanager.personal_task_manager.util.TaskValidator;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@SuppressWarnings("unused")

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

    @Test(testName = "Valid task creation should succeed", groups = "taskOperations")
    public void testCreateTaskSuccess() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Task 1", "Description",
                LocalDateTime.now().plusDays(1), Priority.HIGH, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());

        Task created = taskService.createTask(task);
        Assert.assertNotNull(created);
        Assert.assertEquals(created.getTitle(), "Task 1");
    }

    @Test(expectedExceptions = DuplicateTaskException.class, groups = "validation")
    public void testDuplicateTaskThrowsException() throws Exception {
        String taskId = UUID.randomUUID().toString();
        Task task1 = new Task(taskId, "Task 1", "Description",
                LocalDateTime.now().plusDays(1), Priority.HIGH, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        Task task2 = new Task(taskId, "Task 2", "Description",
                LocalDateTime.now().plusDays(1), Priority.LOW, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());

        taskService.createTask(task1);
        taskService.createTask(task2); // should throw
    }

    @Test(expectedExceptions = InvalidDateException.class, groups = "validation")
    public void testInvalidDateThrowsException() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Invalid Date Task", "Desc",
                LocalDateTime.now().minusDays(1), Priority.MEDIUM, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);
    }

    @DataProvider(name = "priorityData")
    public Object[][] providePriorities() {
        return new Object[][] {
                { Priority.HIGH },
                { Priority.MEDIUM },
                { Priority.LOW }
        };
    }

    @Test(dataProvider = "priorityData", groups = "filtering")
    public void testGetTasksByPriority(Priority priority) throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Priority Task", "Desc",
                LocalDateTime.now().plusDays(2), priority, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);

        List<Task> result = taskService.getTasksByPriority(priority);
        Assert.assertTrue(result.stream().allMatch(t -> t.getPriority() == priority));
    }

    @Test(groups = "filtering")
    public void testGetTasksByStatus() throws Exception {
        Task task = new Task(UUID.randomUUID().toString(), "Pending Task", "Desc",
                LocalDateTime.now().plusDays(3), Priority.LOW, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());
        taskService.createTask(task);

        List<Task> pendingTasks = taskService.getTasksByStatus(Status.PENDING);
        Assert.assertFalse(pendingTasks.isEmpty());
    }

    @Test(groups = "filtering")
    public void testGetOverdueTasks() throws Exception {
        Task overdue = new Task(UUID.randomUUID().toString(), "Overdue Task", "Desc",
                LocalDateTime.now().minusDays(2), Priority.HIGH, Status.PENDING,
                testCategory, LocalDateTime.now(), LocalDateTime.now());

        try {
            taskService.createTask(overdue);
        } catch (InvalidDateException e) {
            // expected for creation
        }

        List<Task> overdueTasks = taskService.getOverdueTasks();
        Assert.assertTrue(overdueTasks.isEmpty(), "Overdue tasks should not be allowed at creation");
    }
}
