import java.util.Scanner;

public class optiBubble {
    static void optimizeBubbleSort(int [] array,int n){
        for(int i =0;i<n-1;i++){
            boolean flag =false;// take that no swapping is to be happend
            for(int j =0;j<n-1-i;j++){
                if(array[j]>array[j+1]){
                    int temp =array[j];
                    array[j] =array[j+1];
                    array[j+1] =temp;
                    flag =true;
                }

            }
            if (flag == false) {
                return;
                
            }
        }
        System.out.println();
        System.out.println("the sorted array is ");
        for(int i =0;i<n;i++){
            System.out.print(array[i]+" ");
        }

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the array ");
        int len =input.nextInt();
        int[] array = new int[len];
        System.out.println("enter the each element of the array ");
        for(int i =0;i<len;i++){
            array[i] =input.nextInt();

        }
        System.out.println("the array is ");
        for(int i =0;i<len;i++){
            System.out.print(array[i]+" ");
        }
        optimizeBubbleSort(array,len);


        
    }
    
}
