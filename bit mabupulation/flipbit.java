import java.util.Scanner;

public class flipbit {
    static int countFlip(int start, int goal){
        int ans =start ^goal;
        int count =0;
        for(int i =0;i<32;i++){
            if((ans & (1<<i)) != 0){
                count +=1;

            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the  start node");
        int start =input.nextInt();
        System.out.println("enter the goal numbmer");
        int goal =input.nextInt();
        int count =countFlip(start, goal);
        System.out.println("the toatl number of numbmer to be filled is "+ count);
    }
    
}
