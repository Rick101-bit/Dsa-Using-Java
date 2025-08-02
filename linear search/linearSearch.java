import java.util.Scanner;

public class linearSearch {
  static Scanner input =new Scanner(System.in);
    static int[] makeArray(){
        System.out.println("enter the size of the array ");
        int size =input.nextInt();
        int[] array =new int[size];
        System.out.println("ente the element of the at=rray ");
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
        static int linearsearch(int[] array,int target){
            if(array.length==0){
                return -1;
            }
            for(int i =0;i<array.length;i++){
                if(target==array[i]){
                    return i;
                }
            }
            return -1;
        }
    public static void main(String[] args) {
        int[] array =makeArray();
        System.out.println("the araay is ");
        displayr(array);
        System.out.println("enter the target eklement that you want tobm search");
        int target =input.nextInt();
         int idx =linearsearch(array,target);
         if(idx == -1){
            System.out.print("the target element is not found");

         }
         else{
            System.out.println("the array is found at "+ idx + "this position ");
         }
    }
    
}
