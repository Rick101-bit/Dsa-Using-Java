import java.util.Scanner;
import java.util.Stack;
//-9/*+5346

public class prefixToPosfix {
    static String prefixtopostfix(String prefix){
        Stack<String>val = new Stack<>();
        int n =prefix.length();
        for(int i =n-1;i>=0;i--){
            char ch =prefix.charAt(i);
            int ascii =(int)ch;
            if(ascii >=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else{
                    String val1 =val.pop();
                    String val2 =val.pop();
                    String t =val1+val2+ch;
                    val.push(t);
            }

        }
        return val.peek();

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the prefix expression");
        String exp =input.nextLine();
        String postfix =prefixtopostfix(exp);
        System.out.println("the postfix expression is "+postfix);

        
    }
    
}
