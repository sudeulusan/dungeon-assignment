public abstract class Room {
    private char type;//E,X,T..
    private int row;
    private int column;
    public char getType(){
        return this.type;
    }
    public Room(int x, int y, char type) { //constructor
        this.row = x;
        this.column = y;
        this.type = type;
    }

    public abstract void effect(Player p);



}
