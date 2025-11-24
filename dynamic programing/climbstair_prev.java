import java.util.Scanner;

public class climbstair_prev {
    static int climbstair(int n){
        if(n<=2){
            return n;
        }
        int prev1 =2,prev2 =1;
        int ans =0;
        for(int state =3;state<=n;state++){
            ans =prev1+prev2;
            prev2 =prev1;
            prev1 =ans;
        }
        return ans; 
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of the stairs");
        int stair =input.nextInt();
        int way =climbstair(stair);
        System.out.println("the way , that you can go tha stair"+way);
    }
    
}
