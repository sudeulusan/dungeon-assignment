import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
public class Main {

    public static void Main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input.txt"));
        int N = sc.nextInt();
        int M = sc.nextInt();
        Dungeon D = new Dungeon(N, M);
        int initialHp =sc.nextInt();
        int initialX=sc.nextInt();
        int initialY=sc.nextInt();

        Room[][] grid = new Room[N][M];
        for (int i=0; i<N; i++){
            for (int j=0; j<M; j++){
                String word =sc.next();
                char symbol=word.charAt(0);
                switch(symbol){
                    case 'T':grid[i][j]=new TrapRoom(i,j,symbol);
                        break;
                    case 'M':grid[i][j]=new MonsterRoom(i,j,symbol);
                        break;
                    case 'E':grid[i][j]=new EmptyRoom(i,j,symbol);
                        break;
                    case 'X':grid[i][j]=new ExitRoom(i,j,symbol);
                        break;
                    case 'A':grid[i][j]=new ArtifactRoom(i,j,symbol);
                        break;
                    case 'B':grid[i][j]=new ArtifactRoom(i,j,symbol);
                        break;
                    case 'L':grid[i][j]=new ArtifactRoom(i,j,symbol);
                        break;
                    case 'H':grid[i][j]=new HealRoom(i,j,symbol);
                        break;
                    case 'K': grid[i][j]=new KeyRoom(i, j,symbol);
                        break;
                }
            }
    }
        D.grid = grid;
        Player initialPlayer = new Player(initialX ,initialY ,initialHp,initialHp);
        ArrayList<Dungeon.PathNode> mainPath = new ArrayList<>();
        D.isVisited[initialX][initialY] = true;
        Room startingRoom= grid[initialX] [initialY];
        startingRoom.effect(initialPlayer);
        mainPath.add(new Dungeon.PathNode(initialX, initialY, initialPlayer.getHp()));
        D.Backtrack(initialX,initialY,initialPlayer,mainPath);
        PrintWriter writer = new PrintWriter(new File("output.txt"));


        /// //WİN//
        if (!D.bestPath.isEmpty()){
            writer.println("RESULT: SUCCESS");
            int remainingHealth =D.bestPath.get(D.bestPath.size()-1).hp;
            writer.println("MAX_HEALTH: " + initialHp);
            writer.println("REMAINING_HEALTH: " +remainingHealth);
            int steps =D.bestPath.size()-1;
            writer.println("STEPS: " + steps);
            writer.println("PATH:");

            for (int i = 0; i < D.bestPath.size(); i++){

                writer.print( D.bestPath.get(i));
                if (i<D.bestPath.size()-1){
                    writer.print(" -> ");
                }

            }

        }

        /// /FAİLURE
        else {
            writer.println("RESULT: FAILURE");
            writer.println("MAX_HEALTH: " + initialHp);
            if(!D.keyFound){
                writer.println("REASON: No key found.");

            }
            else{
                writer.println("REASON: Player died before reaching the exit.");
            }

        }
        writer.close();



    }
}