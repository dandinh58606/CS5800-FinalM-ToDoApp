import java.time.LocalDate;
import java.util.UUID;

public abstract class Task {
    protected final String id;
    protected final String title;
    protected LocalDate dueDate;
    protected TaskState state;
    protected final TaskMetadataFlyweight metadata;
    protected boolean wasOverdue;

    protected Task(String title, LocalDate dueDate, TaskMetadataFlyweight metadata) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be null or blank.");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date cannot be null.");
        }
        if (metadata == null) {
            throw new IllegalArgumentException("Task metadata cannot be null.");
        }
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.dueDate = dueDate;
        this.metadata = metadata;
        this.state = new TodoState();
        this.wasOverdue = false;
    }

    public void start() {
        state.start(this);
    }

    public void complete() {
        state.complete(this);
    }

    public void markOverdue() {
        state.markOverdue(this);
    }

    public void setState(TaskState state) {
        if (state == null) {
            throw new IllegalArgumentException("State cannot be null.");
        }
        this.state = state;
    }

    public void flagWasOverdue() {
        this.wasOverdue = true;
    }

    public boolean isCompleted() {
        return state instanceof CompletedState;
    }

    public boolean isOverdue() {
        return state instanceof OverdueState;
    }

    public boolean isUrgent() {
        return false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public TaskState getState() {
        return state;
    }

    public String getStateName() {
        return state.getStateName();
    }

    public TaskMetadataFlyweight getMetadata() {
        return metadata;
    }

    public boolean isWasOverdue() {
        return wasOverdue;
    }

    public String getDisplaySummary() {
        String overdueTag = wasOverdue ? " [LATE]" : "";
        return String.format("%s %s (Due: %s) [%s]%s",
                metadata.getCliBadge(), title, dueDate, getStateName(), overdueTag);
    }
}