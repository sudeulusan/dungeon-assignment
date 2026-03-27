public class HealRoom extends Room{
    public HealRoom(int x,int y,char type) {
        super(x, y, type);
    }
    public void effect(Player p){
        p.takeHeal(15);
        }
}
