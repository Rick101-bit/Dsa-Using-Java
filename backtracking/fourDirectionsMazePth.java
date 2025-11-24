import java.util.Scanner;

public class fourDirectionsMazePth {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the  starting row ");
        int sr =input.nextInt();
        System.out.println("enter the starting column ");
        int sc =input.nextInt();
        System.out.println("enter the  ending row ");
        int er = input.nextInt();
        System.out.println("enter the ending column");
        int ec =input.nextInt();
        boolean[][] visited =new boolean[er][ec];
        String s ="";
        findPath(sr-1,sc-1,er-1,ec-1,s,visited);

    }

    private static void findPath(int sr, int sc, int er, int ec, String s, boolean[][] visited) {
        if(sr<0 || sc<0){
            return;
        }
        if (sr>er || sc>ec) {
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
        findPath(sr+1, sc, er, ec, s+"D", visited);
        // go roight 
        findPath(sr, sc+1, er, ec, s+"R", visited);
        //go left 
        findPath(sr, sc-1, er, ec, s+"L", visited);
        //go up
        findPath(sr-1, sc, er, ec, s+"U", visited);
        visited[sr][sc] = false;


        
    }

    
}
