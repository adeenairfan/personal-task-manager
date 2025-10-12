package com.taskmanager.personal_task_manager.service;

import com.taskmanager.personal_task_manager.model.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.util.UUID;

public class NotificationServiceTest {

    private NotificationService notificationService;
    private Task sampleTask;

    @BeforeMethod
    public void setUp() {
        notificationService = new NotificationService();
        sampleTask = new Task(
                UUID.randomUUID().toString(),
                "Sample Task",
                "For notification testing",
                LocalDateTime.now().plusDays(1),
                Priority.HIGH,
                Status.PENDING,
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    @Test
    public void testSendReminder() {
        notificationService.sendReminder(sampleTask);
    }

    @Test
    public void testSendOverdueAlert() {
        Task overdueTask = new Task(
                UUID.randomUUID().toString(),
                "Overdue Task",
                "Already due",
                LocalDateTime.now().minusDays(1),
                Priority.LOW,
                Status.PENDING,
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        notificationService.sendOverdueAlert(overdueTask);
    }
}
