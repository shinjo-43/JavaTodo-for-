import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TodoList {
    private List<TodoItem> items = new ArrayList<>();

    // 追加
    public void addItem(String title, LocalDate dueDate) {
        items.add(new TodoItem(title, dueDate));
        System.out.println("追加: " + title);
    }

    // 削除 (名前で探して消す：for文)
    public void removeItem(String title) {
        TodoItem target = null;
        for (TodoItem item : items) {
            if (item.getTitle().equals(title)) {
                target = item;
                break;
            }
        }
        if (target != null) {
            items.remove(target);
            System.out.println("削除成功: " + title);
        } else {
            System.out.println("見つかりませんでした: " + title);
        }
    }

    // 表示 (for文)
    public void showItems() {
        System.out.println("--- 現在のリスト ---");
        for (TodoItem item : items) {
            System.out.println(item.displayInfo());
        }
    }
}