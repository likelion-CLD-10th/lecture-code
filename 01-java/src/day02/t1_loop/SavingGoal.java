package day02.t1_loop;

public class SavingGoal {
    public static void main(String[] args) {
        long balance = 0;
        long deposit = 300000;
        long goal = 1000000;
        int month = 0;

        while (balance < goal) {
            balance += deposit;
            month++;
        }

        System.out.println(month + "개월 뒤 " + balance + "원");
    }
}
