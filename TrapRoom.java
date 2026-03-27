public class TrapRoom extends Room{
    public TrapRoom(int x,int y,char type) {
        super(x, y, type);
    }
    public void effect(Player p){
        p.takeDamage(20);
    }
}
