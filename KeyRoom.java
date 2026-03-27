public class KeyRoom extends Room{
    public KeyRoom(int x,int y,char type) {
        super(x, y, 'K');
    }
    public void effect(Player p){
        p.setKey(true);
    }
}
