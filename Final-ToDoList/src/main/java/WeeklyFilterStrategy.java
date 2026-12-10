import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class WeeklyFilterStrategy implements TaskFilterStrategy {
    private final LocalDate startDate;
    private final LocalDate endDate;

    public WeeklyFilterStrategy(LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null.");
        }
        this.startDate = startDate;
        this.endDate = startDate.plusDays(7);
    }

    @Override
    public List<Task> filter(List<Task> tasks) {
        if (tasks == null) {
            return List.of();
        }
        return tasks.stream()
                .filter(task -> task != null && !task.isCompleted())
                .filter(task -> !task.getDueDate().isBefore(startDate) && !task.getDueDate().isAfter(endDate))
                .collect(Collectors.toList());
    }

    @Override
    public String getFilterName() {
        return "WEEKLY (" + startDate + " to " + endDate + ")";
    }
}
