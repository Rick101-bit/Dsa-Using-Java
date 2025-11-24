import java.util.Scanner;

public class palindrome {
    static void checkPalindrome(int n){
        if(n<0){
            System.out.println("this number is not a palindrome");
            return;
        }
        int x =n;
        int rev =0;
        while (n!= 0) {
            int digit = n %10;
            rev = rev *10 +digit;
            n/=10;
            
        }
        if(rev == x ){
            System.out.println("the number is palindrome ");
        }
        else{
            System.out.println("the number is not palindrome ");
        }

    }

   @SuppressWarnings("resources")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number ");
        int n =input.nextInt();
        checkPalindrome(n);
    }
}