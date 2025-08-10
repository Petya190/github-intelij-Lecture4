import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String description;
    boolean completed;

    Task(String description) {
        this.description = description;
        this.completed = false;
    }
}

public class Exercise5 {
    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("--- To-Do List Menu ---");
            System.out.println("1. Добави задача");
            System.out.println("2. Маркирай задача като завършена");
            System.out.println("3. Премахни завършени задачи");
            System.out.println("4. Покажи списъка");
            System.out.println("5. Изход");
            System.out.print("Избери опция: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> markTaskCompleted();
                case 3 -> removeCompletedTasks();
                case 4 -> displayTasks();
                case 5 -> {
                    running = false;
                    System.out.println("Край на програмата.");
                }
                default -> System.out.println("Невалиден избор.");
            }
        }

        scanner.close();
    }

    static void addTask() {
        System.out.print("Въведи описание на задачата: ");
        String desc = scanner.nextLine();
        tasks.add(new Task(desc));
        System.out.println("Задачата е добавена.");
    }

    static void markTaskCompleted() {
        if (tasks.isEmpty()) {
            System.out.println("Няма задачи в списъка.");
            return;
        }
        displayTasks();
        System.out.print("Въведи номер на задача за маркиране като завършена: ");
        int num = scanner.nextInt();
        scanner.nextLine();

        if (num >= 1 && num <= tasks.size()) {
            tasks.get(num - 1).completed = true;
            System.out.println("Задачата е маркирана като завършена.");
        } else {
            System.out.println("Невалиден номер на задача.");
        }
    }

    static void removeCompletedTasks() {
        tasks.removeIf(task -> task.completed);
        System.out.println("Завършените задачи са премахнати.");
    }

    static void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Списъкът е празен.");
            return;
        }
        System.out.println("Текущ списък със задачи:");
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            String status = t.completed ? "[Завършена]" : "[Активна]";
            System.out.printf("%d. %s %s\n", i + 1, status, t.description);
        }
    }
}
