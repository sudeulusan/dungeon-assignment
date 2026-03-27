public class MonsterRoom extends Room{
    public MonsterRoom(int x,int y,char type) {
        super(x, y, type);
    }
    public void effect(Player p){
        p.takeDamage(30);
    }
}
