import java.util.Scanner;
import java.util.Stack;

public class reverseString {
    static void reversestring(char[] array){
        char[] sarray = new char[array.length];
        Stack<Character> stack = new Stack<>();
        for(char ch :array){
            stack.push(ch);
        }
        int i =0;
        while (!stack.isEmpty()) {
          
            sarray[i++]=stack.pop();   
        }
        for(char ch:sarray){
            System.out.print(ch +" ");
        }

    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println( "enter the sized of string ");
        int size =input.nextInt();
        char[] array = new char[size];
        System.out.println("enter the character of array ");
        for(int i =0;i<array.length;i++){
            array[i] =input.next().charAt(0);
        }
        System.out.println("the character array is ");
        for(char ch :array){
            System.out.print(ch+"");
        }
        System.out.println();
        reversestring(array);
    }
    
}
