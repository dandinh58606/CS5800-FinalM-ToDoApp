import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TaskFilterStrategyTest {

    private TaskMetadataFlyweight schoolMeta;
    private TaskMetadataFlyweight workMeta;
    private LocalDate baseDate;

    private Task schoolWeeklyUrgent;
    private Task workLaterTask;
    private Task completedUrgentTask;

    @BeforeEach
    void setUp() {
        schoolMeta = new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");
        workMeta = new TaskMetadataFlyweight("Work", "[WORK]", "#8B5CF6");
        baseDate = LocalDate.of(2026, 12, 9);

        schoolWeeklyUrgent = new UrgentTask("CS5800 Final", baseDate.plusDays(2), schoolMeta, 1);
        workLaterTask = new OneTimeTask("Q1 Planning", baseDate.plusDays(20), workMeta);
        completedUrgentTask = new UrgentTask("Old Bug Fix", baseDate.plusDays(1), schoolMeta, 2);
        completedUrgentTask.complete();
    }

    @Test
    void allActiveFilterExcludesCompletedTasks() {
        TaskFilterStrategy strategy = new AllActiveFilterStrategy();
        List<Task> result = strategy.filter(List.of(schoolWeeklyUrgent, workLaterTask, completedUrgentTask));

        assertEquals(2, result.size());
        assertFalse(result.contains(completedUrgentTask));
    }

    @Test
    void weeklyFilterReturnsActiveTasksWithinSevenDays() {
        TaskFilterStrategy strategy = new WeeklyFilterStrategy(baseDate);
        List<Task> result = strategy.filter(List.of(schoolWeeklyUrgent, workLaterTask, completedUrgentTask));

        assertEquals(1, result.size());
        assertEquals("CS5800 Final", result.get(0).getTitle());
    }

    @Test
    void urgentOnlyFilterReturnsOnlyActiveUrgentTasks() {
        TaskFilterStrategy strategy = new UrgentOnlyFilterStrategy();
        List<Task> result = strategy.filter(List.of(schoolWeeklyUrgent, workLaterTask, completedUrgentTask));

        assertEquals(1, result.size());
        assertEquals("CS5800 Final", result.get(0).getTitle());
    }

    @Test
    void categoryFilterMatchesCaseInsensitivelyAndExcludesCompleted() {
        TaskFilterStrategy strategy = new CategoryFilterStrategy("school");
        List<Task> result = strategy.filter(List.of(schoolWeeklyUrgent, workLaterTask, completedUrgentTask));

        assertEquals(1, result.size());
        assertEquals("CS5800 Final", result.get(0).getTitle());
    }
}
