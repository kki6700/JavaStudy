import java.util.List;

// 5번: 람다와 스트림. TODO 줄의 주석(//)을 풀고 ____를 채워 보세요.
public class Step5Stream {
    public static void main(String[] args) {
        List<Integer> hps = List.of(30, 0, 50, 0, 10);

        // 예시: 20보다 큰 것만 거르기
        List<Integer> big = hps.stream()
                .filter(hp -> hp > 20)
                .toList();
        System.out.println(big); // [30, 50]

        // TODO 1. 살아 있는(0보다 큰) hp만 거르기
        List<Integer> alive = hps.stream()
                 .filter(hp -> hp > 0)
                 .toList();
         System.out.println(alive); // [30, 50, 10]

        // TODO 2. 모든 hp를 2배로 바꾸기
         List<Integer> doubled = hps.stream()
                 .map(hp -> hp *2)
                 .toList();
         System.out.println(doubled); // [60, 0, 100, 0, 20]

        // TODO 3. 살아 있는 것만 골라서 2배로 바꾸기
         List<Integer> both = hps.stream()
                 .filter(hp -> hp > 0)
                 .map(hp -> hp * 2)
                 .toList();
         System.out.println(both); // [60, 100, 20]
    }
}
