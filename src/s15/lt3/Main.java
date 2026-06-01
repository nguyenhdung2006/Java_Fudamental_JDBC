package s15.lt3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Product> productList = new ArrayList<>();

    static Map<String, Order> orderMap = new HashMap<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addProduct();
                        break;

                    case 2:
                        removeProduct();
                        break;

                    case 3:
                        displayProducts();
                        break;

                    case 4:
                        createOrder();
                        break;

                    case 5:
                        addProductToOrder();
                        break;

                    case 6:
                        displayOrders();
                        break;

                    case 0:
                        System.out.println("Thoát chương trình.");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Lỗi: Vui lòng nhập số!");

                choice = -1;
            }

        } while (choice != 0);
    }

    public static void addProduct() {

        try {

            System.out.print("Nhập id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập tên sản phẩm: ");
            String name = sc.nextLine();

            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine());

            Product product = new Product(id, name, price);

            productList.add(product);

            System.out.println("Thêm sản phẩm thành công!");

        } catch (NumberFormatException e) {

            System.out.println("Lỗi: Giá hoặc id không hợp lệ!");

        } catch (IllegalArgumentException e) {

            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public static void removeProduct() {

        try {

            System.out.print("Nhập id sản phẩm cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean found = false;

            for (Product p : productList) {

                if (p.getId() == id) {

                    productList.remove(p);

                    found = true;

                    System.out.println("Xóa sản phẩm thành công!");

                    break;
                }
            }

            if (!found) {
                throw new ProductNotFoundException(
                        "Không tìm thấy sản phẩm!");
            }

        } catch (NumberFormatException e) {

            System.out.println("Lỗi: Id không hợp lệ!");

        } catch (ProductNotFoundException e) {

            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public static void displayProducts() {

        if (productList.isEmpty()) {

            System.out.println("Danh sách sản phẩm trống.");

            return;
        }

        for (Product p : productList) {
            System.out.println(p);
        }
    }

    public static void createOrder() {

        try {

            System.out.print("Nhập mã đơn hàng: ");
            int orderId = Integer.parseInt(sc.nextLine());

            Order order = new Order(orderId);

            orderMap.put(String.valueOf(orderId), order);

            System.out.println("Tạo đơn hàng thành công!");

        } catch (NumberFormatException e) {

            System.out.println("Lỗi: Mã đơn hàng không hợp lệ!");
        }
    }

    public static void addProductToOrder() {

        try {

            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine();

            Order order = orderMap.get(orderId);

            if (order == null) {
                throw new OrderNotFoundException(
                        "Đơn hàng không tồn tại!");
            }

            System.out.print("Nhập id sản phẩm: ");
            int productId = Integer.parseInt(sc.nextLine());

            Product foundProduct = null;

            for (Product p : productList) {

                if (p.getId() == productId) {

                    foundProduct = p;

                    break;
                }
            }

            if (foundProduct == null) {
                throw new ProductNotFoundException(
                        "Sản phẩm không tồn tại!");
            }

            order.addProduct(foundProduct);

            System.out.println("Thêm sản phẩm vào đơn thành công!");

        } catch (NumberFormatException e) {

            System.out.println("Lỗi: Id không hợp lệ!");

        } catch (OrderNotFoundException |
                 ProductNotFoundException e) {

            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public static void displayOrders() {

        if (orderMap.isEmpty()) {

            System.out.println("Danh sách đơn hàng trống.");

            return;
        }

        for (Map.Entry<String, Order> entry
                : orderMap.entrySet()) {

            System.out.println(entry.getValue());
        }
    }
}