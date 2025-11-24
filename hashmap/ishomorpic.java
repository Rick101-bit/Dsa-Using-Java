import java.util.HashMap;
import java.util.Scanner;

public class ishomorpic {
    public static boolean isIshomorpic(String s, String t) {
        HashMap<Character, Character> mp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char sch = s.charAt(i);
            char tch = t.charAt(i);
            if (mp.containsKey(sch)) {
                if (mp.get(sch) != tch) {
                    return false;
                }
            } else if (mp.containsValue(tch)) {
                return false;

            } else {
                mp.put(sch, tch);
            }
        }
        return true;

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first string");
        String s = input.nextLine();
        System.out.println("enter the 2nd string");
        String t = input.nextLine();
        boolean result = isIshomorpic(s, t);
        if (result) {
            System.out.println("yes both are ishomprphic ");
        } else {
            System.out.println("both are not ishomorphic");
        }

    }

}
