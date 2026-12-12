# To-Do Task List App (Part 1 — Monolithic Application)

## Overview
This application is a single-process Java monolithic task scheduler and to-do list manager built to organize daily tasks in one consolidated place. It provides an easy, structured way to create one-time, recurring, and urgent tasks, track progress through task states, and filter upcoming work by priority or timeframe.

> **Course Note:** This project is Part 1 of the final project for **CS 5800: Advanced Software Engineering** at Cal Poly Pomona, demonstrating system design, object-oriented design patterns, refactoring, and automated testing. Per the project brief, **AI assistance was permitted and used** to accelerate scaffolding and iteration while focusing on problem modeling, design patterns, and code refactoring.

---

## App Features
- **Multiple Task Types:** Supports one-time tasks, recurring tasks, and urgent tasks with category labels, display badges, and due dates.
- **Category Styling & Metadata Reuse:** Shares normalized category metadata (badges, colors, and category labels) across tasks without duplicating objects in memory.
- **Task Lifecycle Management:** Moves tasks cleanly across states (`ToDo` → `InProgress` → `Completed`, as well as `Urgent`), automatically excluding completed tasks from active pending views.
- **Flexible View Filtering:** Filters tasks dynamically by all pending tasks, weekly tasks, high-priority tasks, or urgent tasks.
- **Sequential Collection Traversal:** Iterates over filtered task views cleanly without exposing underlying storage structures.
- **Everyday Walkthrough Demo (`Main.java`):** Demonstrates a realistic day of creating, updating, completing, and filtering tasks directly from the console.

---

## Set Up & Usage

### Prerequisites
- **Java Development Kit (JDK):** Java 17 or higher (tested on JDK 26)
- **Apache Maven:** 3.8+ (or IntelliJ IDEA with built-in Maven support)

### 1. Clone the Repository
Clone the repository onto your local machine and move into the Maven project folder:

    git clone [https://github.com/dandinh58606/CS5800-FinalM-ToDoApp.git](https://github.com/dandinh58606/CS5800-FinalM-ToDoApp.git)
    cd CS5800-FinalM-ToDoApp/Final-ToDoList

### 2. Compile & Run the Application (`Main`)
**Using Maven (Command Line):**

    mvn compile exec:java -Dexec.mainClass="Main"

*(Note: If `Main.java` is placed inside a package such as `todo.app`, run `mvn compile exec:java -Dexec.mainClass="todo.app.Main"` instead.)*

**Using IntelliJ IDEA:**
1. Open the `Final-ToDoList` directory as a Maven project.
2. Navigate to `src/main/java` and open `Main.java`.
3. Click the green **Run** button next to `public static void main(String[] args)` to run the everyday task walkthrough and inspect the console output.

### 3. Run the Unit Tests
**Using Maven (Command Line):**

    mvn test

**Using IntelliJ IDEA:**
1. Right-click `src/test/java` in the Project tool window.
2. Click **Run 'All Tests'** to execute the JUnit 5 test suite.

---

## Design Patterns Used (7 Patterns)
1. **Facade (`TaskManagerFacade`):** Provides a unified entry point for creating, updating, completing, and querying tasks without exposing internal subsystem wiring.
2. **Factory (`TaskFactory`):** Encapsulates creation of concrete task subclasses (`OneTimeTask`, `RecurringTask`, `UrgentTask`) based on task type.
3. **Flyweight (`TaskMetadataFlyweight` & `TaskMetadataFactory`):** Normalizes category keys and caches shared intrinsic category metadata across tasks.
4. **Singleton (`TaskRepository`):** Maintains a single shared in-memory task store across the monolithic application instance.
5. **State (`TaskState` — `ToDoState`, `InProgressState`, `UrgentState`, `CompletedState`):** Encapsulates state-specific behavior and transitions cleanly without large conditional blocks.
6. **Strategy (`TaskFilterStrategy` — `AllPendingFilterStrategy`, `WeeklyFilterStrategy`, `PriorityFilterStrategy`, `UrgentFilterStrategy`):** Swaps task-filtering criteria at runtime.
7. **Iterator (`TaskIterator` over `TaskCollection`):** Provides uniform `hasNext()` / `next()` traversal over filtered task lists.

---

## Project Structure

    Final-ToDoList/
    ├── pom.xml
    ├── src/
    │   ├── main/java/        # Domain packages (tasks, state, filtering, storage, app/Main)
    │   └── test/java/        # Feature-based JUnit 5 unit tests
    └── UML Diagrams/         # Architecture, class, sequence, and activity diagrams
