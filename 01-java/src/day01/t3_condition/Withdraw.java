package day01.t3_condition;

public class Withdraw {
    public static void main(String[] args) {
        long balance = 10000;
        long amount = 12000;

        if (amount <= 0) {
            System.out.println("출금액은 0보다 커야 합니다.");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("출금 완료. 잔액: " + balance + "원");
        } else {
            System.out.println("잔액이 부족합니다. 현재 잔액: " + balance + "원");
        }
    }
}
