import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Dungeon {
    private Room[][] grid;

    /**
     * PathNode is a static inner class since it only makes sense within Dungeon context.
     * Stores a single step in the path: position and player's HP at that point.
     */
    static class PathNode{
        int r;
        int c;
        int hp;

        public PathNode(int r, int c, int hp) {
            this.r=r;
            this.c=c;
            this.hp=hp;
        }
        @Override
        //override to determine output format
        public String toString() {
            return "(" + r + "," + c + "," + hp + ")";
        }
    }



    private ArrayList<PathNode> bestPath =new ArrayList<>();

    private int N;
    private int M;
    private boolean[][] isVisited;
    private boolean keyFound;

    public Dungeon(int N, int M) {
        this.N = N;
        this.M = M;
        this.isVisited = new boolean[N][M];
        this.grid = new Room[N][M];
    }

    public boolean getKeyEverFound(){
        return keyFound;
    }

    public void setVisited(int row, int col, boolean value) {
        this.isVisited[row][col] = value;
    }

    public void setGrid(Room[][] grid) {
        this.grid = grid;
    }
    public ArrayList<PathNode> getBestPath() {
        return bestPath;
    }
    /**
     * Recursively explores all paths using backtracking.
     * Tries directions in order: Up, Right, Down, Left.
     * Updates bestPath if a better valid path is found.
     *
     * @param r current row
     * @param c current column
     * @param p current player state (i am using deep copy in that method)
     * @param currentPath path taken so far
     */
    void Backtrack(int r, int c, Player p, ArrayList<PathNode> currentPath) {

        Room currentRoom = grid[r][c];
        if (currentRoom.getType() == 'K'){
            keyFound=true;
        }

        if (currentRoom.getType() == 'X' && p.getkeyStat()) {
            // Prefer path with higher remaining HP; if equal, prefer shorter path
            if (bestPath.isEmpty()) {
                bestPath = new ArrayList<>(currentPath);
            }
            else if (p.getHp() > bestPath.get(bestPath.size() - 1).hp) {
                bestPath = new ArrayList<>(currentPath);
            }
            else if (p.getHp() == bestPath.get(bestPath.size() - 1).hp &&
                    bestPath.size() > currentPath.size()) {
                bestPath = new ArrayList<>(currentPath);
            }
            return;
        }

        // --- UP ---
        if (r - 1 >= 0 && r - 1 < N && c >= 0 && c < M && !isVisited[r - 1][c] && p.getHp() > 0) {

            isVisited[r - 1][c] = true;

            Room nextRoom = grid[r - 1][c];
            Player copy = new Player(p);
            nextRoom.effect(copy);

            currentPath.add(new PathNode(r - 1, c, copy.getHp()));

            Backtrack(r - 1, c, copy, new ArrayList<>(currentPath));

            isVisited[r - 1][c] = false;
            currentPath.remove(currentPath.size() - 1);
        }

        // --- RIGHT ---
        if (r >= 0 && r < N && c + 1 >= 0 && c + 1 < M && !isVisited[r][c + 1] && p.getHp() > 0) {

            isVisited[r][c + 1] = true;

            Room nextRoom = grid[r][c + 1];
            Player copy = new Player(p);
            nextRoom.effect(copy);

            currentPath.add(new PathNode(r, c + 1, copy.getHp()));

            Backtrack(r, c + 1, copy, new ArrayList<>(currentPath));

            isVisited[r][c + 1] = false;
            currentPath.remove(currentPath.size() - 1);
        }

        // --- DOWN ---
        if (r + 1 >= 0 && r + 1 < N && c >= 0 && c < M &&  !isVisited[r + 1][c] && p.getHp() > 0) {

            isVisited[r + 1][c] = true;

            Room nextRoom = grid[r + 1][c];
            Player copy = new Player(p);
            nextRoom.effect(copy);

            currentPath.add(new PathNode(r + 1, c, copy.getHp()));

            Backtrack(r + 1, c, copy, new ArrayList<>(currentPath));

            isVisited[r + 1][c] = false;
            currentPath.remove(currentPath.size() - 1);
        }

        // --- LEFT ---
        if (r >= 0 && r < N && c - 1 >= 0 && c - 1 < M &&  !isVisited[r][c - 1] && p.getHp() > 0) {

            isVisited[r][c - 1] = true;

            Room nextRoom = grid[r][c - 1];
            Player copy = new Player(p);
            nextRoom.effect(copy);

            currentPath.add(new PathNode(r, c - 1, copy.getHp()));

            Backtrack(r, c - 1, copy, new ArrayList<>(currentPath));

            isVisited[r][c - 1] = false;
            currentPath.remove(currentPath.size() - 1);
        }
    }
}
