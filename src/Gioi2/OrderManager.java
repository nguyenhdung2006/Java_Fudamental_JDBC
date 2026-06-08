package Gioi2;

import java.time.LocalDate;
import java.util.ArrayList;

public class OrderManager {
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();

    private int productAutoId = 1;
    private int customerAutoId = 1;
    private int orderAutoId = 1;

    public void addProduct(Product product) {
        if (isProductNameExists(product.getName())) {
            System.out.println("Product name already exists.");
            return;
        }

        Product newProduct = new Product(productAutoId++, product.getName(), product.getPrice());
        products.add(newProduct);
        System.out.println("Product added successfully.");
    }

    public void addCustomer(Customer customer) {
        if (isEmailExists(customer.getEmail())) {
            System.out.println("Email already exists.");
            return;
        }

        Customer newCustomer = new Customer(customerAutoId++, customer.getName(), customer.getEmail());
        customers.add(newCustomer);
        System.out.println("Customer added successfully.");
    }

    public void updateCustomer(int customerId, Customer customer) {
        Customer existingCustomer = findCustomerById(customerId);

        if (existingCustomer == null) {
            System.out.println("Customer not found.");
            return;
        }

        if (isEmailExistsForOtherCustomer(customer.getEmail(), customerId)) {
            System.out.println("Email already exists.");
            return;
        }

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());

        System.out.println("Customer updated successfully.");
    }

    public void createOrder(int customerId, int productId, int quantity) {
        Customer customer = findCustomerById(customerId);
        Product product = findProductById(productId);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        double totalAmount = product.getPrice() * quantity;

        Order order = new Order(orderAutoId++, customerId, LocalDate.now(), totalAmount);
        orders.add(order);

        System.out.println("Order created successfully.");
        System.out.println("Total amount: " + totalAmount);
    }

    public void listAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("===== ORDER LIST =====");
        for (Order order : orders) {
            Customer customer = findCustomerById(order.getCustomerId());

            String customerName = customer == null ? "Unknown" : customer.getName();

            System.out.println(
                    "Order ID: " + order.getId()
                            + " | Customer: " + customerName
                            + " | Date: " + order.getOrderDate()
                            + " | Total: " + order.getTotalAmount()
            );
        }
    }

    public void getOrdersByCustomer(int customerId) {
        Customer customer = findCustomerById(customerId);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        boolean found = false;

        System.out.println("Orders of customer: " + customer.getName());

        for (Order order : orders) {
            if (order.getCustomerId() == customerId) {
                System.out.println(order);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No orders found for this customer.");
        }
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        System.out.println("===== PRODUCT LIST =====");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void listCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        System.out.println("===== CUSTOMER LIST =====");
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    private boolean isProductNameExists(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    private boolean isEmailExists(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    private boolean isEmailExistsForOtherCustomer(String email, int customerId) {
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)
                    && customer.getId() != customerId) {
                return true;
            }
        }
        return false;
    }

    private Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private Customer findCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }
}