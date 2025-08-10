import java.util.Scanner;
import java.util.Stack;

public class Exercise8 {
    public static void main(String[] args) {
        Stack<String> books = new Stack<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("--- Меню Купчина Книги ---");
            System.out.println("1. Добави книга");
            System.out.println("2. Виж най-горната книга");
            System.out.println("3. Премахни най-горната книга");
            System.out.println("4. Изход");
            System.out.print("Избери опция: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Въведи име на книгата: ");
                    String book = scanner.nextLine();
                    books.push(book);
                    System.out.println(book + " е добавена в купчината.");
                }
                case 2 -> {
                    if (books.isEmpty()) {
                        System.out.println("Купчината е празна.");
                    } else {
                        System.out.println("Най-горната книга е: " + books.peek());
                    }
                }
                case 3 -> {
                    if (books.isEmpty()) {
                        System.out.println("Купчината е празна.");
                    } else {
                        System.out.println(books.pop() + " е премахната от купчината.");
                    }
                }
                case 4 -> {
                    running = false;
                    System.out.println("Край на програмата.");
                }
                default -> System.out.println("Невалиден избор.");
            }
        }
        scanner.close();
    }
}
