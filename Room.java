/**
 * Abstact base class.Each room has a type and applies effect on the player per entry.
 */
public abstract class Room {
    private char type;//E,X,T..
    private int row;
    private int column;
    public char getType(){
        return this.type;
    }
    /**
     * @param x    row position of the room
     * @param y    column position of the room
     * @param type character representing the room type
     */
    public Room(int x, int y, char type) {
        this.row = x;
        this.column = y;
        this.type = type;
    }

    /**
     * Applies this room's effect to the given player.
     * @param p the player who is entering the room.
     */
    public abstract void effect(Player p);



}
