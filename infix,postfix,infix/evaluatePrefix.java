import java.util.Scanner;
import java.util.Stack;
//-9/*+5346

public class evaluatePrefix {
 static int evaluateprefix(String prefix){
    Stack<Integer> val =new Stack<>();
    int len =prefix.length();
    for(int i =len-1 ;i>=0;i--){
        char ch =prefix.charAt(i);
        int ascii =(int)ch;
        if(ascii>=48 && ascii<=57){
            val.push(ascii-48);
        }
       else{
        int val1 =val.pop();
        int val2 =val.pop();
           if (ch =='+') {
            val.push(val1+val2);
            
           }
           else if(ch =='-'){
            val.push(val1-val2);
           }
           else if (ch =='*') {
            val.push(val1*val2);
            
           }
           else{
            val.push(val1/val2);
           }
       }
    }
    return val.pop();

 }
@SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the prefix expression");
        String prefix =input.nextLine();
        System.out.println("the prefix expression is "+prefix);
        int result = evaluateprefix(prefix);
        System.out.println("the result is "+result);
        
    }
    
}
