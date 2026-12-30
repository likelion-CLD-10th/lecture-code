package day01.t2_variable;

public class Operator {
    public static void main(String[] args) {
        long balance = 10000;
        long amount = 3000;

        System.out.println(balance / amount);
        System.out.println(balance % amount);

        balance -= amount;
        System.out.println(balance);

        System.out.println(amount <= balance);
        System.out.println(amount > 0 && amount <= balance);
    }
}
