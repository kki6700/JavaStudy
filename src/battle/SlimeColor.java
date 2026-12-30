package battle;

public enum SlimeColor {
    RED("적색", 120, 25, 0, 10),
    BLUE("청색", 180, 15, 5, 0);
    
    
    private  final String label;
    private  final int maxHp;
    private  final  int attack;
    private  final  int regen;
    private  final int rage;
    SlimeColor(String label, int maxHp, int attack, int regen, int rage){
        this.label = label;
        this.maxHp = maxHp;
        this.attack = attack;
        this.regen = regen;
        this.rage = rage;
        
        
    }
    
    public String getLabel(){return label;}
    public int getMaxHp() {return  maxHp;}
    public int getAttack(){return attack;}
    public int getRegen(){return regen;}
    public int getRage(){return rage;}
}
