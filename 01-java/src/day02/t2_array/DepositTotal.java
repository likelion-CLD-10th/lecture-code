package day02.t2_array;

import java.util.Arrays;

public class DepositTotal {
    public static void main(String[] args) {
        long[] deposits = {50000, 30000, 70000, 20000, 40000};

        long total = 0;
        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }

        long max = deposits[0];
        for (long deposit : deposits) {
            if (deposit > max) {
                max = deposit;
            }
        }

        System.out.println(Arrays.toString(deposits));
        System.out.println("합계: " + total + "원");
        System.out.println("최대: " + max + "원");
    }
}
