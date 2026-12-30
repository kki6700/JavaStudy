package battle;

public interface Trait {
    default int changeAttack(int attack, int hp, int maxHp){ return attack;}
    
    default  int healPerturn() {return 0;}
    
}

