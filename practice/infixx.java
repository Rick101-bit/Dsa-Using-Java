import java.util.Scanner;
import java.util.Stack;

public class infixx {
    static int evaluation( String s){
        Stack<Integer> val = new Stack<>();
        Stack<Character> op =new Stack<>();
        for(int i =0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            int ascii =(int)ch;
            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else if (op.size() == 0) {
                op.push(ch);
                
            }
            else{
                if(ch=='+'|| ch=='-'){
                    int v2 =val.pop();
                    int v1 =val.pop();
                    if (op.peek() =='+') {
                        val.push(v1 +v2);
                        
                    }
                    if(op.peek() =='-'){
                        val.push(v1-v2);
                    }
                    if(op.peek()=='*'){
                        val.push(v1*v2);
                    }
                    if(op.peek() =='/'){
                        val.push(v1/v2);
                    }
                    op.pop();
                    op.push(ch);
                }
                if (ch =='*' || ch =='/') {
                    if(op.peek() =='*'||op.peek()=='/'){
                        int v2 =val.pop();
                        int v1 =val.pop();
                        if(op.peek() =='*'){
                            val.push(v1*v2);
                        }
                        if(op.peek() =='/'){
                            val.push(v1/v2);
                        }
                        op.pop();
                        op.push(ch);
                    }
                    else{
                        op.push(ch);
                    }
                    
                }

            }

        }
        while(val.size()>1){
            int v2 = val.pop();
            int v1 = val.pop();
            if(op.peek() =='+'){
                val.push(v1+v2);

            }
            if(op.peek() =='-'){
                val.push(v1-v2);
            }
            if(op.peek() =='*'){
                val.push(v1 *v2);
            }
            if(op.peek() =='/'){
                val.push(v1/v2);
            }
            op.pop();
        }
        int result = val.peek();
        return result;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the infix expresssion");
        String s =input.nextLine();
        System.out.println("the expression is ");
        System.out.println(s);
        System.out.println("the result of this expression is ");
        int result =evaluation(s);
        System.out.println(result);
    }
    
}
