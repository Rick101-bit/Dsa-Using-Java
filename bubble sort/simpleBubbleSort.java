import java.util.Scanner;

public class simpleBubbleSort {
    static void bubbleshort(int[] array, int n){
        for(int i =0;i<n-1;i++){
            for(int j =0;j<n-1-i;j++){
                if(array[j]>array[j+1]){
                    int temp;
                    temp =array[j];
                    array[j] =array[j+1];
                    array[j+1] =temp;
                }
            }
        }
        System.out.println();
        System.out.println("now the sorted array is");
        for(int i =0;i<n;i++){
            System.out.print(array[i]+"  ");
        }

    }
    @SuppressWarnings("resource")

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the  nu8mber of digit , what you want to insert  ");
        int len = input.nextInt();
        int[] array = new int[len];
        System.out.println("now this is time to insert the all elements one by one ");
        for(int i= 0; i<len;i++){
            int ele =input.nextInt();
            array[i] =ele;
        }
        System.out.println();
        System.out.println("the array that you are given is ");
        for(int i =0;i<len;i++){
            System.out.print(array[i]+" ");
        }
        bubbleshort(array,len);
    }
}