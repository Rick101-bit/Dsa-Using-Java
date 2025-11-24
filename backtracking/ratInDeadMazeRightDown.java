import java.util.Scanner;

public class ratInDeadMazeRightDown {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int sr =0;
        int sc = 0;
        System.out.println("enter the ending row");
        int er =input.nextInt();
        System.out.println("enter the ending column ");
        int ec =input.nextInt();
        int[][] visited =new int[er][ec];
        System.out.println("enter the elements of array ");
        for(int i =0;i<visited.length;i++){
            for(int j =0;j<visited[i].length;j++){
                visited[i][j] =input.nextInt();
            }
        }
        printPath(sr,sc,er-1,ec-1,"",visited);

    }
    static void printPath(int sr,int sc, int er,int ec,String s, int[][] visited){
        if(sr >er || sc>ec){
            return;
        }
        if(sr ==er && sc == ec){
            System.out.println(s);
            return;
        }
        if(visited[sr][sc] ==0){
            return;
        }
        printPath(sr+1, sc, er, ec, s+"D", visited);
        printPath(sr, sc+1, er, ec, s+"R", visited);

    }
    
}
