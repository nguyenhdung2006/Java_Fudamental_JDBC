package lt1011;

import java.util.ArrayList;
import java.util.Scanner;

interface ICapability {
    void checkPerformance();
}

abstract class Staff {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff() {
    }

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public abstract double calculateTotalSalary();

    public void inputData(Scanner scanner) {
        System.out.print("Nhập ID: ");
        id = scanner.nextLine();

        System.out.print("Nhập tên: ");
        name = scanner.nextLine();

        while (true) {
            try {
                System.out.print("Nhập lương cơ bản: ");
                baseSalary = Double.parseDouble(scanner.nextLine());

                if (baseSalary < 0) {
                    System.out.println("Lương phải >= 0");
                    continue;
                }

                break;
            } catch (Exception e) {
                System.out.println("Vui lòng nhập đúng định dạng số!");
            }
        }
    }

    public void displayData() {
        System.out.printf("ID: %s | Name: %s | Base Salary: %.0f",
                id, name, baseSalary);
    }

    public String getId() {
        return id;
    }
}

class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public Lecturer() {
    }

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000);
    }

    @Override
    public void checkPerformance() {
        if (teachingHours >= 40) {
            System.out.println("Hiệu suất tốt");
        } else {
            System.out.println("Cần cải thiện");
        }
    }

    @Override
    public void inputData(Scanner scanner) {
        super.inputData(scanner);

        while (true) {
            try {
                System.out.print("Nhập số giờ dạy: ");
                teachingHours = Integer.parseInt(scanner.nextLine());

                if (teachingHours < 0) {
                    System.out.println("Giờ dạy phải >= 0");
                    continue;
                }

                break;
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    @Override
    public void displayData() {
        System.out.print("[LECTURER] ");
        super.displayData();
        System.out.printf(" | Teaching Hours: %d | Total Salary: %.0f\n",
                teachingHours, calculateTotalSalary());
    }
}

class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff() {
    }

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if (bonus >= 1000000) {
            System.out.println("Hiệu suất xuất sắc");
        } else {
            System.out.println("Hiệu suất bình thường");
        }
    }

    @Override
    public void inputData(Scanner scanner) {
        super.inputData(scanner);

        while (true) {
            try {
                System.out.print("Nhập bonus: ");
                bonus = Double.parseDouble(scanner.nextLine());

                if (bonus < 0) {
                    System.out.println("Bonus phải >= 0");
                    continue;
                }

                break;
            } catch (Exception e) {
                System.out.println("Vui lòng nhập đúng định dạng số!");
            }
        }
    }

    @Override
    public void displayData() {
        System.out.print("[ADMIN STAFF] ");
        super.displayData();
        System.out.printf(" | Bonus: %.0f | Total Salary: %.0f\n",
                bonus, calculateTotalSalary());
    }
}

public class Lt1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Staff> staffList = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("\n1. Thêm Giảng viên");
                    System.out.println("2. Thêm Nhân viên hành chính");
                    System.out.print("Chọn: ");

                    int type;

                    try {
                        type = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Nhập sai định dạng!");
                        break;
                    }

                    Staff newStaff = null;

                    switch (type) {
                        case 1:
                            newStaff = new Lecturer();
                            break;

                        case 2:
                            newStaff = new AdminStaff();
                            break;

                        default:
                            System.out.println("Lựa chọn không hợp lệ!");
                            break;
                    }

                    if (newStaff != null) {
                        newStaff.inputData(scanner);
                        staffList.add(newStaff);
                        System.out.println("Thêm thành công!");
                    }

                    break;

                case 2:
                    if (staffList.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("\n===== DANH SÁCH NHÂN VIÊN =====");

                        for (Staff staff : staffList) {
                            staff.displayData();

                            if (staff instanceof ICapability) {
                                ((ICapability) staff).checkPerformance();
                            }

                            System.out.println("-------------------------");
                        }
                    }

                    break;

                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String updateId = scanner.nextLine();

                    boolean foundUpdate = false;

                    for (Staff staff : staffList) {
                        if (staff.getId().equalsIgnoreCase(updateId)) {
                            System.out.println("Nhập thông tin mới:");

                            staff.inputData(scanner);

                            foundUpdate = true;
                            System.out.println("Cập nhật thành công!");
                            break;
                        }
                    }

                    if (!foundUpdate) {
                        System.out.println("Không tìm thấy nhân viên!");
                    }

                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String deleteId = scanner.nextLine();

                    boolean foundDelete = false;

                    for (int i = 0; i < staffList.size(); i++) {
                        if (staffList.get(i).getId().equalsIgnoreCase(deleteId)) {
                            staffList.remove(i);

                            foundDelete = true;
                            System.out.println("Xóa thành công!");
                            break;
                        }
                    }

                    if (!foundDelete) {
                        System.out.println("Không tìm thấy nhân viên!");
                    }

                    break;

                case 5:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}