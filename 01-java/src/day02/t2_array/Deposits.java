package day02.t2_array;

public class Deposits {
    public static void main(String[] args) {
        long[] deposits = {50000, 30000, 70000, 20000, 40000};

        System.out.println(deposits[0]);
        System.out.println(deposits.length);

        deposits[1] = 35000;
        System.out.println(deposits[1]);

        System.out.println(deposits[deposits.length - 1]);
    }
}
