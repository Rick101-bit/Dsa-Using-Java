import java.util.Scanner;

public class printNaural {
    static void printnatural(int n ){
        if(n ==1){
            System.out.println(1);
            return ;
        }
        printnatural(n-1);
        System.out.println(n);
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the range that you want to search ");
        int n =input.nextInt();
        printnatural(n);
    }
    
}
