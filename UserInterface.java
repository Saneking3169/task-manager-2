import java.sql.SQLException;
import java.util.Scanner;

// Text user interface: reads commands and prints results.
public class UserInterface {
    private TaskList list;
    private Scanner scanner;

    public UserInterface(TaskList list, Scanner scanner) {
        this.list = list;
        this.scanner = scanner;
    }

    public void start() throws SQLException {
        while (true) {
            System.out.print("Command (add, list, done, remove, quit): ");
            String command = scanner.nextLine();

            if (command.equals("quit")) {
                break;
            }

            if (command.equals("add")) {
                System.out.print("Title: ");
                String title = scanner.nextLine().trim();
                if (title.isEmpty()) {
                    System.out.println("Title cannot be empty");
                    continue;
                }
                list.add(title);
            } else if (command.equals("list")) {
                list.print();
            } else if (command.equals("done")) {
                int number = readNumber();
                if (!list.hasNumber(number)) {
                    System.out.println("No such task");
                    continue;
                }
                list.markDone(number);
            } else if (command.equals("remove")) {
                int number = readNumber();
                if (!list.hasNumber(number)) {
                    System.out.println("No such task");
                    continue;
                }
                list.remove(number);
            } else {
                System.out.println("Unknown command");
            }
        }
    }

    // Returns -1 if the user typed something that is not a number.
    private int readNumber() {
        System.out.print("Number: ");
        try {
            return Integer.valueOf(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
