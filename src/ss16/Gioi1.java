package ss16;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Gioi1 {

    static class Message {
        private String sender;
        private String content;
        private LocalDateTime timestamp;

        public Message(String sender, String content, LocalDateTime timestamp) {
            this.sender = sender;
            this.content = content;
            this.timestamp = timestamp;
        }

        public String getSender() {
            return sender;
        }

        public String getContent() {
            return content;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        @Override
        public String toString() {
            return "[" + timestamp.format(dateTimeFormatter) + "] "
                    + sender + ": " + content;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static List<Message> messages = new ArrayList<>();

    static DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    static DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MESSAGE MANAGEMENT =====");
            System.out.println("1. Gui tin nhan");
            System.out.println("2. Xem lich su chat");
            System.out.println("3. Loc tin nhan theo nguoi gui");
            System.out.println("4. Loc tin nhan theo ngay");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    sendMessage();
                    break;

                case 2:
                    showHistory();
                    break;

                case 3:
                    filterBySender();
                    break;

                case 4:
                    filterByDate();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }

    static void sendMessage() {
        System.out.print("Nhap ten nguoi gui: ");
        String sender = sc.nextLine();

        System.out.print("Nhap noi dung tin nhan: ");
        String content = sc.nextLine();

        LocalDateTime timestamp = LocalDateTime.now();

        messages.add(new Message(sender, content, timestamp));

        System.out.println("Gui tin nhan thanh cong!");
    }

    static void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chua co tin nhan nao!");
            return;
        }

        System.out.println("\n===== LICH SU CHAT =====");

        for (Message message : messages) {
            System.out.println(message);
        }
    }

    static void filterBySender() {
        System.out.print("Nhap ten nguoi gui can loc: ");
        String sender = sc.nextLine();

        System.out.println("\n===== TIN NHAN CUA " + sender + " =====");

        messages.stream()
                .filter(message -> message.getSender().equalsIgnoreCase(sender))
                .forEach(System.out::println);
    }

    static void filterByDate() {
        try {
            System.out.print("Nhap ngay can loc (dd/MM/yyyy): ");
            LocalDate date = LocalDate.parse(sc.nextLine(), dateFormatter);

            System.out.println("\n===== TIN NHAN NGAY " + date.format(dateFormatter) + " =====");

            messages.stream()
                    .filter(message -> message.getTimestamp().toLocalDate().equals(date))
                    .forEach(System.out::println);

        } catch (DateTimeParseException e) {
            System.out.println("Loi: Sai dinh dang ngay! Vui long nhap theo dd/MM/yyyy");
        }
    }
}