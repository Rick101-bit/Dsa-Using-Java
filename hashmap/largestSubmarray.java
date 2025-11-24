import java.util.HashMap;

public class largestSubmarray {
    static int zeroSumLargestSubArray(int[] array){
         HashMap<Integer, Integer> mp =new HashMap<>();
        int prefixsum =0;int maxlen =0;
        mp.put(0, -1);
        for(int i =0;i<array.length;i++){
            prefixsum +=array[i];
            if(mp.containsKey(prefixsum)){
                maxlen = Math.max(maxlen,i - mp.get(prefixsum));
            }
            else{
                mp.put(prefixsum, i);
            }


        }
        return maxlen;
    }
    public static void main(String[] args) {
        int[] arrray =twoSum.inputArray();
        twoSum.displayr(arrray);
        int len =zeroSumLargestSubArray(arrray);
        System.out.println("the length of the sub array is"+len);
    }
    
}
