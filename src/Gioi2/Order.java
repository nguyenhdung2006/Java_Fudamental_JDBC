package Gioi2;

import java.time.LocalDate;

public class Order {
    private int id;
    private int customerId;
    private LocalDate orderDate;
    private double totalAmount;

    public Order(int id, int customerId, LocalDate orderDate, double totalAmount) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public int getId() { return id; }

    public int getCustomerId() { return customerId; }

    public LocalDate getOrderDate() { return orderDate; }

    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return "Order ID: " + id
                + " | Customer ID: " + customerId
                + " | Date: " + orderDate
                + " | Total: " + totalAmount;
    }
}