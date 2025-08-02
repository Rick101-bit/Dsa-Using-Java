import java.util.Scanner;
import java.util.Stack;
//-9/*+5346

public class prefixToInfix {
    static void prefixtoinfix(String prefix){
        Stack<String> val =new Stack<>();
        int len =prefix.length();
        for(int i =len -1;i>=0;i--){
            char ch = prefix.charAt(i);
            int ascii =(int)ch;
            if(ascii >=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else{
                String val1 = val.pop();
                String val2 = val.pop();
                String t ="("+val1+ch+val2+")";
                val.push(t);
            }
            System.out.println("the infix expression is "+val.peek());
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the prefix expression ");
        String exp =input.nextLine();
        prefixtoinfix(exp);
    }
    
}
