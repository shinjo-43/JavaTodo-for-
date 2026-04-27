import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TodoList list = new TodoList();

        list.addItem("Java勉強", LocalDate.of(2026, 4, 27));
        list.addItem("買い物", LocalDate.of(2026, 5, 1));

        list.showItems();

        list.removeItem("Java勉強");

        System.out.println("\n削除後の確認:");
        list.showItems();
    }
}