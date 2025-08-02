import java.util.Scanner;
import java.util.Stack;

public class nextgreatereff {
    public static int[] nextgreaterr(int[] array){
        int[] res= new int[array.length];
        int n =array.length;
        Stack<Integer> st =new Stack<>();
        res[n-1] = -1;
        st.push(array[n-1]);
        for(int i =n-2;i>=0;i--){
            while(st.size()>0 && st.peek()<array[i] ){
                st.pop();
            }
            if(st.size()==0){
                res[i] =-1;
            }
            else{
                res[i]=st.peek();
            }
            st.push(array[i]);
        }

     return res;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int n =input.nextInt();
        int[] array =new int[n];
        System.out.println("now this iss the time for the ");
        for(int i = 0;i<array.length;i++){
            int ele =input.nextInt();
            array[i]=ele;
        }
        int[] greater = nextgreaterr(array);
        System.out.println("now the array is ");
        for(int i =0;i<greater.length;i++){
            System.out.println(greater[i]);
        }
        
    }
    
}
