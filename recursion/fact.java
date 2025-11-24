import java.util.Scanner;

public class fact {
    static int factorial(int num){
        if(num ==1){
            return num;
        }
        return num*factorial(num-1);

    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number thaat you want to find out factorial");
        int num =input.nextInt();
        System.out.println("the factorial of number is "+ factorial(num));
    }
    
}
