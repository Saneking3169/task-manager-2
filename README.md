# Task Manager 2

A console to-do list written in Java. Tasks are stored in an SQLite database through JDBC, so they are still there after you close the program.

This is the second version of my task manager. The first version kept tasks only in memory, then in a text file. In this version storage moved to a real database.

Previous version (one file, text file storage): [task-manager-java](https://github.com/Saneking3169/task-manager-java)

## Features

- `add` – add a task
- `list` – show all tasks
- `done` – mark a task as done
- `remove` – delete a task
- `quit` – exit

The program does not crash on bad input: an empty title, a number that is not in the list, or letters instead of a number all print a message.

## How it works

| Class           | Responsibility                                              |
|-----------------|-------------------------------------------------------------|
| `Main`          | Creates the objects and starts the program                  |
| `UserInterface` | Reads commands from the user and prints results             |
| `TaskList`      | All database work: `CREATE`, `INSERT`, `SELECT`, `UPDATE`, `DELETE` |
| `Task`          | One task read from the database: `id`, `title`, `done`      |

The user interface and the program logic are separated: `TaskList` never reads input, and `UserInterface` never writes SQL.

The table is created automatically on the first run:

```sql
CREATE TABLE IF NOT EXISTS tasks (
    id    INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT    NOT NULL,
    done  INTEGER DEFAULT 0
);
```

All queries with user input use `PreparedStatement` with `?` parameters, which protects the program from SQL injection.

## Requirements

- Java 11 or newer
- SQLite JDBC driver: download `sqlite-jdbc-<version>.jar` from the [releases page](https://github.com/xerial/sqlite-jdbc/releases)

## How to run

1. Put the driver `.jar` file in a folder called `lib` next to the `.java` files.
2. Compile and run.

Windows:

```
javac *.java
java -cp ".;lib/*" Main
```

Linux / macOS:

```
javac *.java
java -cp ".:lib/*" Main
```

The program creates a `tasks.db` file in the current folder.

## Example

```
Command (add, list, done, remove, quit): add
Title: Buy bread
Command (add, list, done, remove, quit): add
Title: Finish the lab
Command (add, list, done, remove, quit): done
Number: 1
Command (add, list, done, remove, quit): list
1. [x] Buy bread
2. [ ] Finish the lab
```

## What I learned

- Splitting a program into classes and separating the user interface from the logic
- Connecting to a database with JDBC
- Running queries with `PreparedStatement` and reading results with `ResultSet`
- Why the number a user sees in a list is not the same as the `id` in the database
