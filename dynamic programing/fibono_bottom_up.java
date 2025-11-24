import java.util.Scanner;

public class fibono_bottom_up {
    static int fibono(int n){
        if(n<=1){
            return n;
        }
        int[] dp =new int[n+1];
        dp[0] =0;
        dp[1]=1;
        for(int state =2;state<=n;state++){
            dp[state]=dp[state-1]+dp[state-2];
        }
        return dp[n];

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number that you want to enter ");
        int n =input.nextInt();
        int num =fibono(n);
        System.out.println("the result of the number is "+num);

        
    }
    
}
