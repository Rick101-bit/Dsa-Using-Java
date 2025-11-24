import java.util.Scanner;

public class bitcount {
    static int Bitcount(int num){
            int c =0;
        for(int n =0;n<=num;n++){
            int i =n;
            while(i>0){
                i =i & i-1;
                c++;
            }
        }
        return c;
    }

     public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the range , that you want to check");
        int num =input.nextInt();
        int bitNumber = Bitcount(num);
        System.out.println("the number of the bit that contain 1 is"+ bitNumber);
     }
}