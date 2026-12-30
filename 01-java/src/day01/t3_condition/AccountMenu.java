package day01.t3_condition;

import java.util.Scanner;

public class AccountMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long balance = 10000;

        System.out.print("메뉴 선택 (1 조회 / 2 입금 / 3 출금): ");
        int menu = scanner.nextInt();

        switch (menu) {
            case 1 -> System.out.println("잔액: " + balance + "원");
            case 2 -> {
                System.out.print("입금액: ");
                long amount = scanner.nextLong();
                balance += amount;
                System.out.println("입금 완료. 잔액: " + balance + "원");
            }
            case 3 -> {
                System.out.print("출금액: ");
                long amount = scanner.nextLong();
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("출금 완료. 잔액: " + balance + "원");
                } else {
                    System.out.println("출금할 수 없습니다. 현재 잔액: " + balance + "원");
                }
            }
            default -> System.out.println("잘못된 입력입니다.");
        }

        scanner.close();
    }
}
