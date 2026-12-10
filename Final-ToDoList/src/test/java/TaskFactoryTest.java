import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TaskFactoryTest {

    private TaskMetadataFactory metadataFactory;
    private TaskFactory taskFactory;

    @BeforeEach
    void setUp() {
        metadataFactory = new TaskMetadataFactory();
        taskFactory = new TaskFactory(metadataFactory);
    }

    @Test
    void createsOneTimeTaskWithSharedFlyweightMetadata() {
        LocalDate due = LocalDate.of(2026, 12, 12);
        Task t1 = taskFactory.createTask("ONE_TIME", "Pay Rent", due, "Personal");
        Task t2 = taskFactory.createTask("onetime", "Buy Groceries", due, "Personal");

        assertInstanceOf(OneTimeTask.class, t1);
        assertInstanceOf(OneTimeTask.class, t2);
        assertSame(t1.getMetadata(), t2.getMetadata(), "Tasks in same category should share Flyweight metadata.");
        assertEquals("TODO", t1.getStateName());
    }

    @Test
    void createsRecurringTaskWithCustomInterval() {
        LocalDate due = LocalDate.of(2026, 12, 10);
        Task task = taskFactory.createTask("RECURRING", "Team Sync", due, "Work", 14, 2);

        assertInstanceOf(RecurringTask.class, task);
        RecurringTask recurring = (RecurringTask) task;
        assertEquals(14, recurring.getRecurrenceIntervalDays());
    }

    @Test
    void createsUrgentTaskWithCustomPriority() {
        LocalDate due = LocalDate.of(2026, 12, 11);
        Task task = taskFactory.createTask("URGENT", "Submit Final Project", due, "School", 7, 1);

        assertInstanceOf(UrgentTask.class, task);
        assertTrue(task.isUrgent());
        UrgentTask urgent = (UrgentTask) task;
        assertEquals(1, urgent.getPriorityLevel());
    }

    @Test
    void throwsOnNullOrUnsupportedTaskType() {
        LocalDate due = LocalDate.now().plusDays(1);
        assertThrows(IllegalArgumentException.class,
                () -> taskFactory.createTask(null, "Task", due, "Work"));
        assertThrows(IllegalArgumentException.class,
                () -> taskFactory.createTask("UNKNOWN", "Task", due, "Work"));
    }

    @Test
    void rejectsNullMetadataFactory() {
        assertThrows(IllegalArgumentException.class, () -> new TaskFactory(null));
    }
}
