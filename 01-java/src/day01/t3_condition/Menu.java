package day01.t3_condition;

public class Menu {
    public static void main(String[] args) {
        int menu = 2;

        String action = switch (menu) {
            case 1 -> "잔액 조회";
            case 2 -> "입금";
            case 3 -> "출금";
            default -> "잘못된 입력";
        };

        System.out.println(action);
    }
}
