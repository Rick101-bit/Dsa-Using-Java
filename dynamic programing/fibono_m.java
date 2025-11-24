import java.util.Arrays;
import java.util.Scanner;

public class fibono_m{
    static int fibono(int n){
        int[] dp =new int[n+1];
        Arrays.fill(dp, -1);
        return recur(n,dp);
    }
    static int recur(int n,int[] dp){
        if(n<=1){
            dp[n] =n;
            return dp[n];
        }
        if(dp[n]!= -1){
            return dp[n];
        }
        else{
            dp[n]=recur(n-1, dp)+recur(n-2, dp);
        }
        return dp[n];
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" enter the number that you want to check");
        int n =input.nextInt();
        int num =fibono( n);
        System.out.println("the fibono number of  this number is "+num);

    }
}