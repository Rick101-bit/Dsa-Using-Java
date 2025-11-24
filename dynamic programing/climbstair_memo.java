import java.util.Arrays;
import java.util.Scanner;

public class climbstair_memo {
    static int climbstair(int n){
        int[] dp =new int[n+1];
        Arrays.fill(dp, -1);
        return recurr(n,dp);
    }
    static int recurr(int n,int[] dp){
        if(n<=2){
            dp[n] =n;
            return dp[n];
        }
        if(dp[n] != -1){
            return dp[n];
        }
        else{
            dp[n] = recurr(n-1, dp) +recurr(n-2, dp);
        }
        return dp[n];
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of stair");
        int n =input.nextInt();
        int way =climbstair(n);
    }
    
}
