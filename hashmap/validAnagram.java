import java.util.HashMap;
import java.util.Scanner;

public class validAnagram {
    public static HashMap<Character,Integer> createHashMap(String str){
        HashMap<Character, Integer> mp = new HashMap<>();
        for(int i =0;i<str.length();i++){
            char ch =str.charAt(i);
            if(!mp.containsKey(ch)){
                mp.put(ch, 1);
            }
            else{
                mp.put(ch,mp.get(ch)+1);
            }
        }
        return mp;

    }
    public static  boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> mp1 = createHashMap(s);
        HashMap<Character, Integer> mp2 = createHashMap(t);
        return mp1.equals(mp2);

    } 
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("enter the first string");
        String s =input.nextLine();
        System.out.println("enter the second string");
        String t =input.nextLine();
        boolean result =isAnagram(s, t);
        if(result == true){
            System.out.println("both string is anagram");
        }
        else{
            System.out.println("both string are not anagram");
        }
    
        
    }
    
}
