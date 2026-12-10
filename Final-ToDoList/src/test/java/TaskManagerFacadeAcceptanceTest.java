import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TaskManagerFacadeAcceptanceTest {

    private TaskManagerFacade facade;
    private LocalDate today;

    @BeforeEach
    void setUp() {
        TaskRepository.getInstance().clearAll();
        today = LocalDate.of(2026, 12, 9);
        facade = new TaskManagerFacade();
    }

    @Test
    void story1_openProgramAndSeeAllActiveTasks() {
        facade.addTask("ONE_TIME", "Buy groceries", today.plusDays(2), "Personal");
        facade.addTask("URGENT", "Prepare final slides", today.plusDays(1), "School", 7, 1);

        List<Task> visible = facade.getActiveTasks();
        assertEquals(2, visible.size());
    }

    @Test
    void story2_addNewTasksKeepsListUpToDate() {
        facade.addTask("ONE_TIME", "Initial Task", today.plusDays(4), "Work");
        assertEquals(1, facade.getActiveTasks().size());

        facade.addTask("RECURRING", "Review PRs", today.plusDays(2), "Work", 7, 2);
        assertEquals(2, facade.getActiveTasks().size());
    }

    @Test
    void story3_filterTasksToHighlightImportantItems() {
        facade.addTask("URGENT", "Critical Patch", today.plusDays(2), "Work", 7, 1);
        facade.addTask("ONE_TIME", "Future Trip", today.plusDays(25), "Personal");
        facade.addTask("ONE_TIME", "Study Session", today.plusDays(4), "School");

        facade.setFilterStrategy(new WeeklyFilterStrategy(today));
        assertEquals(2, facade.getActiveTasks().size());

        facade.setFilterStrategy(new UrgentOnlyFilterStrategy());
        List<Task> urgentOnly = facade.getActiveTasks();
        assertEquals(1, urgentOnly.size());
        assertEquals("Critical Patch", urgentOnly.get(0).getTitle());

        facade.setFilterStrategy(new CategoryFilterStrategy("School"));
        List<Task> schoolOnly = facade.getActiveTasks();
        assertEquals(1, schoolOnly.size());
        assertEquals("Study Session", schoolOnly.get(0).getTitle());
    }

    @Test
    void story4_markTaskInProgressTracksCurrentWork() {
        Task task = facade.addTask("ONE_TIME", "Draft Architecture Notes", today.plusDays(3), "School");
        facade.startTask(task.getId());

        assertEquals("IN_PROGRESS", task.getStateName());
        assertTrue(facade.getActiveTasks().contains(task));
    }

    @Test
    void story5_markTaskCompleteRemovesFromActiveTodoList() {
        Task task = facade.addTask("ONE_TIME", "Send Status Update", today.plusDays(1), "Work");
        facade.startTask(task.getId());
        facade.completeTask(task.getId());

        assertTrue(task.isCompleted());
        assertFalse(facade.getActiveTasks().contains(task));
        assertEquals(0, facade.getActiveTasks().size());
        assertEquals(1, facade.getAllStoredTasks().size(), "Completed task remains in repository history.");
    }

    @Test
    void invalidTransitionThrowsIllegalStateExceptionWithoutCorruptingState() {
        Task task = facade.addTask("ONE_TIME", "Finish Report", today.plusDays(2), "Work");
        facade.completeTask(task.getId());

        assertThrows(IllegalStateException.class, () -> facade.startTask(task.getId()));
        assertEquals("COMPLETED", task.getStateName());
    }
}
