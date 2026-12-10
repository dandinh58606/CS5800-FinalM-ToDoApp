import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 12, 9);
        TaskManagerFacade facade = new TaskManagerFacade();

        System.out.println("=== 1. Adding Tasks (Factory + Flyweight + Singleton) ===");
        Task t1 = facade.addTask("ONE_TIME", "Pay apartment rent", today.plusDays(3), "Personal");
        Task t2 = facade.addTask("URGENT", "Submit CS5800 Final Project", today.plusDays(2), "School", 7, 1);
        Task t3 = facade.addTask("RECURRING", "Weekly Algorithm Practice", today.plusDays(5), "School", 7, 2);
        Task t4 = facade.addTask("ONE_TIME", "Plan Q1 Roadmap", today.plusDays(18), "Work");

        printTaskList("Initial Active Tasks (AllActiveFilterStrategy)", facade.getActiveTasks());

        System.out.println("\n=== 2. Marking a Task In Progress (State Pattern) ===");
        facade.startTask(t2.getId());
        printTaskList("Active Tasks After Starting CS5800 Final", facade.getActiveTasks());

        System.out.println("\n=== 3. Filtering Tasks (Strategy Pattern) ===");
        facade.setFilterStrategy(new WeeklyFilterStrategy(today));
        printTaskList("Weekly View (Next 7 Days)", facade.getActiveTasks());

        facade.setFilterStrategy(new UrgentOnlyFilterStrategy());
        printTaskList("Urgent Only View", facade.getActiveTasks());

        facade.setFilterStrategy(new CategoryFilterStrategy("School"));
        printTaskList("Category View: School", facade.getActiveTasks());

        System.out.println("\n=== 4. Completing a One-Time Task vs. Recurring Task ===");
        facade.completeTask(t1.getId()); // One-time task moves to COMPLETED (hidden from active view)
        facade.completeTask(t3.getId()); // Recurring task advances due date +7d and stays TODO

        facade.setFilterStrategy(new AllActiveFilterStrategy());
        printTaskList("Active Tasks After Completing Rent & Cycling Recurring Task", facade.getActiveTasks());

        System.out.println("\n=== 5. Invalid State Transition Guardrail ===");
        try {
            facade.startTask(t1.getId()); // Already COMPLETED
        } catch (IllegalStateException ex) {
            System.out.println("Caught expected error without crashing: " + ex.getMessage());
        }

        System.out.println("\nTotal tasks retained in TaskRepository: " + facade.getAllStoredTasks().size());
        System.out.println("T4 ID reference check: " + t4.getTitle());
    }

    private static void printTaskList(String header, List<Task> tasks) {
        System.out.println("-- " + header + " (" + tasks.size() + ") --");
        for (Task task : tasks) {
            System.out.println("  * " + task.getDisplaySummary());
        }
    }
}
