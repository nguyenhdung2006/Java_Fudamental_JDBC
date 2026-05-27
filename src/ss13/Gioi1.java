package ss13;

import java.util.ArrayList;

interface Invoice {

    void addItem(String item);

    void updateItem(int index, String item);

    void delete(int index);

    void display();
}

public class Gioi1 implements Invoice {

    private ArrayList<String> invoices = new ArrayList<>();

    @Override
    public void addItem(String item) {

        invoices.add(item);

        System.out.println("Hoa don da duoc them thanh cong.");
    }

    @Override
    public void updateItem(int index, String item) {

        if (index >= 0 && index < invoices.size()) {

            invoices.set(index, item);

            System.out.println("Hoa don da duoc cap nhat thanh cong.");

        } else {

            System.out.println("Khong tim thay hoa don tai vi tri = " + index);
        }
    }

    @Override
    public void delete(int index) {

        if (index >= 0 && index < invoices.size()) {

            invoices.remove(index);

            System.out.println("Hoa don da duoc xoa thanh cong.");

        } else {

            System.out.println("Khong tim thay hoa don tai vi tri = " + index);
        }
    }

    @Override
    public void display() {

        if (invoices.isEmpty()) {

            System.out.println("Danh sach hoa don rong.");

        } else {

            System.out.println("===== DANH SACH HOA DON =====");

            for (int i = 0; i < invoices.size(); i++) {

                System.out.println(i + ". " + invoices.get(i));
            }
        }
    }

    public static void main(String[] args) {

        Gioi1 manager = new Gioi1();

        System.out.println("===== THEM HOA DON =====");

        manager.addItem("Ma hoa don: HD0001, So tien: 500000");

        manager.addItem("Ma hoa don: HD0002, So tien: 900000");

        System.out.println();

        manager.display();

        System.out.println();

        System.out.println("===== SUA HOA DON =====");

        manager.updateItem(1,
                "Ma hoa don: HD0002, So tien: 1200000");

        System.out.println();

        manager.display();

        System.out.println();

        System.out.println("===== XOA HOA DON =====");

        manager.delete(0);

        System.out.println();

        manager.display();
    }
}