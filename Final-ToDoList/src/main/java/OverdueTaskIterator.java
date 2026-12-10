import java.util.List;
import java.util.NoSuchElementException;

public class OverdueTaskIterator implements TaskIterator {
    private final List<Task> tasks;
    private int currentIndex = 0;

    public OverdueTaskIterator(List<Task> tasks) {
        this.tasks = tasks;
        advanceToNextOverdue();
    }

    private void advanceToNextOverdue() {
        while (currentIndex < tasks.size() && !tasks.get(currentIndex).isOverdue()) {
            currentIndex++;
        }
    }

    @Override
    public boolean hasNext() {
        return currentIndex < tasks.size();
    }

    @Override
    public Task next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more overdue tasks available.");
        }
        Task current = tasks.get(currentIndex);
        currentIndex++;
        advanceToNextOverdue();
        return current;
    }
}