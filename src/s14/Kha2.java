package s14;

import java.util.ArrayList;
import java.util.Scanner;

public class Kha2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> validNumbers = new ArrayList<>();

        int invalidCount = 0;

        System.out.println("===== NHẬP DANH SÁCH CHUỖI =====");
        System.out.println("Nhập exit để kết thúc.");

        while (true) {

            System.out.print("Nhập chuỗi: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {

                int number = Integer.parseInt(input);

                validNumbers.add(number);

                System.out.println("Hợp lệ -> " + number);

            } catch (NumberFormatException e) {

                invalidCount++;

                System.out.println("Không hợp lệ -> \"" + input + "\"");
            }
        }

        System.out.println("\n===== THỐNG KÊ =====");

        System.out.println("Số lượng chuỗi hợp lệ: "
                + validNumbers.size());

        System.out.println("Số lượng chuỗi không hợp lệ: "
                + invalidCount);

        System.out.println("Danh sách số nguyên hợp lệ:");

        for (int number : validNumbers) {
            System.out.println(number);
        }

        sc.close();
    }
}