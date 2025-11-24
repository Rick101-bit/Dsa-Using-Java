import java.util.Scanner;
@SuppressWarnings("resouces")
public class selectionsort {
    static Scanner input =new Scanner(System.in);
    static int[] inputArray(){
        System.out.println("ewnter the array size");
        int n =input.nextInt();
        int[] array = new int[n];
        System.out.println("enter the array element of the array");
        for(int i =0;i<n;i++){
            array[i] =input.nextInt();
        }
        return array;
    }
    static void  printArray(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }

    }
    static int[] selectionSort(int[] array){
        int n =array.length;
        for(int i =0;i<n-1;i++){
            int min_index =i;
            for(int j =i+1;j<n;j++){
                if(array[j]<array[min_index]){
                    min_index =j;
                }
            }
            int temp =array[i];
            array[i] =array[min_index];
            array[min_index] =temp;


        }
        return array;
    }

    public static void main(String[] args) {
        int[] array = inputArray();
        printArray(array);
        array =selectionSort(array);
        System.out.println();
        System.out.println("after the sorting the final array is ");
        printArray(array);


        
    }
    
}
