import java.util.Scanner;

public class nextgreater {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the array");
        int n = input.nextInt();
        int[] array =new int[n];
        System.out.println("enter the elements of the array");
        for(int i =0;i<array.length;i++){
            int ele = input.nextInt();
            array[i] =ele;
        }
        System.out.println("the array is");
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        int[] res =new int[array.length];
        for(int i =0;i<array.length;i++){
            res[i]=-1;
            for(int j =i+1;j<array.length;j++){
                if(array[j]>array[i]){
                    res[i] =array[j];
                    break;
                }
            }
            
        }
        System.out.println("now the final array is ");
        for(int i =0;i<res.length;i++){
            System.out.println(res[i]);

        }

    }
    
}
