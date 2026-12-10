public class TodoState implements TaskState {
    @Override
    public void start(Task task) {
        task.setState(new InProgressState());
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
        return "TODO";
    }
}
