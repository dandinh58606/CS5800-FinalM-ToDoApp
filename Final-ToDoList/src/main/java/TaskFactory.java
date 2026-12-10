import java.time.LocalDate;

public class TaskFactory {
    private final TaskMetadataFactory metadataFactory;

    public TaskFactory(TaskMetadataFactory metadataFactory) {
        if (metadataFactory == null) {
            throw new IllegalArgumentException("TaskMetadataFactory cannot be null.");
        }
        this.metadataFactory = metadataFactory;
    }

    public Task createTask(String type, String title, LocalDate dueDate, String category) {
        return createTask(type, title, dueDate, category, 7, 2);
    }

    public Task createTask(
            String type,
            String title,
            LocalDate dueDate,
            String category,
            int recurrenceIntervalDays,
            int priorityLevel
    ) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Task type cannot be null or blank.");
        }

        TaskMetadataFlyweight metadata = metadataFactory.getMetadata(category);
        String normalizedType = type.trim().toUpperCase();

        return switch (normalizedType) {
            case "ONE_TIME", "ONETIME" -> new OneTimeTask(title, dueDate, metadata);
            case "RECURRING" -> new RecurringTask(title, dueDate, metadata, recurrenceIntervalDays);
            case "URGENT" -> new UrgentTask(title, dueDate, metadata, priorityLevel);
            default -> throw new IllegalArgumentException("Unsupported task type: " + type);
        };
    }
}
