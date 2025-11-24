import java.util.Scanner;

public class bitodeci {
    static int BinaryToDecimal(String str){
        int res =0; int p2 =1;
        for(int i =str.length()-1;i>=0;i--){
            char ch =str.charAt(i);
            res +=p2;
            p2 *=2;

        }
        return res;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the bminary numbmer ");
        String str =input.nextLine();
        int number =BinaryToDecimal(str);
        System.out.println("the numbmer is "+number);
    }
    
}
