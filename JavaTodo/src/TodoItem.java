import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TodoItem {
    private String title;
    private LocalDate dueDate;
    private boolean isDone;

    public TodoItem(String title, LocalDate dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.isDone = false;
    }

    public String getTitle() { return title; }

    public String displayInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String status = isDone ? "[完了]" : "[未完了]";
        return title + " (期限: " + dueDate.format(formatter) + ") " + status;
    }
}