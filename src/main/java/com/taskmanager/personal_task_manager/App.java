package com.taskmanager.personal_task_manager;


import com.taskmanager.personal_task_manager.exception.*;
import com.taskmanager.personal_task_manager.model.*;
import com.taskmanager.personal_task_manager.repository.CategoryRepository;
import com.taskmanager.personal_task_manager.repository.TaskRepository;
import com.taskmanager.personal_task_manager.service.*;
import com.taskmanager.personal_task_manager.util.DateValidator;
import com.taskmanager.personal_task_manager.util.TaskValidator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

@SuppressWarnings("unused")

public class App {

    private static final Scanner scanner = new Scanner(System.in);

    private final TaskService taskService;
    private final CategoryService categoryService;
    private final NotificationService notificationService;
    private final ReportService reportService;

    public App() {
        TaskRepository taskRepository = new TaskRepository();
        CategoryRepository categoryRepository = new CategoryRepository();
        TaskValidator taskValidator = new TaskValidator();

        this.taskService = new TaskService(taskRepository, taskValidator);
        this.categoryService = new CategoryService(categoryRepository);
        this.notificationService = new NotificationService();
        this.reportService = new ReportService(taskRepository);
    }

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            try {
                switch (choice) {
                    case 1 -> createTask();
                    case 2 -> updateTask();
                    case 3 -> deleteTask();
                    case 4 -> viewTaskById();
                    case 5 -> listTasksByStatus();
                    case 6 -> listTasksByPriority();
                    case 7 -> listTasksByCategory();
                    case 8 -> listOverdueTasks();
                    case 9 -> createCategory();
                    case 10 -> listCategories();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
        System.out.println("Exiting Task Manager... Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n--- Personal Task Manager ---");
        System.out.println("1. Create Task");
        System.out.println("2. Update Task");
        System.out.println("3. Delete Task");
        System.out.println("4. View Task by ID");
        System.out.println("5. List Tasks by Status");
        System.out.println("6. List Tasks by Priority");
        System.out.println("7. List Tasks by Category");
        System.out.println("8. View Overdue Tasks");
        System.out.println("9. Create Category");
        System.out.println("10. View All Categories");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private void createTask() throws Exception {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter due date (yyyy-MM-dd or dd-MM-yyyy): ");
        String dueDateStr = scanner.nextLine();
        LocalDateTime dueDate = DateValidator.parseDate(dueDateStr);

        System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
        Priority priority = Priority.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Enter status (PENDING, IN_PROGRESS, COMPLETED): ");
        Status status = Status.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Enter category ID (or leave empty): ");
        String categoryId = scanner.nextLine();
        Category category = categoryId.isBlank() ? null : categoryService.getCategoryById(categoryId);

        Task task = new Task(
                UUID.randomUUID().toString(),
                title,
                description,
                dueDate,
                priority,
                status,
                category,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        taskService.createTask(task);
        System.out.println("Task created successfully!");
    }

    private void updateTask() throws Exception {
        System.out.print("Enter task ID to update: ");
        String taskId = scanner.nextLine();

        Task existing = taskService.getTaskById(taskId);

        System.out.print("Enter new title (" + existing.getTitle() + "): ");
        String title = scanner.nextLine();
        if (title.isBlank()) title = existing.getTitle();

        System.out.print("Enter new description (" + existing.getDescription() + "): ");
        String description = scanner.nextLine();
        if (description.isBlank()) description = existing.getDescription();

        System.out.print("Enter new due date (yyyy-MM-dd): ");
        String dueDateStr = scanner.nextLine();
        LocalDateTime dueDate = dueDateStr.isBlank() ? existing.getDueDate() : DateValidator.parseDate(dueDateStr);

        System.out.print("Enter new priority (HIGH, MEDIUM, LOW): ");
        String priorityStr = scanner.nextLine();
        Priority priority = priorityStr.isBlank() ? existing.getPriority() : Priority.valueOf(priorityStr.toUpperCase());

        System.out.print("Enter new status (PENDING, IN_PROGRESS, COMPLETED): ");
        String statusStr = scanner.nextLine();
        Status status = statusStr.isBlank() ? existing.getStatus() : Status.valueOf(statusStr.toUpperCase());

        Task updated = new Task(taskId, title, description, dueDate, priority, status,
                existing.getCategory(), existing.getCreatedDate(), LocalDateTime.now());

        taskService.updateTask(taskId, updated);
        System.out.println("Task updated successfully!");
    }

    private void deleteTask() throws Exception {
        System.out.print("Enter task ID to delete: ");
        String taskId = scanner.nextLine();
        taskService.deleteTask(taskId);
        System.out.println("Task deleted successfully!");
    }

    private void viewTaskById() throws Exception {
        System.out.print("Enter task ID: ");
        String taskId = scanner.nextLine();
        Task task = taskService.getTaskById(taskId);
        System.out.println(task);
    }

    private void listTasksByStatus() {
        System.out.print("Enter status (PENDING, IN_PROGRESS, COMPLETED): ");
        Status status = Status.valueOf(scanner.nextLine().toUpperCase());
        List<Task> tasks = taskService.getTasksByStatus(status);
        tasks.forEach(System.out::println);
    }

    private void listTasksByPriority() {
        System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
        Priority priority = Priority.valueOf(scanner.nextLine().toUpperCase());
        List<Task> tasks = taskService.getTasksByPriority(priority);
        tasks.forEach(System.out::println);
    }

    private void listTasksByCategory() {
        System.out.print("Enter category ID: ");
        String categoryId = scanner.nextLine();
        List<Task> tasks = taskService.getTasksByCategory(categoryId);
        tasks.forEach(System.out::println);
    }

    private void listOverdueTasks() {
        List<Task> tasks = taskService.getOverdueTasks();
        tasks.forEach(task -> {
            System.out.println(task);
            notificationService.sendOverdueAlert(task);
        });
    }

    private void createCategory() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        Category category = new Category(UUID.randomUUID().toString(), name, description);
        categoryService.createCategory(category);
        System.out.println("Category created successfully! ID: " + category.getCategoryId());
    }

    private void listCategories() {
        List<Category> categories = categoryService.getAllCategories();
        categories.forEach(System.out::println);
    }
}
