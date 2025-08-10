import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercise7 {
    public static void main(String[] args) {
        Queue<String> customers = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("--- Меню Кафене ---");
            System.out.println("1. Добави клиент в опашката");
            System.out.println("2. Обслужи клиент");
            System.out.println("3. Покажи текущата опашка");
            System.out.println("4. Изход");
            System.out.print("Избери опция: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Въведи име на клиента: ");
                    String name = scanner.nextLine();
                    customers.add(name);
                    System.out.println(name + " е добавен в опашката.");
                }
                case 2 -> {
                    if (customers.isEmpty()) {
                        System.out.println("Няма клиенти в опашката.");
                    } else {
                        String served = customers.poll();
                        System.out.println(served + " е обслужен.");
                    }
                }
                case 3 -> {
                    if (customers.isEmpty()) {
                        System.out.println("Опашката е празна.");
                    } else {
                        System.out.println("Текуща опашка: " + customers);
                    }
                }
                case 4 -> {
                    running = false;
                    System.out.println("Кафенето затваря. Довиждане!");
                }
                default -> System.out.println("Невалиден избор.");
            }
        }
        scanner.close();
    }
}
