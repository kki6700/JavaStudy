import java.util.HashMap;
import java.util.Map;

public class Step4Count {
    public static void main(String[] args) {
        String[] items = {"포션", "검", "포션", "방패", "포션", "검"};
        Map<String, Integer> count = new HashMap<>();

        for (String item : items) {
            count.put(item,  count.getOrDefault(item, 0)+ 1);
        }

        System.out.println(count.get("포션"));
        System.out.println(count.get("검"));
        System.out.println(count.get("활"));
    }
}