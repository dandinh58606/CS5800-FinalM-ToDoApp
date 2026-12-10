import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TaskStateTest {

    private Task task;

    // Minimal concrete stub to test base Task + State transitions in isolation
    private static class DummyTask extends Task {
        DummyTask(String title, LocalDate dueDate, TaskMetadataFlyweight metadata) {
            super(title, dueDate, metadata);
        }
    }

    @BeforeEach
    void setUp() {
        TaskMetadataFlyweight metadata = new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");
        task = new DummyTask("Finish UML Diagrams", LocalDate.now().plusDays(2), metadata);
    }

    @Test
    void newTaskStartsInTodoState() {
        assertEquals("TODO", task.getStateName());
        assertFalse(task.isCompleted());
        assertFalse(task.isWasOverdue());
    }

    @Test
    void validLifecycleTodoToInProgressToCompleted() {
        task.start();
        assertEquals("IN_PROGRESS", task.getStateName());

        task.complete();
        assertEquals("COMPLETED", task.getStateName());
        assertTrue(task.isCompleted());
    }

    @Test
    void overdueTaskCanStillMoveToInProgressAndCompleteWhilePreservingLateFlag() {
        task.markOverdue();
        assertEquals("OVERDUE", task.getStateName());
        assertTrue(task.isOverdue());
        assertTrue(task.isWasOverdue());

        task.start();
        assertEquals("IN_PROGRESS", task.getStateName());
        assertTrue(task.isWasOverdue());

        task.complete();
        assertTrue(task.isCompleted());
        assertTrue(task.isWasOverdue());
        assertTrue(task.getDisplaySummary().contains("[LATE]"));
    }

    @Test
    void startingAlreadyInProgressTaskThrowsException() {
        task.start();
        assertThrows(IllegalStateException.class, () -> task.start());
    }

    @Test
    void completedTaskRejectsFurtherTransitions() {
        task.complete();
        assertThrows(IllegalStateException.class, () -> task.start());
        assertThrows(IllegalStateException.class, () -> task.complete());
        assertThrows(IllegalStateException.class, () -> task.markOverdue());
    }
}
