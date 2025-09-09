import java.util.*;

class Task {
    private String description;
    private boolean completed;

    public Task(String description) {
        this.description = description;
        this.completed = false;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return description + (completed ? " Yes" : " No");
    }
}

class TodoList {
    public void markAllTasksCompleted() {
        for (Task t : tasks) {
            t.markCompleted();
        }
    }
    private String name;
    private List<Task> tasks;

    public TodoList(String name) {
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addTask(String description) {
        tasks.add(new Task(description));
    }

    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void markTaskCompleted(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markCompleted();
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }
}

public class TodoApp {
    private Map<String, TodoList> todoLists;
    private Scanner sc;

    public TodoApp() {
        todoLists = new HashMap<>();
        sc = new Scanner(System.in);
    }

    public void createTodoList() {
        System.out.print("Enter name for new todo list: ");
        String name = sc.nextLine();
        if (todoLists.containsKey(name)) {
            System.out.println("List already exists.");
        } else {
            todoLists.put(name, new TodoList(name));
            System.out.println("Todo list created.");
        }
    }

    public void deleteTodoList() {
        System.out.print("Enter name of todo list to delete: ");
        String name = sc.nextLine();
        if (todoLists.containsKey(name)) {
            todoLists.remove(name);
            System.out.println("Todo list deleted.");
        } else {
            System.out.println("List not found.");
        }
    }

    public void addTaskToList() {
        System.out.print("Enter name of todo list: ");
        String name = sc.nextLine();
        TodoList list = todoLists.get(name);
        if (list == null) {
            System.out.println("List not found.");
            return;
        }
        System.out.print("Enter task description: ");
        String desc = sc.nextLine();
        list.addTask(desc);
        System.out.println("Task added.");
    }

    public void endAllTasksInList() {
        System.out.print("Enter name of todo list: ");
        String name = sc.nextLine();
        TodoList list = todoLists.get(name);
        if (list == null) {
            System.out.println("List not found.");
            return;
        }
        list.markAllTasksCompleted();
        System.out.println("All tasks marked as completed.");
    }

    public static void main(String[] args) {
        TodoApp app = new TodoApp();
        while (true) {
            System.out.println("\n--- Todo App Menu ---");
            System.out.println("1. Create todo list");
            System.out.println("2. Delete todo list");
            System.out.println("3. Add task to list");
            System.out.println("4. End all tasks in a list");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = app.sc.nextLine();
            switch (choice) {
                case "1":
                    app.createTodoList();
                    break;
                case "2":
                    app.deleteTodoList();
                    break;
                case "3":
                    app.addTaskToList();
                    break;
                case "4":
                    app.endAllTasksInList();
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
