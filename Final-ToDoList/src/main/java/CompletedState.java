public class CompletedState implements TaskState {
    @Override
    public void start(Task task) {
        throw new IllegalStateException("Cannot start a task that is already completed.");
    }

    @Override
    public void complete(Task task) {
        throw new IllegalStateException("Task is already completed.");
    }

    @Override
    public void markOverdue(Task task) {
        throw new IllegalStateException("Cannot mark a completed task as overdue.");
    }

    @Override
    public String getStateName() {
        return "COMPLETED";
    }
}
