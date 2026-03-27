public class Player {
    private int x;
    private int y;
    private int shield;
    private boolean keyStat;
    private int maxHP;
    private int currentHP;


    public Player(int row,int column,int currentHP,int maxhp){
        this.x=row;
        this.y=column;
        this.currentHP=currentHP;
        this.keyStat=false;
        this.shield=0;
        this.maxHP=maxhp;
    }
    /**
     * Deep copy constructor that i used during backtracking.
     * Each recursive branch gets its own independent player/copy state.
     *
     * @param oldPlayer player to copy
     */

    public Player(Player oldPlayer) {
        this.currentHP = oldPlayer.currentHP;
        this.shield = oldPlayer.shield;
        this.keyStat = oldPlayer.keyStat;
        this.x = oldPlayer.x;
        this.y = oldPlayer.y;
        this.maxHP=oldPlayer.maxHP;
    }

    public int getHp(){
        return this.currentHP;}

    public int getShield(){
        return this.shield;}

    public boolean getkeyStat(){
        return this.keyStat;}

    /**
     * Applies damage to the player, reducing shield first if exists.
     * Effective damage = max(0, damage - shieldValue).
     *
     * @param damage incoming damage amount
     */
    public void takeDamage(int damage){
        if (this.shield>0){
            int realDamage= shield-damage;
            if (realDamage<0){
                realDamage= Math.abs(realDamage);
                this.currentHP-=realDamage;
                this.shield=0;
            }
            else{
                this.shield=0;
            }
        }
        else{
            this.currentHP-=damage;
        }
    }


    public void setShield(int shield){
        this.shield=shield;
    }

    public void setKey(boolean hasKey){
        this.keyStat=hasKey;
    }

    public void takeHeal(int heal){
        this.currentHP+=heal;
        if(this.currentHP>maxHP){
            this.currentHP=maxHP;
        }
    }

}
