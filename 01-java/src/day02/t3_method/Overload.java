package day02.t3_method;

public class Overload {
    public static void main(String[] args) {
        System.out.println(calcFee(50000));
        System.out.println(calcFee(50000, true));
    }

    static long calcFee(long amount) {
        return calcFee(amount, false);
    }

    static long calcFee(long amount, boolean vip) {
        if (vip || amount >= 1000000) {
            return 0;
        }
        return 500;
    }
}
