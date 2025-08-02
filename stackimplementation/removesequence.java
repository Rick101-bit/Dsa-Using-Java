import java.util.Scanner;
class mystack  {
    private int[] st;
    private int top;
    private int capacity;
    mystack(int size){
        capacity = size;
        st =new int[capacity];
        top=-1;
   
    }
    void push(int ele){
        if(top == capacity-1){
            System.out.println("the stack is overflow");
            return;

        }
        else{
            st[++top]=ele;
        }
    }
    int pop(){
        if(top == -1){
            System.out.println("the stack is in underflow ");
            return -1;
        }
        else{
            return st[top--];
        }

    }
    void display(){
        if(top ==-1){
            System.out.println("ther is no element in the stack");
            return;
        }
        else{
            System.out.println();
            for(int i =0;i<=top;i++){
                System.out.println(st[i]);

            }
        }
    }
    

    
}
public class removesequence {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the stack");
        int size =input.nextInt();
        mystack stk =new mystack(size);
        System.out.println("now this is the time for entering elements in the stack");
        for(int i  =0;i<size;i++){
            int n =input.nextInt();
            stk.push(n);
        }
        stk.display();



        
    }
    
}
