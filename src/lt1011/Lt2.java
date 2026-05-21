package ss11;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public String getAssetCode() {
        return assetCode;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public void showInfo() {
        System.out.println("Mã tài sản: " + assetCode);
        System.out.println("Tên tài sản: " + name);
        System.out.println("Giá mua: " + purchasePrice);
    }
}

class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, int ram, String cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("RAM: " + ram + "GB");
        System.out.println("CPU: " + cpu);
    }
}

class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.9;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Số cổng: " + numberOfPorts);
    }
}

public class Lt2 {

    static ArrayList<Asset> assets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void showValue(Asset a) {
        a.showInfo();
        System.out.println("Giá trị sau khấu hao: " + a.getMarketValue());
    }

    public static void addAsset() {
        System.out.println("1. Computer");
        System.out.println("2. Network Device");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {

            System.out.print("Nhập mã tài sản: ");
            String code = sc.nextLine();

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập giá mua: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập RAM: ");
            int ram = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập CPU: ");
            String cpu = sc.nextLine();

            assets.add(new Computer(code, name, price, ram, cpu));

        } else if (choice == 2) {

            System.out.print("Nhập mã tài sản: ");
            String code = sc.nextLine();

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập giá mua: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập số cổng: ");
            int ports = Integer.parseInt(sc.nextLine());

            assets.add(new NetworkDevice(code, name, price, ports));
        }
    }

    public static void showReport() {

        if (assets.isEmpty()) {
            System.out.println("Danh sách rỗng");
            return;
        }

        for (Asset a : assets) {
            showValue(a);
            System.out.println("-------------------");
        }
    }

    public static void search(String assetCode) {

        boolean found = false;

        for (Asset a : assets) {

            if (a.getAssetCode().equalsIgnoreCase(assetCode)) {
                showValue(a);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy");
        }
    }

    public static void search(double price) {

        boolean found = false;

        for (Asset a : assets) {

            if (a.getPurchasePrice() > price) {
                showValue(a);
                System.out.println("-------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có tài sản phù hợp");
        }
    }

    public static void updatePrice() {

        System.out.print("Nhập mã tài sản cần sửa: ");
        String code = sc.nextLine();

        boolean found = false;

        for (Asset a : assets) {

            if (a.getAssetCode().equalsIgnoreCase(code)) {

                System.out.print("Nhập giá mới: ");
                double newPrice = Double.parseDouble(sc.nextLine());

                a.setPurchasePrice(newPrice);

                System.out.println("Cập nhật thành công");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy tài sản");
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("===== MENU =====");
            System.out.println("1. Nhập tài sản");
            System.out.println("2. Xuất báo cáo");
            System.out.println("3. Tìm theo mã");
            System.out.println("4. Tìm theo giá");
            System.out.println("5. Sửa giá mua");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addAsset();
                    break;

                case 2:
                    showReport();
                    break;

                case 3:
                    System.out.print("Nhập mã tài sản: ");
                    String code = sc.nextLine();
                    search(code);
                    break;

                case 4:
                    System.out.print("Nhập mức giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    search(price);
                    break;

                case 5:
                    updatePrice();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}