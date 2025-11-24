import java.util.HashMap;

public class twoSumHashbmap {
    static int[] twosum(int[] array, int target){
        HashMap<Integer, Integer> mp =new HashMap<>();
        int[] ans ={-1};
        for(int i =0;i<array.length;i++){
            int partner =target -array[i];
            if(mp.containsKey(partner)){
                 ans =new int[]{i,mp.get(partner)};
                return ans;

            }
            mp.put(array[i],i);
        }
        return ans;
        
    }
    public static void main(String[] args) {
        int[] array={1,2,3,4,5};
        int target =7;
        int[] ans =twosum(array,target);
        twoSum.displayr(ans);
    }
    
}
