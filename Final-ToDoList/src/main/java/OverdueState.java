public class OverdueState implements TaskState {
    @Override
    public void start(Task task) {
        // Overdue tasks can still be worked on while preserving the wasOverdue flag
        task.setState(new InProgressState());
    }

    @Override
    public void complete(Task task) {
        task.setState(new CompletedState());
    }

    @Override
    public void markOverdue(Task task) {
        throw new IllegalStateException("Task is already marked as overdue.");
    }

    @Override
    public String getStateName() {
        return "OVERDUE";
    }
}
