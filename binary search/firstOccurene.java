import java.util.Scanner;

public class firstOccurene {
    static Scanner input =new Scanner(System.in);
    static int[] inputArray(){
        System.out.println("enter the size of the array");
        int n =input.nextInt();
        int[] array =new int[n];
        System.out.println("enter the each element of the array");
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
    static int firstoccurence(int[] array,int ele){
        int n =array.length;
        int st =0;
        int end =n-1;
        int fo =-1;
        while(st<=end){
            int mid =st+(end-st)/2;
            if(ele == array[mid]){
                fo =mid;
                end = mid -1;
            }
            else if(ele<array[mid]){
                end =mid -1;
            }
            else{
                st =mid+1;
            }

        }
        return fo;
    }
    public static void main(String[] args) {
        int[] array =inputArray();
        System.out.println("the array is ");
        System.out.println();
        displayr(array);
        System.out.println("enter the element that you want to find out");
        int ele =input.nextInt();
        int idx =firstoccurence(array,ele);
        System.out.println("the element ois present at "+idx+" index");

    }
    
}
