public class ArtifactRoom extends Room{
    private char artifactType;
    public ArtifactRoom(int x,int y,char t) {
        super(x, y, t);
        this.artifactType = t;
    }


    public void effect(Player p){
        switch (artifactType){
            case('A') :
                p.setShield(6);
                break;
            case('B') :
                p.setShield(4);
                break;
            case('L') :
                p.takeHeal(10);
        }
    }
}
