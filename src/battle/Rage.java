package battle;

import java.awt.*;

public class Rage implements Trait {
    private final int bouns;
    public Rage(int bouns) {this.bouns = bouns; }
    
    @Override
    public  int changeAttack(int attack, int hp, int maxHp) {
        if (hp <= maxHp / 2) {
            return attack += bouns;
        }
        return attack;
    }
}
