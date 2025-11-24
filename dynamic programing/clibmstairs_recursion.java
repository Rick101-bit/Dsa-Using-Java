import java.util.Scanner;

public class clibmstairs_recursion {
    static int climbstair(int n){
        if(n<=2){
            return n;
        }
        return climbstair(n-1)+climbstair(n-2);
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the clim step");
        int n =input.nextInt();
        int way =climbstair(n);
        System.out.println("the number of way , you can climb the stair"+way);

    }
    
}
