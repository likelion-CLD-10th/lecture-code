package day02.t1_loop;

import java.util.Scanner;

public class AccountLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long balance = 10000;

        while (true) {
            System.out.print("메뉴 (1 조회 / 2 입금 / 0 종료): ");
            int menu = scanner.nextInt();

            if (menu == 0) {
                break;
            }
            if (menu != 1 && menu != 2) {
                System.out.println("잘못된 입력입니다.");
                continue;
            }
            if (menu == 2) {
                System.out.print("입금액: ");
                balance += scanner.nextLong();
            }
            System.out.println("잔액: " + balance + "원");
        }

        System.out.println("이용해 주셔서 감사합니다.");
        scanner.close();
    }
}
