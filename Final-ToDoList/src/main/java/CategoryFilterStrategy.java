import java.util.List;
import java.util.stream.Collectors;

public class CategoryFilterStrategy implements TaskFilterStrategy {
    private final String targetCategory;

    public CategoryFilterStrategy(String targetCategory) {
        if (targetCategory == null || targetCategory.isBlank()) {
            throw new IllegalArgumentException("Target category cannot be null or blank.");
        }
        this.targetCategory = targetCategory.trim();
    }

    @Override
    public List<Task> filter(List<Task> tasks) {
        if (tasks == null) {
            return List.of();
        }
        return tasks.stream()
                .filter(task -> task != null && !task.isCompleted())
                .filter(task -> task.getMetadata() != null
                        && task.getMetadata().getCategory().equalsIgnoreCase(targetCategory))
                .collect(Collectors.toList());
    }

    @Override
    public String getFilterName() {
        return "CATEGORY (" + targetCategory + ")";
    }
}
