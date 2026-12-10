import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskManagerFacade {
    private final TaskRepository repository;
    private final TaskFactory taskFactory;
    private TaskFilterStrategy filterStrategy;

    public TaskManagerFacade() {
        this(TaskRepository.getInstance(), new TaskFactory(new TaskMetadataFactory()), new AllActiveFilterStrategy());
    }

    public TaskManagerFacade(TaskRepository repository, TaskFactory taskFactory, TaskFilterStrategy initialStrategy) {
        if (repository == null) {
            throw new IllegalArgumentException("TaskRepository cannot be null.");
        }
        if (taskFactory == null) {
            throw new IllegalArgumentException("TaskFactory cannot be null.");
        }
        if (initialStrategy == null) {
            throw new IllegalArgumentException("Initial TaskFilterStrategy cannot be null.");
        }
        this.repository = repository;
        this.taskFactory = taskFactory;
        this.filterStrategy = initialStrategy;
    }

    public Task addTask(String type, String title, LocalDate dueDate, String category) {
        Task task = taskFactory.createTask(type, title, dueDate, category);
        repository.save(task);
        return task;
    }

    public Task addTask(
            String type,
            String title,
            LocalDate dueDate,
            String category,
            int recurrenceIntervalDays,
            int priorityLevel
    ) {
        Task task = taskFactory.createTask(type, title, dueDate, category, recurrenceIntervalDays, priorityLevel);
        repository.save(task);
        return task;
    }

    public void startTask(String taskId) {
        Task task = requireTask(taskId);
        task.start();
    }

    public void completeTask(String taskId) {
        Task task = requireTask(taskId);
        task.complete();
    }

    public void markTaskOverdue(String taskId) {
        Task task = requireTask(taskId);
        task.markOverdue();
    }

    public void setFilterStrategy(TaskFilterStrategy filterStrategy) {
        if (filterStrategy == null) {
            throw new IllegalArgumentException("TaskFilterStrategy cannot be null.");
        }
        this.filterStrategy = filterStrategy;
    }

    public TaskFilterStrategy getFilterStrategy() {
        return filterStrategy;
    }

    public List<Task> getActiveTasks() {
        List<Task> activeFromIterator = collectActiveTasksFromIterator();
        return filterStrategy.filter(activeFromIterator);
    }

    public List<Task> getOverdueTasks() {
        List<Task> overdue = new ArrayList<>();
        TaskIterator iterator = repository.createOverdueIterator();
        while (iterator.hasNext()) {
            overdue.add(iterator.next());
        }
        return overdue;
    }

    public List<Task> getAllStoredTasks() {
        return repository.getAllTasks();
    }

    private List<Task> collectActiveTasksFromIterator() {
        List<Task> activeTasks = new ArrayList<>();
        TaskIterator iterator = repository.createActiveIterator();
        while (iterator.hasNext()) {
            activeTasks.add(iterator.next());
        }
        return activeTasks;
    }

    private Task requireTask(String taskId) {
        return repository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("No task found with ID: " + taskId));
    }
}
