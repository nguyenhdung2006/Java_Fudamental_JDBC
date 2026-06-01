package s15.lt2;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static SubjectManager<Subject> manager = new SubjectManager<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ MÔN HỌC =====");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học có credits > 3");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        manager.displaySubjects();
                        break;
                    case 2:
                        addSubject();
                        break;
                    case 3:
                        removeSubject();
                        break;
                    case 4:
                        searchSubject();
                        break;
                    case 5:
                        manager.filterByCredits();
                        break;
                    case 0:
                        System.out.println("Thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số cho menu!");
                choice = -1;
            }

        } while (choice != 0);
    }

    public static void addSubject() {
        System.out.print("Nhập code: ");
        String code = sc.nextLine();

        System.out.print("Nhập name: ");
        String name = sc.nextLine();

        int credits = inputCredits();

        System.out.print("Nhập startDate dd/MM/yyyy: ");
        String startDate = sc.nextLine();

        Subject subject = new Subject(code, name, credits, startDate);
        manager.addSubject(subject);

        System.out.println("Thêm môn học thành công!");
    }

    public static int inputCredits() {
        while (true) {
            try {
                System.out.print("Nhập credits: ");
                int credits = Integer.parseInt(sc.nextLine());

                if (credits < 0 || credits > 10) {
                    throw new Exception("Credits phải từ 0 đến 10!");
                }

                return credits;

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Credits phải là số nguyên!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    public static void removeSubject() {
        System.out.print("Nhập code môn học cần xóa: ");
        String code = sc.nextLine();

        manager.removeSubject(code);
    }

    public static void searchSubject() {
        System.out.print("Nhập tên môn học cần tìm: ");
        String name = sc.nextLine();

        manager.searchByName(name);
    }
}