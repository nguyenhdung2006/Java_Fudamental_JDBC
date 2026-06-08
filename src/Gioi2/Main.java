package Gioi2;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final OrderManager orderManager = new OrderManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== SHOP MANAGEMENT =====");
            System.out.println("1. Add product");
            System.out.println("2. Add customer");
            System.out.println("3. Update customer");
            System.out.println("4. Create order");
            System.out.println("5. List all orders");
            System.out.println("6. Get orders by customer");
            System.out.println("7. List products");
            System.out.println("8. List customers");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addProductMenu();
                        break;
                    case 2:
                        addCustomerMenu();
                        break;
                    case 3:
                        updateCustomerMenu();
                        break;
                    case 4:
                        createOrderMenu();
                        break;
                    case 5:
                        orderManager.listAllOrders();
                        break;
                    case 6:
                        getOrdersByCustomerMenu();
                        break;
                    case 7:
                        orderManager.listProducts();
                        break;
                    case 8:
                        orderManager.listCustomers();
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

    private static void addProductMenu() {
        try {
            String name = inputRequired("Enter product name: ");
            double price = inputDouble("Enter product price: ");

            orderManager.addProduct(new Product(0, name, price));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addCustomerMenu() {
        try {
            String name = inputRequired("Enter customer name: ");
            String email = inputEmail("Enter customer email: ");

            orderManager.addCustomer(new Customer(0, name, email));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCustomerMenu() {
        try {
            int id = inputInt("Enter customer ID: ");
            String name = inputRequired("Enter new customer name: ");
            String email = inputEmail("Enter new customer email: ");

            orderManager.updateCustomer(id, new Customer(id, name, email));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void createOrderMenu() {
        try {
            int customerId = inputInt("Enter customer ID: ");
            int productId = inputInt("Enter product ID: ");
            int quantity = inputInt("Enter quantity: ");

            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than 0.");
            }

            orderManager.createOrder(customerId, productId, quantity);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void getOrdersByCustomerMenu() {
        try {
            int customerId = inputInt("Enter customer ID: ");
            orderManager.getOrdersByCustomer(customerId);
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

            if (value <= 0) {
                throw new IllegalArgumentException("Price must be greater than 0.");
            }

            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Value must be a number.");
        }
    }

    private static String inputEmail(String message) {
        String email = inputRequired(message);

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email.");
        }

        return email;
    }
}