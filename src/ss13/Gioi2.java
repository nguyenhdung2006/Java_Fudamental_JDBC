package ss13;

import java.util.ArrayList;
import java.util.Scanner;

class Order {

    private String orderId;
    private String customerName;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Mã đơn hàng: " + orderId +
                ", Tên khách hàng: " + customerName;
    }
}

interface Manage<T> {

    void add(T item);

    void update(int index, T item);

    void delete(int index);

    void display();
}

public class Gioi2 implements Manage<Order> {

    private ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {

        orders.add(item);

        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(int index, Order item) {

        if (index >= 0 && index < orders.size()) {

            orders.set(index, item);

            System.out.println("Đơn hàng đã được sửa thành công.");

        } else {

            System.out.println("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void delete(int index) {

        if (index >= 0 && index < orders.size()) {

            orders.remove(index);

            System.out.println("Đơn hàng đã được xóa thành công.");

        } else {

            System.out.println("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void display() {

        if (orders.isEmpty()) {

            System.out.println("Danh sách đơn hàng trống.");

        } else {

            for (int i = 0; i < orders.size(); i++) {

                System.out.println((i + 1) + ". " + orders.get(i));
            }
        }
    }

    public int findOrderById(String id) {

        for (int i = 0; i < orders.size(); i++) {

            if (orders.get(i).getOrderId().equals(id)) {

                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Gioi2 manager = new Gioi2();

        while (true) {

            System.out.println("\n*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập mã đơn hàng: ");
                    String addId = sc.nextLine();

                    while (addId.trim().isEmpty()) {

                        System.out.println("Vui lòng không để trống!");

                        System.out.print("Nhập mã đơn hàng: ");

                        addId = sc.nextLine();
                    }

                    System.out.print("Nhập tên khách hàng: ");
                    String addName = sc.nextLine();

                    Order newOrder = new Order(addId, addName);

                    manager.add(newOrder);

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhập mã đơn hàng cần sửa: ");
                    String updateId = sc.nextLine();

                    int updateIndex = manager.findOrderById(updateId);

                    if (updateIndex != -1) {

                        System.out.print("Nhập tên khách hàng mới: ");
                        String newName = sc.nextLine();

                        Order updatedOrder =
                                new Order(updateId, newName);

                        manager.update(updateIndex, updatedOrder);

                    } else {

                        System.out.println("Không tìm thấy đơn hàng.");
                    }

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhập mã đơn hàng cần xóa: ");
                    String deleteId = sc.nextLine();

                    int deleteIndex = manager.findOrderById(deleteId);

                    if (deleteIndex != -1) {

                        manager.delete(deleteIndex);

                    } else {

                        System.out.println("Không tìm thấy đơn hàng.");
                    }

                    break;

                case 4:

                    manager.display();

                    break;

                case 5:

                    System.out.println("Thoát chương trình.");

                    return;

                default:

                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}