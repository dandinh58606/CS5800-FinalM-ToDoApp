import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class TaskRepository implements TaskCollection {
    private static volatile TaskRepository instance;
    private final List<Task> tasks = new ArrayList<>();

    private TaskRepository() {
    }

    public static TaskRepository getInstance() {
        if (instance == null) {
            synchronized (TaskRepository.class) {
                if (instance == null) {
                    instance = new TaskRepository();
                }
            }
        }
        return instance;
    }

    public void save(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        tasks.removeIf(existing -> existing.getId().equals(task.getId()));
        tasks.add(task);
    }

    public Optional<Task> findById(String taskId) {
        if (taskId == null || taskId.isBlank()) {
            return Optional.empty();
        }
        return tasks.stream()
                .filter(t -> t.getId().equals(taskId))
                .findFirst();
    }

    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public void clearAll() {
        tasks.clear();
    }

    @Override
    public TaskIterator createActiveIterator() {
        return new ActiveTaskIterator(new ArrayList<>(tasks));
    }

    @Override
    public TaskIterator createOverdueIterator() {
        return new OverdueTaskIterator(new ArrayList<>(tasks));
    }
}
