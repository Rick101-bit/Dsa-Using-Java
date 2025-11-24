import java.util.Scanner;

public class fibono_using_prev {
    static int fibono(int n){
        if(n<=1){
            return n;
        }
        int prev2 =0;
        int prev1 =1;
        int ans =0;
        for(int state =2;state<=n;state++){
            ans =prev1+prev2;
            prev2 =prev1;
            prev1 =ans;
        }
        return ans;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number , that you want to check ");
        int n =input.nextInt();
        int num =fibono(n);
        System.out.println("the fibono of the number is"+num);
        
    }
    
}
