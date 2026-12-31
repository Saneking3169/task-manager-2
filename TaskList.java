import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// All work with the database. This class never reads input from the user.
public class TaskList {
    private Connection connection;

    public TaskList(String url) throws SQLException {
        this.connection = DriverManager.getConnection(url);
        this.connection.prepareStatement(
                "CREATE TABLE IF NOT EXISTS tasks ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "done INTEGER DEFAULT 0)").executeUpdate();
    }

    public void add(String title) throws SQLException {
        PreparedStatement ps = this.connection.prepareStatement("INSERT INTO tasks (title) VALUES (?)");
        ps.setString(1, title);
        ps.executeUpdate();
    }

    public ArrayList<Task> getAll() throws SQLException {
        ArrayList<Task> tasks = new ArrayList<>();
        ResultSet rs = this.connection.prepareStatement("SELECT id, title, done FROM tasks ORDER BY id").executeQuery();
        while (rs.next()) {
            tasks.add(new Task(rs.getInt("id"), rs.getString("title"), rs.getInt("done") == 1));
        }
        return tasks;
    }

    public void print() throws SQLException {
        ArrayList<Task> tasks = getAll();
        if (tasks.isEmpty()) {
            System.out.println("No tasks");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public boolean hasNumber(int number) throws SQLException {
        return number >= 1 && number <= getAll().size();
    }

    // The user types a number from the list (1, 2, 3...),
    // but rows in the table have their own ids, which can have gaps (1, 4, 7...).
    private int idOf(int number) throws SQLException {
        return getAll().get(number - 1).getId();
    }

    public void markDone(int number) throws SQLException {
        PreparedStatement ps = this.connection.prepareStatement("UPDATE tasks SET done = 1 WHERE id = ?");
        ps.setInt(1, idOf(number));
        ps.executeUpdate();
    }

    public void remove(int number) throws SQLException {
        PreparedStatement ps = this.connection.prepareStatement("DELETE FROM tasks WHERE id = ?");
        ps.setInt(1, idOf(number));
        ps.executeUpdate();
    }

    public void close() throws SQLException {
        this.connection.close();
    }
}
