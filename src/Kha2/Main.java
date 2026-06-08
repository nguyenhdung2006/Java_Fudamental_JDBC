package Kha2;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManagement taskManagement = new TaskManagement();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== TODO LIST MANAGEMENT =====");
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Update task status");
            System.out.println("4. Delete task");
            System.out.println("5. Search task by name");
            System.out.println("6. Task statistics");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addTaskMenu();
                        break;
                    case 2:
                        taskManagement.listTasks();
                        break;
                    case 3:
                        updateTaskStatusMenu();
                        break;
                    case 4:
                        deleteTaskMenu();
                        break;
                    case 5:
                        searchTaskByNameMenu();
                        break;
                    case 6:
                        taskManagement.taskStatistics();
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

    private static void addTaskMenu() {
        try {
            String taskName = inputRequired("Enter task name: ");
            String status = inputStatus();

            taskManagement.addTask(taskName, status);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateTaskStatusMenu() {
        try {
            int taskId = inputInt("Enter task ID: ");
            String status = inputStatus();

            taskManagement.updateTaskStatus(taskId, status);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteTaskMenu() {
        try {
            int taskId = inputInt("Enter task ID: ");
            taskManagement.deleteTask(taskId);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchTaskByNameMenu() {
        try {
            String taskName = inputRequired("Enter task name to search: ");
            taskManagement.searchTaskByName(taskName);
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

    private static String inputStatus() {
        System.out.println("Choose status:");
        System.out.println("1. chưa hoàn thành");
        System.out.println("2. đã hoàn thành");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
            return "chưa hoàn thành";
        } else if (choice.equals("2")) {
            return "đã hoàn thành";
        }

        throw new IllegalArgumentException("Invalid status.");
    }
}