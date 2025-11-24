import java.util.Scanner;

public class mazePath{
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the starting row");
        int sr =input.nextInt();
        System.out.println("enter the  starting column ");
        int sc= input.nextInt();
        System.out.println("enter the ensing row");
        int er =input.nextInt();
        System.out.println("enter the ending column ");
        int ec =input.nextInt();
        int count =maze(sr,sc,er,ec);
        System.out.println();
        System.out.println("total ways to reach  the destination "+ count);


    }

    private static int maze(int sr, int sc, int er, int ec) {
       if(sr>er || sc>ec){
        return 0;
       }
       if(sr == er && sr == er){
        return 1;
       }
       int downways =maze(sr +1, sc, er, ec);
       int rightways =maze(sr, sc+1, er, ec);
        int totalways = downways +rightways;
        return totalways;
       
    }

}