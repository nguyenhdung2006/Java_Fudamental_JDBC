package s14;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Gioi1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 1000000;
        int minBalance = 50000;

        try {

            System.out.print("Nhập số tiền muốn rút: ");
            int withdraw = sc.nextInt();

            if (withdraw > balance) {

                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");

            } else if (balance - withdraw < minBalance) {

                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");

            } else {

                balance -= withdraw;

                System.out.println("Rút tiền thành công!");
                System.out.println("Số tiền đã rút: " + withdraw + " đồng");
                System.out.println("Số dư còn lại: " + balance + " đồng");
            }

        } catch (InputMismatchException e) {

            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");

        }

        sc.close();
    }
}