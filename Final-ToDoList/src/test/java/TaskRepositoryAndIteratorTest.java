import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class TaskRepositoryAndIteratorTest {

    private TaskRepository repository;
    private TaskMetadataFlyweight metadata;

    @BeforeEach
    void setUp() {
        repository = TaskRepository.getInstance();
        repository.clearAll();
        metadata = new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");
    }

    @Test
    void singletonReturnsSameInstance() {
        TaskRepository secondRef = TaskRepository.getInstance();
        assertSame(repository, secondRef);
    }

    @Test
    void savesAndFindsTaskById() {
        Task task = new OneTimeTask("Read Chapter 4", LocalDate.now().plusDays(2), metadata);
        repository.save(task);

        assertTrue(repository.findById(task.getId()).isPresent());
        assertEquals("Read Chapter 4", repository.findById(task.getId()).get().getTitle());
        assertEquals(1, repository.getAllTasks().size());
    }

    @Test
    void activeTaskIteratorSkipsCompletedTasksWhileKeepingThemInRepository() {
        Task activeTask = new OneTimeTask("Active Task", LocalDate.now().plusDays(3), metadata);
        Task completedTask = new OneTimeTask("Done Task", LocalDate.now().plusDays(1), metadata);
        completedTask.complete();

        repository.save(activeTask);
        repository.save(completedTask);

        assertEquals(2, repository.getAllTasks().size(), "Repository still retains completed tasks.");

        TaskIterator iterator = repository.createActiveIterator();
        List<Task> iterated = new ArrayList<>();
        while (iterator.hasNext()) {
            iterated.add(iterator.next());
        }

        assertEquals(1, iterated.size());
        assertEquals("Active Task", iterated.get(0).getTitle());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void overdueTaskIteratorReturnsOnlyOverdueTasks() {
        Task overdueTask = new OneTimeTask("Late Assignment", LocalDate.now().minusDays(2), metadata);
        overdueTask.markOverdue();

        Task normalTask = new OneTimeTask("Upcoming Assignment", LocalDate.now().plusDays(4), metadata);

        repository.save(overdueTask);
        repository.save(normalTask);

        TaskIterator iterator = repository.createOverdueIterator();
        List<Task> overdueList = new ArrayList<>();
        while (iterator.hasNext()) {
            overdueList.add(iterator.next());
        }

        assertEquals(1, overdueList.size());
        assertEquals("Late Assignment", overdueList.get(0).getTitle());
    }
}
