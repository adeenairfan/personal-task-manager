package com.taskmanager.personal_task_manager.service;

import com.taskmanager.personal_task_manager.model.Priority;
import com.taskmanager.personal_task_manager.model.Status;
import com.taskmanager.personal_task_manager.model.Task;
import com.taskmanager.personal_task_manager.repository.TaskRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class ReportService {

    private final TaskRepository taskRepository;

    public ReportService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public long countTasksByStatus(Status status) {
        return taskRepository.findAll().stream().filter(task -> task.getStatus() == status).count();
    }

    public long countTasksByPriority(Priority priority) {
        return taskRepository.findAll().stream().filter(task -> task.getPriority() == priority).count();
    }

    public Map<Status, Long> getTaskStatusReport() {
        return taskRepository.findAll().stream().collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
    }

    public Map<Priority, Long> getTaskPriorityReport() {
        return taskRepository.findAll().stream().collect(Collectors.groupingBy(Task::getPriority, Collectors.counting()));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll().stream().collect(Collectors.toList());
    }
}
