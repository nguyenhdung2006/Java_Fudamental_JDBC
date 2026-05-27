package ss13;

import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface Manage<T> {

    void add(T item);

    void update(int index, T item);

    void delete(int index);

    void display();
}

// Lớp Student
class Student {

    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

// Lớp AttendanceManager
class AttendanceManager implements Manage<Student> {

    ArrayList<Student> list = new ArrayList<>();

    // Thêm sinh viên
    @Override
    public void add(Student item) {

        list.add(item);

        System.out.println("Sinh viên đã được thêm thành công.");
    }

    // Sửa sinh viên
    @Override
    public void update(int index, Student item) {

        if (index >= 0 && index < list.size()) {

            list.set(index, item);

            System.out.println("Sinh viên đã được sửa thành công.");
        } else {

            System.out.println("Vị trí không hợp lệ!");
        }
    }

    // Xóa sinh viên
    @Override
    public void delete(int index) {

        if (index >= 0 && index < list.size()) {

            list.remove(index);

            System.out.println("Đã xóa thành công sinh viên!");
        } else {

            System.out.println("Vị trí không hợp lệ!");
        }
    }

    // Hiển thị danh sách
    @Override
    public void display() {

        if (list.isEmpty()) {

            System.out.println("Danh sách rỗng.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {

            Student s = list.get(i);

            System.out.println(
                    (i + 1) + ". ID : " + s.id +
                            ", Tên sinh viên: " + s.name
            );
        }
    }
}

// Main
public class Kha2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AttendanceManager manager = new AttendanceManager();

        while (true) {

            System.out.println("\n*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập ID sinh viên: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên sinh viên: ");
                    String name = sc.nextLine();

                    Student s = new Student(id, name);

                    manager.add(s);

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhập vị trí sinh viên cần sửa: ");
                    int updateIndex =
                            Integer.parseInt(sc.nextLine()) - 1;

                    System.out.print("Nhập ID mới: ");
                    int newId =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên mới sinh viên: ");
                    String newName = sc.nextLine();

                    Student newStudent =
                            new Student(newId, newName);

                    manager.update(updateIndex, newStudent);

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhập vị trí sinh viên cần xóa: ");
                    int deleteIndex =
                            Integer.parseInt(sc.nextLine()) - 1;

                    manager.delete(deleteIndex);

                    break;

                case 4:

                    manager.display();

                    break;

                case 5:

                    System.out.println("Thoát chương trình.");
                    return;

                default:

                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}