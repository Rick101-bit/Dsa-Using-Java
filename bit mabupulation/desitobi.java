import java.util.Scanner;

public class desitobi{
    String reverse(String str){
        int len =str.length();
        String res ="";
        for(int i = len -1;i>=0;i--){
            res +=str.charAt(i);
        }
        return res;

    }
    String DecimalToBMinary(int numbmer){
        String res ="";
        while(numbmer > 0){
            if (numbmer %2 == 1)res +='1';
            else{
                res+='0';
            }
            numbmer =numbmer/2; 
        }
        System.out.println(res);
        return reverse(res);
        
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the  decimal number ");
        int number  =input.nextInt();
        desitobi obj =new desitobi();
        String str=obj.DecimalToBMinary(number);
        System.out.println(str);
    }
}