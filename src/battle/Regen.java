package battle;

public class Regen implements Trait{
    private  final int amount;
    
    public  Regen(int amount) {this.amount = amount;}
    
    @Override
    public  int healPerTurn() { return  amount;}
    
    
}
