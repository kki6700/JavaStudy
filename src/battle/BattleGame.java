package battle;

public class BattleGame {
    public static void main(String[] args) {
        KingSlime red = new KingSlime(SlimeColor.RED);
        KingSlime blue = new KingSlime(SlimeColor.BLUE);

//        red.attack(blue);
//        blue.attack(red);
//
//        System.out.println(red.getName() + " HP " + red.getHp());
//        System.out.println(blue.getName() + " HP " + blue.getHp());
        int turn = 1;
        while (red.isAlive() && blue.isAlive()){
            System.out.println("----- " + turn + "턴 -----");
            
            red.attack(blue);
            System.out.println(blue.getName() + " HP " + blue.getHp());
            if (!blue.isAlive()) break;
            
            blue.attack(red);
            System.out.println(red.getName() + " HP " + red.getHp());
            red.regenerate();
            blue.regenerate();
            System.out.println("재생 후: 적색 " + red.getHp() + " / 청색 " + blue.getHp());
            
            
            turn++;
            
        }
        KingSlime winner = red.isAlive() ? red : blue;
        System.out.println(winner.getName() + " 승리! ");
    }
    
}