import java.time.LocalDate;

public class UrgentTask extends Task {
    private final int priorityLevel;

    public UrgentTask(String title, LocalDate dueDate, TaskMetadataFlyweight metadata, int priorityLevel) {
        super(title, dueDate, metadata);
        if (priorityLevel < 1 || priorityLevel > 5) {
            throw new IllegalArgumentException("Priority level must be between 1 and 5.");
        }
        this.priorityLevel = priorityLevel;
    }

    @Override
    public boolean isUrgent() {
        return true;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    @Override
    public String getDisplaySummary() {
        return "[PRIORITY P" + priorityLevel + "] " + super.getDisplaySummary();
    }
}
