import java.util.Scanner;

public class bubblesort {
    static void printArray(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+ " ");
        }
    }
    static int[] bubbleSort(int [] array){
        int n =array.length;
        for(int i =0;i<n-1;i++){
            boolean swapped =false;
            int temp;
            for(int j =0;j<n-1-i;j++){
                if(array[j]>array[j+1]){
                    temp =array[j];
                    array[j]=array[j+1];
                    array[j+1] =temp;
                    swapped =true;
                }
            }
            if(swapped =false){
                break;
            }
        }
        return array;
        
    }
    
    @SuppressWarnings("resources")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the length of the array");
        int len =input.nextInt();
        int[] array =new int[len];
        System.out.println("enter the array element ");
        for(int i =0;i<array.length;i++){
            array[i] =input.nextInt();
        }
        System.out.println("before sorting the array is ");
        printArray(array);
         array =bubbleSort(array);
         System.out.println("after the sorting the array is ");
         printArray(array);
        
    }
    
}
