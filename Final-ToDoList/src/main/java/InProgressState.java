public class InProgressState implements TaskState {
    @Override
    public void start(Task task) {
        throw new IllegalStateException("Task is already in progress.");
    }

    @Override
    public void complete(Task task) {
        task.setState(new CompletedState());
    }

    @Override
    public void markOverdue(Task task) {
        task.flagWasOverdue();
        task.setState(new OverdueState());
    }

    @Override
    public String getStateName() {
        return "IN_PROGRESS";
    }
}