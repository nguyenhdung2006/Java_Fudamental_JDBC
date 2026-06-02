package ss16;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class kha1 {

    // Product class
    static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        @Override
        public String toString() {
            return "ID: " + id +
                    ", Name: " + name +
                    ", Price: " + price;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Product> products = new HashMap<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== PRODUCT MANAGEMENT =====");
            System.out.println("1. Them san pham");
            System.out.println("2. Sua san pham");
            System.out.println("3. Xoa san pham");
            System.out.println("4. Hien thi san pham");
            System.out.println("5. Loc san pham price > 100");
            System.out.println("6. Tinh tong gia tri san pham");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    updateProduct();
                    break;

                case 3:
                    deleteProduct();
                    break;

                case 4:
                    showProducts();
                    break;

                case 5:
                    filterProducts();
                    break;

                case 6:
                    totalPrice();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }

    // Them san pham
    static void addProduct() {

        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (products.containsKey(id)) {
            System.out.println("ID da ton tai!");
            return;
        }

        System.out.print("Nhap ten san pham: ");
        String name = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        double price = Double.parseDouble(sc.nextLine());

        Product product = new Product(id, name, price);

        products.put(id, product);

        System.out.println("Them thanh cong!");
    }

    // Sua san pham
    static void updateProduct() {

        System.out.print("Nhap ID can sua: ");
        int id = Integer.parseInt(sc.nextLine());

        Product product = products.get(id);

        if (product == null) {
            System.out.println("Khong tim thay san pham!");
            return;
        }

        System.out.print("Nhap ten moi: ");
        String newName = sc.nextLine();

        System.out.print("Nhap gia moi: ");
        double newPrice = Double.parseDouble(sc.nextLine());

        product.setName(newName);
        product.setPrice(newPrice);

        System.out.println("Cap nhat thanh cong!");
    }

    // Xoa san pham
    static void deleteProduct() {

        System.out.print("Nhap ID can xoa: ");
        int id = Integer.parseInt(sc.nextLine());

        if (products.remove(id) != null) {
            System.out.println("Xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay san pham!");
        }
    }

    // Hien thi danh sach
    static void showProducts() {

        if (products.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.println("\n===== DANH SACH SAN PHAM =====");

        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    // Loc san pham gia > 100
    static void filterProducts() {

        System.out.println("\n===== SAN PHAM PRICE > 100 =====");

        products.values()
                .stream()
                .filter(product -> product.getPrice() > 100)
                .forEach(System.out::println);
    }

    // Tinh tong gia tri san pham
    static void totalPrice() {

        double total = products.values()
                .stream()
                .mapToDouble(Product::getPrice)
                .sum();

        System.out.println("Tong gia tri san pham: " + total);
    }
}