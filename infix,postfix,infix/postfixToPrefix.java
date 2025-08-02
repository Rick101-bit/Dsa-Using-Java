import java.util.Scanner;
import java.util.Stack;
//953+4*6/-
public class postfixToPrefix {
    static String postfixtoprefix(String postfix){
        Stack<String> val = new Stack<>();
        for(int i =0;i<postfix.length();i++){
            char ch = postfix.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else{
                String val2 =val.pop();
                String val1 = val.pop();
                String t =ch+val1+val2;
                val.push(t);
            }

        }
        return val.peek();
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the postfix expression");
        String exp =input.nextLine();
        String prefix = postfixtoprefix(exp);
        System.out.println("the prefix expression is "+prefix);
        
    

    }
    
}
