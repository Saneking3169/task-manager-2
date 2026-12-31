import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        TaskList list = new TaskList("jdbc:sqlite:tasks.db");
        UserInterface ui = new UserInterface(list, scanner);
        ui.start();
        list.close();
    }
}
