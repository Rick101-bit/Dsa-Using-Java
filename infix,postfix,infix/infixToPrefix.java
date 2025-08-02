import java.util.Scanner;
import java.util.Stack;

public class infixToPrefix {
    static void infixtoprefix(String infix){
        Stack<String> val =new Stack<>();
        Stack<Character> op =new Stack<>();
        for(int i =0;i<infix.length();i++){
            char ch =infix.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48 && ascii<=57){
                String S =""+ch;
                val.push(S);
            }
            else if (op.size() == 0 || ch =='(' || op.peek()=='(') {
                op.push(ch);
                
            }
            else if(ch ==')'){
                while(op.peek() !='('){
                    String val1 =val.pop();
                    String val2 =val.pop();
                    char o =op.pop();
                    String t =o+val1+val2;
                    val.push(t);

                }
                op.pop();


            }
            else{
                if(ch =='+' || ch=='-'){
                    String val2 =val.pop();
                    String val1 =val.pop();
                    char o =op.pop();
                    String t =o+val1+val2;
                    val.push(t);
                    op.push(ch);

                }
                if(ch =='*' || ch =='/'){
                    if(op.peek() =='*'||op.peek() =='/'){
                     String val2 =val.pop();
                    String val1 =val.pop();
                    char o =op.pop();
                    String t =o+val1+val2;
                    val.push(t);
                    op.push(ch);
                       }   }

            }
        }
        while(val.size()>1){
            String val2 =val.pop();
            String val1 =val.pop();
            char o =op.pop();
            String t =o+val1+val2;
            val.push(t);
        }
        System.out.println(val.peek());
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the infix expression");
        String exp =input.nextLine();
        infixtoprefix(exp);



        
    }
    
}
