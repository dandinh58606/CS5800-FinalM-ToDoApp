public interface TaskState {
    void start(Task task);
    void complete(Task task);
    void markOverdue(Task task);
    String getStateName();
}
