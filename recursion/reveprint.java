import java.util.Scanner;

public class reveprint {
    static void printrev(int range){
        if(range ==1){
            System.out.println(1);
            return;
        }
        System.out.println(range);
        printrev(range -1);

    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the range ");
        int range =input.nextInt();
        printrev(range);
    }
    
}
