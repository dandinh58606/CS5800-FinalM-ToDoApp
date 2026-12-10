import java.util.List;
import java.util.stream.Collectors;

public class AllActiveFilterStrategy implements TaskFilterStrategy {

    @Override
    public List<Task> filter(List<Task> tasks) {
        if (tasks == null) {
            return List.of();
        }
        return tasks.stream()
                .filter(task -> task != null && !task.isCompleted())
                .collect(Collectors.toList());
    }

    @Override
    public String getFilterName() {
        return "ALL_ACTIVE";
    }
}
