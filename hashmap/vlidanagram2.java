import java.util.HashMap;
import java.util.Scanner;

public class vlidanagram2 {
    static HashMap<Character, Integer> createHashMap(String str){
        HashMap<Character, Integer> mp =new HashMap<>();
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if(!mp.containsKey(ch)){
                mp.put(ch, 1);
            }
            else{
                mp.put(ch, mp.get(ch)+1);
            }
        }
        return mp;

    }
    static boolean isAnagram(String s, String t){
        HashMap<Character, Integer> mp =createHashMap(s);
        for(int i =0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!mp.containsKey(ch)){
                return false;
            }
            mp.put(ch, mp.get(ch)-1);
        }
        for(Integer i: mp.values()){
            if(i != 0){
                return false;
            }

        }
        return true;


    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the first string ");
        String s =input.nextLine();
        System.out.println("enter the secomd string");
        String t =input.nextLine();
        boolean result =isAnagram(s, t);
        if(result){
            System.out.println("two string are anagram ");
        }
        else{
            System.out.println("both string are not anagram");
        }
    }
    
}
