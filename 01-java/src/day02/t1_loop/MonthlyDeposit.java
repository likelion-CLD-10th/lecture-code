package day02.t1_loop;

public class MonthlyDeposit {
    public static void main(String[] args) {
        long balance = 0;
        long deposit = 100000;

        for (int month = 1; month <= 6; month++) {
            balance += deposit;
            System.out.println(month + "개월: " + balance + "원");
        }

        System.out.println("최종 잔액: " + balance + "원");
    }
}
