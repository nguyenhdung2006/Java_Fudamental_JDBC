package ss11;

import java.util.ArrayList;
import java.util.Scanner;

interface IPromotion {
    void applyDiscount(double percentage);
}

abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        price = price - (price * percentage / 100);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void showInfo() {
        System.out.println("Mã món: " + id);
        System.out.println("Tên món: " + name);
        System.out.println("Giá: " + price);
        System.out.print("Cách pha chế: ");
        prepare();
    }
}

class Coffee extends Drink {

    public Coffee(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }
}

class FruitTea extends Drink {

    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi");
    }
}

public class Lt3 {

    static ArrayList<Drink> menu = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addDrink() {

        System.out.println("1. Coffee");
        System.out.println("2. Fruit Tea");

        int choice = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã món: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên món: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá: ");
        double price = Double.parseDouble(sc.nextLine());

        if (choice == 1) {

            menu.add(new Coffee(id, name, price));

        } else if (choice == 2) {

            menu.add(new FruitTea(id, name, price));
        }
    }

    public static void showMenu() {

        if (menu.isEmpty()) {
            System.out.println("Menu trống");
            return;
        }

        for (Drink d : menu) {

            d.showInfo();

            System.out.println("-------------------");
        }
    }

    public static void applyPromotion() {

        System.out.print("Nhập % giảm giá: ");
        double percent = Double.parseDouble(sc.nextLine());

        for (Drink d : menu) {
            d.applyDiscount(percent);
        }

        System.out.println("Áp dụng giảm giá thành công");
    }

    public static void removeDrink() {

        System.out.print("Nhập mã món cần xóa: ");
        String id = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < menu.size(); i++) {

            if (menu.get(i).getId().equalsIgnoreCase(id)) {

                menu.remove(i);

                System.out.println("Xóa thành công");

                found = true;

                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy món");
        }
    }

    public static void statistics() {

        if (menu.isEmpty()) {
            System.out.println("Menu trống");
            return;
        }

        double sum = 0;

        for (Drink d : menu) {
            sum += d.getPrice();
        }

        double average = sum / menu.size();

        System.out.println("Tổng giá tiền: " + sum);
        System.out.println("Giá trung bình: " + average);
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("===== MENU =====");
            System.out.println("1. Thêm món");
            System.out.println("2. Hiển thị menu");
            System.out.println("3. Áp dụng giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addDrink();
                    break;

                case 2:
                    showMenu();
                    break;

                case 3:
                    applyPromotion();
                    break;

                case 4:
                    removeDrink();
                    break;

                case 5:
                    statistics();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}