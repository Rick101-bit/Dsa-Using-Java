import java.util.Scanner;
 
public class binarySearch {

    static Scanner input =new Scanner(System.in);
    static int[] inputArray(){
        
        System.out.println("enter the size of the array ");
        int n =input.nextInt();
        int[] array =new int[n];
        System.out.println("enter the element of the array in sorted way in increment order");
        for(int i =0;i<array.length;i++){
            array[i] =input.nextInt();
        }
        return array;
    }
    static void displayr(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]);
        }
    }
    static boolean binarysearch(int[] array,int target){
        int n =array.length;
        int st =0;
        int end =n -1;
        while(st<=end){
            int mid =(st+end)/2;
            if(target == array[mid]){
                return true;

            }
            else if(target<array[mid]){
                end =mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return false;
        
    }
    public static void main(String[] args) {
        int[] array =inputArray();
        System.out.println("the array is ");
        displayr(array);
        System.out.println("enter the element that you want to check ");
        int target =input.nextInt();
        boolean result =binarysearch(array,target);
        if(result){
            System.out.println("the element is present in the array");
        }
        else{
            System.out.println("the element is not present in the array");
        }
        
    }
    
}
