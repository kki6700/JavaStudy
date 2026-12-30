package battle;

public class KingSlime {
    
    private final SlimeColor color;
    private int hp;
    
    public  KingSlime(SlimeColor color){
        this.color = color;
        this.hp = color.getMaxHp();
    }
    
    public void  attack(KingSlime target){
        int damage = color.getAttack();
        if (hp <= color.getMaxHp()/2){
            damage += color.getRage();
        }
        target.takeDamage(damage);
        
    }
    
    public void takeDamage(int damage){
        this.hp -= damage;
        if (hp < 0) hp = 0;
        
    }
    public  boolean isAlive(){
        return hp > 0;
    }
    public void regenerate(){
        if (!isAlive()) return;
        hp += color.getRegen();
        if (hp > color.getMaxHp())hp = color.getMaxHp();
    }
    
    
    
    public String getName() {return color.getLabel() + " 킹슬라임";}
    public  int getHp(){return  hp;}
}
