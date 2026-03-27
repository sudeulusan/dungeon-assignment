public class Player {
    private int hp;
    private int x;
    private int y;
    private int shield;
    private boolean keyStat;
    private int maxHP;
    private int currentHP;
    public Player(int row,int column,int currentHP,int maxhp){ //constructor method for player
        this.x=row;
        this.y=column;
        this.currentHP=currentHP;
        this.keyStat=false;
        this.shield=0;
        this.maxHP=maxhp;
    }
    public Player(Player oldPlayer) { //To deep copy when we do backtracking I use this stats
        this.currentHP = oldPlayer.currentHP;
        this.shield = oldPlayer.shield;
        this.keyStat = oldPlayer.keyStat;
        this.x = oldPlayer.x;
        this.y = oldPlayer.y;
    }
    public int getHp(){
        return this.hp;}

    public int getShield(){
        return this.shield;}

    public boolean getkeyStat(){
        return this.keyStat;}

    public void takeDamage(int Damage){ //This method checks if the shield exits if it is then it applies
        if (this.shield>0){
            int realDamage= shield-Damage;
            if (realDamage<0){
                realDamage= Math.abs(realDamage);
                this.hp-=realDamage;
                this.shield=0;
            }
            else{
                this.shield=0;
            }
        }
        else{
            this.hp-=Damage;
        }
    }
    public void setShield(int shield){
        this.shield=shield;

    }
    public void setKey(boolean hasKey){
        this.keyStat=hasKey;

    }
    public void takeHeal(int Heal){
        this.currentHP+=Heal;
        if(this.currentHP>maxHP){
            this.currentHP=maxHP;
        }
    }
}
