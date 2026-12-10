import java.time.LocalDate;

public class RecurringTask extends Task {
    private final int recurrenceIntervalDays;

    public RecurringTask(String title, LocalDate dueDate, TaskMetadataFlyweight metadata, int recurrenceIntervalDays) {
        super(title, dueDate, metadata);
        if (recurrenceIntervalDays <= 0) {
            throw new IllegalArgumentException("Recurrence interval must be greater than 0 days.");
        }
        this.recurrenceIntervalDays = recurrenceIntervalDays;
    }

    @Override
    public void complete() {
        // Validate transition through current state first (e.g., rejects if already completed)
        super.complete();
        scheduleNextOccurrence();
    }

    public void scheduleNextOccurrence() {
        this.dueDate = this.dueDate.plusDays(recurrenceIntervalDays);
        this.wasOverdue = false;
        setState(new TodoState());
    }

    public int getRecurrenceIntervalDays() {
        return recurrenceIntervalDays;
    }

    @Override
    public String getDisplaySummary() {
        return super.getDisplaySummary() + " [Repeats every " + recurrenceIntervalDays + "d]";
    }
}
