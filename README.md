# Personal Task Manager (CLI)

A simple **Java-based Personal Task Manager** that lets you create, update, delete, and organize tasks from the command line.
It demonstrates **Core Java, OOP principles, custom exceptions, layered architecture, and a full TestNG test suite**.

---

-->Features

* Create, update, delete tasks
* Organize tasks by **categories** (Work, Health, etc.)
* Set task **priorities** (HIGH / MEDIUM / LOW)
* Track task **status** (PENDING / IN_PROGRESS / COMPLETED)
* Detect **overdue tasks**
* **Reminders & alerts** for upcoming/past due tasks
* Generate **reports** (e.g., count tasks by status/priority)
* Full **TestNG implementation** with exception testing, data-driven testing, and advanced features

---

-->Project Structure

```
src/main/java/com/taskmanager/personal_task_manager
├── App.java                  # CLI entry point
├── model/                    # Models (Task, Category, Priority, Status)
├── repository/               # Data access (TaskRepository, CategoryRepository)
├── service/                  # Business logic (TaskService, NotificationService, ReportService)
├── util/                     # Validation helpers
├── exception/                # Custom exceptions
└── persistence/              # FilePersistenceService (JSON storage)

src/test/java/com/taskmanager/personal_task_manager
├── service/                  # TaskServiceTest, CategoryServiceTest, etc.
├── repository/               # TaskRepositoryTest
└── util/                     # DateValidatorTest, TaskValidatorTest
```

---

--> Requirements

* Java 17 or later
* Maven 3.8+
* (Optional) Eclipse or IntelliJ IDE

---

--> **How to Run**

1. **Clone the repo**

   ```bash
   git clone <repo-url>
   cd personal-task-manager
   ```

2. **Build the project**

   ```bash
   mvn clean install
   ```

3. **Run the CLI app**

   ```bash
   mvn exec:java -Dexec.mainClass="com.taskmanager.personal_task_manager.App"
   ```

---

--> **Running Tests**

1. Run all tests:

   ```bash
   mvn test
   ```

2. You should see a green build with **all tests passing**.

The suite demonstrates:

* Exception testing (`expectedExceptions`)
* Data-driven testing with `@DataProvider`
* State-based testing (filtering, reports)
* Advanced TestNG features (`groups`, `priority`, `dependsOnMethods`)

---

--> **Example Demo Flow**

Here’s a quick way to demonstrate functionality:

1. **Create a task**: “Finish Capstone Report” (HIGH priority, due tomorrow).
2. **Update task status**: Change from `PENDING` → `IN_PROGRESS`.
3. **Filter tasks**: Show tasks only in the “Work” category.
4. **Overdue task**: Create one with yesterday’s date → see overdue alert.
5. **Restart app**: Old tasks reload from `tasks.json`.
6. **Run tests**: Show green TestNG results (`mvn test`).

---

--> **Core Concepts Shown**

* **OOP Principles** → Encapsulation, Abstraction, Inheritance (exceptions), Polymorphism (test usage)
* **SOLID Principles** →

  * SRP: Each class has a single responsibility
  * OCP: Open for extension (e.g., new task statuses)
  * LSP: Exceptions follow hierarchy
  * ISP/DIP: Partially applied, could improve with interfaces
* **Design Patterns** → Repository Pattern, Service Layer, Layered Architecture, Validator Pattern
* **Exception Handling** → Custom checked exceptions for safe error handling
* **Testing Strategy** → Exception tests, data-driven tests, state-based tests, advanced TestNG features

---

--> **Future Improvements**

* Add database storage (SQLite/H2) instead of JSON file.
* Add CLI menus for interactive user commands.
* Add immutability to models for safer task handling.
* Extend notifications (email/SMS integration).

---

--> **Author**

* Built as part of **Capstone Assessment Project**.
* Focused on **Java backend design, exception safety, and robust testing**.


