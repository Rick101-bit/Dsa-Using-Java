import java.util.Scanner;
import java.util.Stack;

public class removesubsequence {
    public static int[] removesubsequencee(int[] array){
        Stack<Integer> st =new Stack<>();
        for(int i =0;i<=array.length-1;i++){
            if(st.size() == 0 || array[i] != st.peek()){
                st.push(array[i]);
            }
            else{
                if(i== array.length -1||array[i] != array[i+1]){
                    st.pop();
                }

            }

        }
        int[] res =new int[st.size()];
        int idx =st.size() -1;
       while(!st.isEmpty()){
        res[idx--] =st.pop();
       }
        return res;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size =input.nextInt();
        int[] array = new int[size];
        System.out.println("now this is the time for entering the element of the array");
        for(int i =0;i<=size-1;i++){
            int ele =input.nextInt();
            array[i] =ele;
        }
        System.out.println("the array is ");
        for(int i =0;i<=size-1;i++){
            System.out.println(array[i]);
        }
        int[] ress =removesubsequencee(array);
      
        for(int i =0;i<ress.length;i++){
            System.out.println(ress[i]);
        }
        

        
    }
    
}
