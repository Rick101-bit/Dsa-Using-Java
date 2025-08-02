//write a program to check  if we can partition into two subarray with equal sum . mainly chgeck it that prefix sum of a part of the array is equal to the wsuffix sum of the rest array 

public class split {
    public static int totalsum(int[] array){
        int totalsum = 0;
        for(int i =0;i<array.length;i++){
            totalsum +=array[i];
        }
        return totalsum;
    }
    public static boolean possibleDvision(int[] array ){
        int totalSum = totalsum(array);
        int prefix =0;
        for(int i =0;i<array.length;i++){
            prefix +=array[i];
            int suffixSum = totalSum -prefix;
            if(prefix ==suffixSum){
                return true;
            }
            
        }
        return false;

    }
    public static void main(String[] args) {
        arrayinputprint obj =new arrayinputprint();
        int[] array = obj.arrayinput();
        obj.printArray(array);
        boolean  possible = possibleDvision(array);
        System.out.println("the posssiblity of  equal division of array "+possible);


    }
    
}
