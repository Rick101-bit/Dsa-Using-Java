import java.util.Scanner;
import java.util.Stack;

public class previousgreater {
    static int[] previousgreaterr(int[] array){
        int n =array.length;
        int[] res =new int[n];
        Stack<Integer> st =new Stack<>();
        res[0]=-1;
        st.push(array[0]);
        for(int i =1;i<n;i++){
            while(st.size()>0 && st.peek()<array[i]){

                st.pop();
            }
            if(st.size()==0){
                res[i]=-1;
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
        Scanner input =new Scanner(System.in);
        System.out.println("entee the size of the array");
        int n =input.nextInt();
        int[] array = new int[n];
        System.out.println("now this is the time for entering the element of the array");
        for(int i =0;i<array.length;i++){
            int ele =input.nextInt();
            array[i] = ele;
        }
        System.out.println("the array is");
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        int[] res =previousgreaterr(array);
        System.out.println("this is the array of the previus greater array ");
        for(int i =0;i<res.length;i++){
            System.out.println(res[i]);
        }
        
    }
    
}
