package ss13;

import java.util.ArrayList;
import java.util.Scanner;

class Person {
    String name;
    String email;
    String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}

public class Kha1 {

    static ArrayList<Person> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Hàm thêm người dùng
    public static void addUser() {

        String name;
        String email;
        String phone;

        do {
            System.out.print("Nhập tên người dùng: ");
            name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (name.trim().isEmpty());

        do {
            System.out.print("Nhập email người dùng: ");
            email = sc.nextLine();

            if (email.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (email.trim().isEmpty());

        do {
            System.out.print("Nhập số điện thoại người dùng: ");
            phone = sc.nextLine();

            if (phone.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (phone.trim().isEmpty());

        Person p = new Person(name, email, phone);
        list.add(p);

        System.out.println("Người dùng đã được thêm thành công.");
    }

    // Hàm xóa người dùng theo email
    public static void deleteUser() {

        System.out.print("Nhập email người dùng cần xóa: ");
        String email = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).email.equalsIgnoreCase(email)) {

                list.remove(i);
                found = true;

                System.out.println("Người dùng đã được xóa thành công.");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy người dùng.");
        }
    }

    // Hàm hiển thị danh sách người dùng
    public static void showUsers() {

        if (list.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        System.out.println("Danh sách người dùng:");

        for (Person p : list) {

            System.out.println(
                    "Tên: " + p.name
                            + ", Email: " + p.email
                            + ", Số điện thoại: " + p.phone
            );
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n*************** MENU QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");

            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addUser();
                    break;

                case 2:
                    deleteUser();
                    break;

                case 3:
                    showUsers();
                    break;

                case 4:
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}