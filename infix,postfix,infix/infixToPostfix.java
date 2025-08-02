import java.util.Scanner;
import java.util.Stack;

public class infixToPostfix {
    //4+5*(5+7)*3
    static void infixtopostfix(String infix){
        Stack<String> val =new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i =0;i<infix.length();i++){
            char ch =infix.charAt(i);
            int ascii =(int)ch;
            if(ascii >=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else if (op.size()==0 || ch =='('|| op.peek() =='(') {
                op.push(ch);
                
            }
            else if (ch ==')') {
                while (op.peek()!= '(') {
                    String val2 =val.pop();
                    String val1 =val.pop();
                    char s =op.pop();
                    String t =val1+val2+s;
                    val.push(t);
                }
                op.pop();//'(' is removed
                
            }
            else{
                if(ch =='+' || ch =='-'){
                    String val2 =val.pop();
                    String val1 =val.pop();
                    char o =op.pop();
                    String s =val1+val2+o;
                    val.push(s);
                    op.push(ch);
                    
                    
                }
                if(ch =='*'|| ch =='/'){
                    if(op.peek() =='*'|| op.peek() =='/'){
                        String val2 =val.pop();
                        String val1 =val.pop();
                        char o =op.pop();
                        String s =val1+val2+0;
                        val.push(s);
                        op.push(ch);
                    }
                    else{
                        op.push(ch);
                    }
                }

            }
           
        }
         while (val.size() >1) {
                String val2 =val.pop();
                String val1 = val.pop();
                char o =op.pop();
                String t =val1+val2+o;
                val.push(t);
                
            }
            System.out.println(val.peek());

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the expression ");
        String exp = input.nextLine();
        System.out.println("the infix expression is "+exp);
        infixtopostfix(exp);

    }
    
}
