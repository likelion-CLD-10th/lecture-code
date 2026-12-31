# 01-java

IntelliJ IDEA로 이 폴더(`01-java`)를 열고 `src`를 소스 루트로 지정함 (JDK 21).

## day01 (Java 1) — 개발 환경과 Java 첫걸음

| 구분 | 파일 | 내용 | 기대 출력 |
|---|---|---|---|
| 이론 1 | `src/day01/t1_run/Hello.java` | 첫 프로그램 | `Hello, CLD10` |
| 이론 2 | `src/day01/t2_variable/Balance.java` | 변수 선언 · 재대입 | `잔액: 15000원` |
| 이론 2 | `src/day01/t2_variable/TypeRange.java` | 자료형 범위 · 오버플로 | `2147483647` / `9223372036854775807` / `-2147483648` / `0.30000000000000004` |
| 이론 2 | `src/day01/t2_variable/Cast.java` | 형변환 | `3333.3333333333335` / `3333` / `-1294967296` |
| 이론 2 | `src/day01/t2_variable/Operator.java` | 연산자 | `3` / `1000` / `7000` / `true` / `true` |
| 이론 3 | `src/day01/t3_condition/Withdraw.java` | if | `잔액이 부족합니다. 현재 잔액: 10000원` |
| 이론 3 | `src/day01/t3_condition/Menu.java` | switch | `입금` |
| 이론 3 | `src/day01/t3_condition/AccountMenu.java` | Scanner + switch (실습 출발점) | 입력에 따라 달라짐 |

실행: 파일을 열고 `main` 왼쪽 초록 삼각형을 누름.

## day02 (Java 2) — 반복문 · 배열 · 메서드

| 구분 | 파일 | 내용 | 기대 출력 |
|---|---|---|---|
| 이론 1 | `src/day02/t1_loop/MonthlyDeposit.java` | for | `1개월: 100000원` ~ `6개월: 600000원` / `최종 잔액: 600000원` |
| 이론 1 | `src/day02/t1_loop/SavingGoal.java` | while | `4개월 뒤 1200000원` |
| 이론 1 | `src/day02/t1_loop/AccountLoop.java` | break · continue (day01 AccountMenu를 반복으로 발전) | 입력에 따라 달라짐. 예: `2` `5000` `7` `0` 입력 시 `잔액: 15000원` / `잘못된 입력입니다.` / `이용해 주셔서 감사합니다.` |
| 이론 1 | `src/day02/t1_loop/LoopMore.java` | do-while · 중첩 반복문 (덧붙이는 개념) | `비밀번호 입력 시도 1회` ~ `3회` / `1년차 1분기 … 4분기` / `2년차 1분기 … 4분기` |
| 이론 2 | `src/day02/t2_array/Deposits.java` | 배열 선언 · 인덱스 | `50000` / `5` / `35000` / `40000` |
| 이론 2 | `src/day02/t2_array/DepositTotal.java` | 배열 순회 · 합계 · 최댓값 | `[50000, 30000, 70000, 20000, 40000]` / `합계: 210000원` / `최대: 70000원` |
| 이론 2 | `src/day02/t2_array/Grid.java` | 2차원 배열 (덧붙이는 개념) | `10000` / `2` / `3` / `1번 계좌 합계: 150000원` / `2번 계좌 합계: 70000원` |
| 이론 3 | `src/day02/t3_method/Fee.java` | 메서드 선언 · 호출 | `수수료: 500원` / `수수료: 0원` |
| 이론 3 | `src/day02/t3_method/Transfer.java` | 여러 메서드로 나누기 (디버거 시연용) | `출금 불가: 9000원` / `잔액: 7000원` |
| 이론 3 | `src/day02/t3_method/PassValue.java` | 값 전달 | `addBonus의 balance: 15000` / `main의 balance: 10000` |
| 이론 3 | `src/day02/t3_method/Overload.java` | 메서드 오버로딩 (덧붙이는 개념) | `500` / `0` |

