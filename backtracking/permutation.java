import java.util.ArrayList;
import java.util.List;

public class permutation {
    public static void main(String[] args) {
        String s = "ABC";
        String t ="";
        List<String> l =new ArrayList<>();
        printPermutation(s,t,l);
        for(String p :l){
            System.out.println(p);

        }
    }

    private static void printPermutation(String s, String t,List<String> l) {
        if(s.equals("")){
            l.add(t);
            return;
        }
        for(int i =0;i<s.length();i++){
            char ch =s.charAt(i);
            String left =s.substring(0,i);
            String right =s.substring(i+1);
            String rem =left+right;
         
            printPermutation(rem, t+ch,l);
        }
     
     
    }
    
}
