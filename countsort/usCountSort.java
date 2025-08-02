import java.util.Scanner;

public class usCountSort {
    static int[] inputArray(Scanner input){
        System.out.println("enter the size of the array ");
        int size =input.nextInt();
        System.out.println();
        int[] array =new int[size];
        System.out.println("enter the each element of the array ");
        for(int i =0;i<array.length;i++){
            array[i] =input.nextInt();
        }
        return array;

    }
    static void displayr(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
    static int findMax(int[] array){
        int max =Integer.MIN_VALUE;
        for(int i =0;i<array.length;i++){
            if(array[i]>max){
                max= array[i];
            }
        }
        return max;
    }
    
    static void countsort(int[] array){
        //find maximum element of the array 
       int max = findMax(array);
       int[] countArray =new int[max+1];
       for(int i =0;i<array.length;i++){
        countArray[array[i]]++;
       }
       int k =0;
       for(int i =0;i<countArray.length;i++){
        for(int j=0;j<countArray[i];j++){
            array[k++]=i;
        }
       }
    }
    
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
       int[] array = inputArray(input);
       displayr(array);
       countsort(array);
       System.out.println("array after sorting is ");
       displayr(array);
    }
    
}
