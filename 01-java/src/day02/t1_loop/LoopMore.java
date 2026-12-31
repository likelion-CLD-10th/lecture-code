package day02.t1_loop;

public class LoopMore {
    public static void main(String[] args) {
        int count = 0;
        do {
            count++;
            System.out.println("비밀번호 입력 시도 " + count + "회");
        } while (count < 3);

        for (int year = 1; year <= 2; year++) {
            for (int quarter = 1; quarter <= 4; quarter++) {
                System.out.print(year + "년차 " + quarter + "분기  ");
            }
            System.out.println();
        }
    }
}
