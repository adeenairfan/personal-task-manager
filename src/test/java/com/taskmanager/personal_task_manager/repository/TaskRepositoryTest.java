package com.taskmanager.personal_task_manager.repository;

import com.taskmanager.personal_task_manager.model.*;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.util.UUID;

public class TaskRepositoryTest {

    private TaskRepository taskRepository;

    @BeforeMethod
    public void setUp() {
        taskRepository = new TaskRepository();
    }

    @Test
    public void testSaveAndFindTask() {
        Task task = new Task(UUID.randomUUID().toString(), "Repo Task", "Desc",
                LocalDateTime.now().plusDays(1), Priority.MEDIUM, Status.PENDING,
                null, LocalDateTime.now(), LocalDateTime.now());
        taskRepository.save(task);

        Task found = taskRepository.findById(task.getTaskId());
        Assert.assertEquals(found.getTitle(), "Repo Task");
    }

    @Test
    public void testDeleteTask() {
        String taskId = UUID.randomUUID().toString();
        Task task = new Task(taskId, "To Delete", "Desc",
                LocalDateTime.now().plusDays(1), Priority.LOW, Status.PENDING,
                null, LocalDateTime.now(), LocalDateTime.now());
        taskRepository.save(task);

        taskRepository.delete(taskId);
        Assert.assertFalse(taskRepository.exists(taskId));
    }
}
