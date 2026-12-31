// One task, read from the database.
// It is a snapshot of one table row: changes are made with SQL in TaskList, not here.
public class Task {
    private int id;
    private String title;
    private boolean done;

    public Task(int id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public int getId() {
        return this.id;
    }

    public String toString() {
        if (this.done) {
            return "[x] " + this.title;
        }
        return "[ ] " + this.title;
    }
}
