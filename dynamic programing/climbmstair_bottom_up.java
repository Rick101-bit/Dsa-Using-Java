import java.util.Scanner;

public class climbmstair_bottom_up {
    static int climbstair(int n){
        if(n<=2){
            return n;
        }
        int[] dp =new int[n+1];
        dp[1] =1;
        dp[2] =2;
        for(int step =3;step<=n;step ++){
            dp[step] =dp[step-1]+dp[step-2];
        }
        return dp[n];
        }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the stair");
        int stair =input.nextInt();
        int way =climbstair(stair);
        System.out.println("the way you go to the stair "+way);

    }
    
}
