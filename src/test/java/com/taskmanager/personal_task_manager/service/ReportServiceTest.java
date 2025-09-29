package com.taskmanager.personal_task_manager.service;


import com.taskmanager.personal_task_manager.model.*;
import com.taskmanager.personal_task_manager.util.*;
import com.taskmanager.personal_task_manager.repository.*;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class ReportServiceTest {

    private ReportService reportService;
    private TaskService taskService;

    @BeforeMethod
    public void setUp() {
        TaskRepository taskRepository = new TaskRepository();
        reportService = new ReportService(taskRepository);
        taskService = new TaskService(taskRepository, new TaskValidator());
    }

    @Test
    public void testTaskReports() throws Exception {
        Task task1 = new Task(UUID.randomUUID().toString(), "High Priority", "Desc",
                LocalDateTime.now().plusDays(2), Priority.HIGH, Status.PENDING,
                null, LocalDateTime.now(), LocalDateTime.now());
        Task task2 = new Task(UUID.randomUUID().toString(), "Low Priority", "Desc",
                LocalDateTime.now().plusDays(2), Priority.LOW, Status.COMPLETED,
                null, LocalDateTime.now(), LocalDateTime.now());

        taskService.createTask(task1);
        taskService.createTask(task2);

        Map<Priority, Long> priorityReport = reportService.getTaskPriorityReport();
        Assert.assertEquals(priorityReport.get(Priority.HIGH).longValue(), 1);

        Map<Status, Long> statusReport = reportService.getTaskStatusReport();
        Assert.assertEquals(statusReport.get(Status.PENDING).longValue(), 1);
    }
}
