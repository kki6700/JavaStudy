package battle;

import java.awt.*;

public class Rage implements Trait {
    private final int bonus;
    public Rage(int bonus) {this.bonus = bonus; }
    
    @Override
    public  int changeAttack(int attack, int hp, int maxHp) {
        if (hp <= maxHp / 2) {
            return attack += bonus;
        }
        return attack;
    }
}
