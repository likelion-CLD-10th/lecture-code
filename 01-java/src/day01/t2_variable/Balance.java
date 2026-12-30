package day01.t2_variable;

public class Balance {
    public static void main(String[] args) {
        long balance = 10000;
        long deposit = 5000;

        balance = balance + deposit;

        System.out.println("잔액: " + balance + "원");
    }
}
