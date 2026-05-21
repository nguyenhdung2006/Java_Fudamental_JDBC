package ss11;

abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();

    public void showInfo() {
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
    }
}

interface BonusEligible {
    double calculateBonus();
}

class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.10;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Lương cơ bản: " + baseSalary);
    }
}

class PartTimeEmployee extends Employee {
    private int workingHours;
    private double hourlyRate;

    public PartTimeEmployee(int id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Số giờ làm: " + workingHours);
        System.out.println("Lương theo giờ: " + hourlyRate);
    }
}

public class Gioi1 {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];

        employees[0] = new FullTimeEmployee(1, "An", 15000000);
        employees[1] = new PartTimeEmployee(2, "Bình", 80, 50000);
        employees[2] = new FullTimeEmployee(3, "Cường", 20000000);

        for (Employee employee : employees) {

            employee.showInfo();

            System.out.println("Lương: " + employee.calculateSalary());

            if (employee instanceof BonusEligible) {

                BonusEligible bonus = (BonusEligible) employee;

                System.out.println("Thưởng: " + bonus.calculateBonus());

            } else {
                System.out.println("Không có thưởng");
            }

            System.out.println("-------------------");
        }
    }
}