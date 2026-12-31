package day02.t3_method;

public class PassValue {
    public static void main(String[] args) {
        long balance = 10000;

        addBonus(balance);

        System.out.println("main의 balance: " + balance);
    }

    static void addBonus(long balance) {
        balance += 5000;
        System.out.println("addBonus의 balance: " + balance);
    }
}
