package Gioi1;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookManager bookManager = new BookManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add book");
            System.out.println("2. Update book");
            System.out.println("3. Delete book");
            System.out.println("4. Find books by author");
            System.out.println("5. List all books");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addBookMenu();
                        break;
                    case 2:
                        updateBookMenu();
                        break;
                    case 3:
                        deleteBookMenu();
                        break;
                    case 4:
                        findBooksByAuthorMenu();
                        break;
                    case 5:
                        bookManager.listAllBooks();
                        break;
                    case 0:
                        System.out.println("Exit program.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private static void addBookMenu() {
        try {
            String title = inputRequired("Enter title: ");
            String author = inputRequired("Enter author: ");
            int year = inputInt("Enter published year: ");
            double price = inputDouble("Enter price: ");

            bookManager.addBook(new Book(0, title, author, year, price));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateBookMenu() {
        try {
            int id = inputInt("Enter book ID: ");
            String title = inputRequired("Enter new title: ");
            String author = inputRequired("Enter new author: ");
            int year = inputInt("Enter new published year: ");
            double price = inputDouble("Enter new price: ");

            bookManager.updateBook(id, new Book(id, title, author, year, price));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteBookMenu() {
        try {
            int id = inputInt("Enter book ID: ");
            bookManager.deleteBook(id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void findBooksByAuthorMenu() {
        try {
            String author = inputRequired("Enter author: ");
            bookManager.findBooksByAuthor(author);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String inputRequired(String message) {
        System.out.print(message);
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be empty.");
        }

        return value;
    }

    private static int inputInt(String message) {
        System.out.print(message);

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Value must be an integer.");
        }
    }

    private static double inputDouble(String message) {
        System.out.print(message);

        try {
            double value = Double.parseDouble(scanner.nextLine());

            if (value < 0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }

            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Value must be a number.");
        }
    }
}