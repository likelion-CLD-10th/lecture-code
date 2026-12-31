package day02.t2_array;

public class Grid {
    public static void main(String[] args) {
        long[][] deposits = {
                {50000, 30000, 70000},
                {20000, 40000, 10000}
        };

        System.out.println(deposits[1][2]);
        System.out.println(deposits.length);
        System.out.println(deposits[0].length);

        for (int account = 0; account < deposits.length; account++) {
            long total = 0;
            for (int month = 0; month < deposits[account].length; month++) {
                total += deposits[account][month];
            }
            System.out.println((account + 1) + "번 계좌 합계: " + total + "원");
        }
    }
}
