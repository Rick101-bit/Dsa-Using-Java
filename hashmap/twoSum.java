//enter an array , andc findc out such popair , that has a summation of a target value

import java.util.Scanner;

public class twoSum {
    static Scanner input =new Scanner(System.in);
    static int[] inputArray(){
        System.out.println("enter the size of the array ");
        int n =input.nextInt();
        int[] array =new int[n];
        System.out.println("enter each elemenyt of the array ");
        for(int i =0;i<array.length;i++){
            array[i]= input.nextInt();
        }
        return array;
    }
    static void displayr(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
    static int[] twosum(int[] array, int target){
        int n =array.length;
        int[] ans ={-1};
        for(int i =0;i<array.length;i++){
            for(int j =i+1;j<n;j++){
                if(array[j] == target -array[i]){
                    ans =new int[]{i,j};
                }
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        int[] array =inputArray();
        System.out.println("the arraybm that you enteredc is ");
        displayr(array);
        System.out.println("enter the target");
        int target = input.nextInt();
        int[] ans =twosum(array,target);
        displayr(ans);

    
    }
}