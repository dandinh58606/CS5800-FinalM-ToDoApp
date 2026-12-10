import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TaskSubclassesTest {

    private TaskMetadataFlyweight metadata;

    @BeforeEach
    void setUp() {
        metadata = new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");
    }

    @Test
    void oneTimeTaskCompletesNormally() {
        LocalDate due = LocalDate.of(2026, 12, 11);
        OneTimeTask task = new OneTimeTask("Submit CS5800 Final", due, metadata);

        assertFalse(task.isUrgent());
        task.start();
        task.complete();

        assertTrue(task.isCompleted());
        assertEquals("COMPLETED", task.getStateName());
        assertEquals(due, task.getDueDate());
    }

    @Test
    void recurringTaskAdvancesDueDateAndCyclesBackToTodoOnComplete() {
        LocalDate initialDue = LocalDate.of(2026, 12, 10);
        RecurringTask task = new RecurringTask("Weekly Algorithm Review", initialDue, metadata, 7);

        task.start();
        assertEquals("IN_PROGRESS", task.getStateName());

        task.complete();

        assertFalse(task.isCompleted(), "Recurring task should cycle back to active TODO instead of staying COMPLETED.");
        assertEquals("TODO", task.getStateName());
        assertEquals(LocalDate.of(2026, 12, 17), task.getDueDate());
        assertTrue(task.getDisplaySummary().contains("[Repeats every 7d]"));
    }

    @Test
    void recurringTaskClearsOverdueFlagAfterCompletingCurrentCycle() {
        LocalDate initialDue = LocalDate.of(2026, 12, 1);
        RecurringTask task = new RecurringTask("Daily Standup Notes", initialDue, metadata, 1);

        task.markOverdue();
        assertTrue(task.isWasOverdue());

        task.complete();

        assertEquals("TODO", task.getStateName());
        assertFalse(task.isWasOverdue());
        assertEquals(LocalDate.of(2026, 12, 2), task.getDueDate());
    }

    @Test
    void recurringTaskRejectsNonPositiveInterval() {
        assertThrows(IllegalArgumentException.class,
                () -> new RecurringTask("Invalid Task", LocalDate.now(), metadata, 0));
    }

    @Test
    void urgentTaskReportsUrgentAndIncludesPriorityInSummary() {
        UrgentTask task = new UrgentTask("Fix Production Bug", LocalDate.now().plusDays(1), metadata, 1);

        assertTrue(task.isUrgent());
        assertEquals(1, task.getPriorityLevel());
        assertTrue(task.getDisplaySummary().startsWith("[PRIORITY P1]"));
    }

    @Test
    void urgentTaskRejectsOutOfRangePriority() {
        assertThrows(IllegalArgumentException.class,
                () -> new UrgentTask("Invalid Priority", LocalDate.now(), metadata, 6));
    }
}
