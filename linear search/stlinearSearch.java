import java.util.Scanner;

public class stlinearSearch {
    static boolean stLinSearch(String str,char ch){
        if(str.length() == 0){
            return false;
        }
        for(int i =0;i<str.length();i++){
            if(ch ==str.charAt(i)){
                return true;
            }
        }
        return false;
    }
    static boolean Linearsearch(String str,char ch){
        if(str.length()== 0){
            return false;
        }
        for(char cha :str.toCharArray()){
            if(ch == cha){
                return true;
            }
        }
        return false;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the string please ");
        String Str =input.nextLine();
        System.out.println("the string you entered  is ");
        System.out.print(Str);
        System.out.println("enter the charecter that you want to check is");
        char ch = input.next().charAt(0);
        boolean result =stLinSearch(Str,ch);
        if(result == true){
            System.out.println("the charecter is present in this string ");

        }else{
            System.out.println("the charecter is not present in the string");
        }
        
    }
    
}
