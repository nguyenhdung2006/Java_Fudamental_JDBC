package s14;

import java.util.ArrayList;
import java.util.Scanner;

class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException(
                    "Sai độ dài (phải gồm đúng 10 chữ số)");
        }

        for (int i = 0; i < phone.length(); i++) {

            if (!Character.isDigit(phone.charAt(i))) {

                throw new InvalidPhoneNumberLengthException(
                        "Chứa ký tự không hợp lệ");
            }
        }
    }
}

public class Gioi2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> validPhones = new ArrayList<>();
        ArrayList<String> invalidPhones = new ArrayList<>();

        System.out.print("Nhập danh sách số điện thoại: ");

        String input = sc.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {

            phone = phone.trim();

            try {

                InvalidPhoneNumberLengthException
                        .validatePhoneNumber(phone);

                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {

                invalidPhones.add(phone + " -> " + e.getMessage());
            }
        }

        System.out.println("\n===== DANH SÁCH HỢP LỆ =====");

        for (String phone : validPhones) {
            System.out.println(phone);
        }

        System.out.println("\n===== DANH SÁCH KHÔNG HỢP LỆ =====");

        for (String phone : invalidPhones) {
            System.out.println(phone);
        }

        sc.close();
    }
}