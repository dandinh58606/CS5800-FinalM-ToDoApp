import java.util.List;
import java.util.NoSuchElementException;

public class ActiveTaskIterator implements TaskIterator {
    private final List<Task> tasks;
    private int currentIndex = 0;

    public ActiveTaskIterator(List<Task> tasks) {
        this.tasks = tasks;
        advanceToNextActive();
    }

    private void advanceToNextActive() {
        while (currentIndex < tasks.size() && tasks.get(currentIndex).isCompleted()) {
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
            throw new NoSuchElementException("No more active tasks available.");
        }
        Task current = tasks.get(currentIndex);
        currentIndex++;
        advanceToNextActive();
        return current;
    }
}
