import java.util.Scanner;

public class printPath {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the starting row");
        int sr = input.nextInt();
        System.out.println("enter the starting column ");
        int sc =input.nextInt();
        System.out.println("enter the ending row");
        int er =input.nextInt();
        System.out.println("enter the ending column ");
        int ec =input.nextInt();
        String s ="";
        printpath(sr, sc, er, ec,s);

        
    }

    private static void printpath(int sr, int sc, int er, int ec,String s) {
        if(sr>er || sc> ec){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        printpath(sr+1, sc, er, ec, s+"D");
        printpath(sr, sc+1, er, ec, s+"R");

    }
    
}
