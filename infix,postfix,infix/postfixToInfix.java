import java.util.Scanner;
//953+4*6/-
import java.util.Stack;

public class postfixToInfix {
    static void postfixtoinfix(String postfix){
        Stack<String> val =new Stack<>();
        int len =postfix.length();
        for(int i =0;i<len;i++){
            char ch =postfix.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else{
                String val2 =val.pop();
                String val1 =val.pop();
                String t ="("+val1+ch+val2+")";
                val.push(t);
            }
        }
        System.out.println("the infix expresssion is "+val.peek());
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the postfix expression");
        String exp = input.nextLine();
        postfixtoinfix(exp);


        
        
    }
    
}
