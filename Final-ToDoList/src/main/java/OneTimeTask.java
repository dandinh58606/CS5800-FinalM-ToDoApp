import java.time.LocalDate;

public class OneTimeTask extends Task {

    public OneTimeTask(String title, LocalDate dueDate, TaskMetadataFlyweight metadata) {
        super(title, dueDate, metadata);
    }
}
