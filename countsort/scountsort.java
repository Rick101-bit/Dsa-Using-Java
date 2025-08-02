import java.util.Scanner;

public class scountsort {
    static int[] inputArray(Scanner input){
        System.out.println("enter the size of the array ");
        int size =input.nextInt();
        int[] array = new int[size];
        System.out.println("enter the each element of the array ");
        for(int i =0;i<array.length;i++){
            array[i]=input.nextInt();
        }
        return array;
    }
    static void displayr(int[] array){
        for(int i = 0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
    static int findMax(int[] array){
        int max =Integer.MIN_VALUE;
        for(int i =0;i<array.length;i++){
            if(array[i]>max){
                max =array[i];
            }
        }
        return max;
    }
    static void countSort(int[] array){
        int max =findMax(array);
        int[] count =new int[max+1];
        //create the count array and put element in it 
        for(int i =0;i<array.length;i++){
            count[array[i]]++;
        }
        //make it prefixSum  and add it
        for(int i =1;i<count.length;i++){
            count[i] +=count[i-1];

        }
        int[] output =new int[array.length];
        int n =array.length;
        for(int i =n-1;i>=0;i--){
            int idx =count[array[i]]-1;
            output[idx] =array[i];
            count[array[i]]--;

        }
        for(int i =0;i<output.length;i++){
            System.out.print(output[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int[] array =inputArray(input);
        System.out.println("befor sorting the array is ");
        displayr(array);
        countSort(array);
        
    }
    
}
