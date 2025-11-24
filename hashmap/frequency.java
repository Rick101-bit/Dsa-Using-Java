import java.util.HashMap;
import java.util.Scanner;

public class frequency {
    public static int[] inputArray(){
            Scanner input =new Scanner(System.in);
            System.out.println("enter the size of the array");
            int n = input.nextInt();
            int[] array =new int[n];
            System.out.println("enter the each element of the array");
            for(int i=0;i<array.length;i++){
                array[i] =input.nextInt();
            }
            return array;
            
    }
    static void displayr(int[] array){
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
    static int frequentEle(int[] array){
     HashMap<Integer,Integer> obj =new HashMap<>();
     for(int i =0;i<array.length;i++){
        if(!obj.containsKey(array[i])){
            obj.put(array[i], 1);
        }
        else{
            obj.put(array[i], obj.get(array[i])+1);
        }
     }
     int max =0;
     int keyele =-1;
     for(var key:obj.entrySet()){
        if(key.getValue()>max){
            max =key.getValue();
            keyele =key.getKey();
        }

     }
     return keyele;



    }
    public static void main(String[] args) {
        int[] array = inputArray();
        System.out.println("you have enter this arrray");
        displayr(array);
        int key =frequentEle(array);
        System.out.println("this has most frequency "+key);

    }
    
}
