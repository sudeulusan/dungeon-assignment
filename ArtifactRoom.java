public class ArtifactRoom extends Room{
    private char artifactType;
    /**
     * @param x row position
     * @param y column position
     * @param t artifact type character (A, B, or L)
     */
    public ArtifactRoom(int x,int y,char t) {
        super(x, y, t);
        this.artifactType = t;
    }

    /**
     * Applies artifact effect based on type: A = ArmorRelic (+6 shield),
     * B = BoostRelic (+4 shield), L = RelicHeal (+10 HP).
     */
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
                break;
        }
    }
}
