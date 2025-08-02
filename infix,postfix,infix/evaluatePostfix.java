import java.util.Scanner;
import java.util.Stack;

public class evaluatePostfix {
    static void evaluatepostfix(String postfix){
        Stack<Integer> val =new Stack<>();
        for(int i =0;i<postfix.length();i++){
            char ch =postfix.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else{
                int val2 =val.pop();
                int val1 = val.pop();
                if(ch =='+'){
                    val.push(val1+val2);
                }
                else if(ch =='-'){
                    val.push(val1 -val2);
                }
                else if (ch =='*') {
                    val.push(val1*val2);
                    
                }
                else{
                    val.push(val1/val2);
                }
            }
        }
        System.out.println("the answer is "+val.peek());

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the postfix expression ");
        String postfix =input.nextLine();
        System.out.println("the postfix expression is "+postfix);
        evaluatepostfix(postfix);
        
    }
    
}
