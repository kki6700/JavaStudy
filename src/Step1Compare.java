import java.util.List;

// 1번: 문자열과 Integer 비교 (배운 내용 확인용)
public class Step1Compare {
    public static void main(String[] args) {
        String input = new String("yes");
        String answer = null;
        List<Integer> nums = List.of(1000, 1000);

        System.out.println(input == "yes");                  // false: 다른 객체
        System.out.println("yes".equals(input));             // true : 내용이 같음
        System.out.println("yes".equals(answer));            // false: null이어도 안전
        System.out.println(nums.get(0).equals(nums.get(1))); // true : 값이 같음
    }
}
