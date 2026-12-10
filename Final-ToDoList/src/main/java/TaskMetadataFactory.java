import java.util.HashMap;
import java.util.Map;

public class TaskMetadataFactory {
    private final Map<String, TaskMetadataFlyweight> cache = new HashMap<>();

    public TaskMetadataFlyweight getMetadata(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be null or blank.");
        }

        String normalizedKey = category.trim().toLowerCase();

        return cache.computeIfAbsent(normalizedKey, key -> createDefaultFlyweight(category.trim()));
    }

    public int getCacheSize() {
        return cache.size();
    }

    private TaskMetadataFlyweight createDefaultFlyweight(String cleanCategory) {
        return switch (cleanCategory.toLowerCase()) {
            case "school" -> new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");
            case "work" -> new TaskMetadataFlyweight("Work", "[WORK]", "#8B5CF6");
            case "personal" -> new TaskMetadataFlyweight("Personal", "[PERSONAL]", "#10B981");
            case "urgent" -> new TaskMetadataFlyweight("Urgent", "[URGENT]", "#EF4444");
            default -> new TaskMetadataFlyweight(cleanCategory, "[" + cleanCategory.toUpperCase() + "]", "#6B7280");
        };
    }
}
