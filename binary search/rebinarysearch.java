public class rebinarysearch {
    static boolean reBinarySearch(int[] array, int target, int st, int end){
        if(st<=end){
            int mid = (st+end)/2;
            if(target ==array[mid]){
                return true;
            }
            else if(target<array[mid]){
                 return reBinarySearch(array, target, st, mid -1);
            }
            else{
               return  reBinarySearch(array, target, mid+1, end);
            }

        }
        return false;
    }
    public static void main(String[] args) {
        int[] array =binarySearch.inputArray();
        binarySearch.displayr(array);
        System.out.println("enter the target of the array");
        int target =binarySearch.input.nextInt();
        boolean result =reBinarySearch(array,target,0,array.length -1);
    if(result == true){
        System.out.println("the element is present in the array");
    }
    else{
        System.out.println("the element is not present in the array");
    }
    }
    
}
