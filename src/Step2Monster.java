// Monster를 다 채운 뒤 아래 주석(//)을 풀고 실행해 보세요.
public class Step2Monster {
    public static void main(String[] args) {
        System.out.println("Monster를 완성한 뒤 아래 주석을 풀어 주세요.");

        Monster m = new Monster();
        m.setHp(50);
        System.out.println(m.getHp()); // 50이 나와야 함
        m.setHp(-10);
         System.out.println(m.getHp()); // 0이 나와야 함


        Slime s = new Slime();
        s.setHp(30);
        System.out.println(s.getHp());   // 30: Monster에서 물려받음
        System.out.println(s.attack());  // 5
    }
}
