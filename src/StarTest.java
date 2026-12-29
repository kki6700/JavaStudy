// 별 찍기: 숫자를 입력하면 그 줄 수만큼 별 삼각형 출력
// 4를 입력했을 때 목표 출력
//   *
//   **
//   ***
//   ****

import java.util.Scanner;

public class StarTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("몇 줄? ");

        int n = sc.nextInt();  // TODO 1: 0 대신, sc로 정수 하나 읽기

        for (int i = 1; i <= n; i++) {        // i는 지금 몇 번째 줄인지
            for (int j = 1; j <= i; j++) {    // TODO 2: 0 대신, 이 줄에 찍을 별 개수
                System.out.print("*");
            }
            System.out.println();             // 한 줄이 끝나면 줄 바꾸기
        }
    }
}
