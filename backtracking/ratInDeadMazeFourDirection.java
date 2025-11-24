import java.util.Scanner;

public class ratInDeadMazeFourDirection {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int sr = 0;
        int sc =0;
        String s ="";
        System.out.println("enter the rows ");
        int rows =input.nextInt();
        System.out.println("ente the columns ");
        int cols =input.nextInt();
        int [][] maze = new int[rows][cols];
        System.out.println("enter the element of array like 0 and 1 ");
        for(int i =0;i<maze.length;i++){
            for(int j =0;j<maze[i].length;j++){
                maze[i][j] =input.nextInt();
            }
        }
        boolean[][] visited =new boolean[rows][cols];
        printPath(sr,sc,rows-1,cols-1,s,maze,visited);
        
    }
    static void printPath(int sr,int sc,int er, int ec,String s, int[][] maze,boolean[][] visited){
        if(sr>er ||sc>ec){
            return;
        }
        if(sr<0 ||sc<0){
            return;
        }
        
        if(visited[sr][sc] == true){
            return ;
        }
         if(sr == er && sc ==ec){
            System.out.println(s);
            return;

        }
        visited[sr][sc] =true;
         //go down
        printPath(sr+1, sc, er, ec, s+"D",maze, visited);
        // go roight 
        printPath(sr, sc+1, er, ec, s+"R",maze, visited);
        //go left 
        printPath(sr, sc-1, er, ec, s+"L",maze, visited);
        //go up
        printPath(sr-1, sc, er, ec, s+"U",maze, visited);
        visited[sr][sc] = false;

    }
    
}
