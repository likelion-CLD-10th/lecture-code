package day02.t3_method;

public class Transfer {
    public static void main(String[] args) {
        long balance = 10000;

        balance = withdraw(balance, 3000);
        balance = withdraw(balance, 9000);

        printBalance(balance);
    }

    static long withdraw(long balance, long amount) {
        if (!canWithdraw(balance, amount)) {
            System.out.println("출금 불가: " + amount + "원");
            return balance;
        }
        return balance - amount;
    }

    static boolean canWithdraw(long balance, long amount) {
        return amount > 0 && amount <= balance;
    }

    static void printBalance(long balance) {
        System.out.println("잔액: " + balance + "원");
    }
}
