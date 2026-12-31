package day02.t3_method;

public class Fee {
    public static void main(String[] args) {
        long fee1 = calcFee(50000);
        long fee2 = calcFee(2000000);

        System.out.println("수수료: " + fee1 + "원");
        System.out.println("수수료: " + fee2 + "원");
    }

    static long calcFee(long amount) {
        if (amount >= 1000000) {
            return 0;
        }
        return 500;
    }
}
