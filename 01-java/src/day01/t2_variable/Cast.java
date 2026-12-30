package day01.t2_variable;

public class Cast {
    public static void main(String[] args) {
        long total = 10000;
        int count = 3;

        double average = (double) total / count;
        int cut = (int) average;

        long big = 3_000_000_000L;
        int broken = (int) big;

        System.out.println(average);
        System.out.println(cut);
        System.out.println(broken);
    }
}
