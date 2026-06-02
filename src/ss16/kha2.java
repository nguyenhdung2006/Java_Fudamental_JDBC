package ss16;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class kha2 {

    static class Event {
        private String name;
        private LocalDateTime startDate;
        private LocalDateTime endDate;

        public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
            this.name = name;
            this.startDate = startDate;
            this.endDate = endDate;
        }

        public String getName() {
            return name;
        }

        public LocalDateTime getStartDate() {
            return startDate;
        }

        public LocalDateTime getEndDate() {
            return endDate;
        }

        @Override
        public String toString() {
            return "Ten su kien: " + name +
                    ", Bat dau: " + startDate.format(formatter) +
                    ", Ket thuc: " + endDate.format(formatter) +
                    ", Trang thai: " + getStatus();
        }

        public String getStatus() {
            LocalDateTime now = LocalDateTime.now();

            if (now.isBefore(startDate)) {
                return "Sap toi";
            } else if (now.isAfter(endDate)) {
                return "Da qua";
            } else {
                return "Dang dien ra";
            }
        }
    }

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Event> events = new ArrayList<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== EVENT MANAGEMENT =====");
            System.out.println("1. Them su kien");
            System.out.println("2. Hien thi danh sach su kien");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addEvent();
                    break;

                case 2:
                    showEvents();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }

    static void addEvent() {
        try {
            System.out.print("Nhap ten su kien: ");
            String name = sc.nextLine();

            System.out.print("Nhap thoi gian bat dau (dd/MM/yyyy HH:mm): ");
            LocalDateTime startDate = LocalDateTime.parse(sc.nextLine(), formatter);

            System.out.print("Nhap thoi gian ket thuc (dd/MM/yyyy HH:mm): ");
            LocalDateTime endDate = LocalDateTime.parse(sc.nextLine(), formatter);

            if (endDate.isBefore(startDate)) {
                System.out.println("Loi: Thoi gian ket thuc khong duoc truoc thoi gian bat dau!");
                return;
            }

            events.add(new Event(name, startDate, endDate));
            System.out.println("Them su kien thanh cong!");

        } catch (DateTimeParseException e) {
            System.out.println("Loi: Sai dinh dang ngay gio! Vui long nhap theo dd/MM/yyyy HH:mm");
        }
    }

    static void showEvents() {
        if (events.isEmpty()) {
            System.out.println("Danh sach su kien rong!");
            return;
        }

        System.out.println("\n===== DANH SACH SU KIEN =====");

        for (Event event : events) {
            System.out.println(event);
        }
    }
}