package climbstair_cost;

import java.util.Scanner;

public class Climbstair_recursion {
    static int climbstair_cost(int n, int[] stair){
        if(n==0 ||n==1){
            return 0;
        }
        int step1 =stair[n-1]+climbstair_cost(n-1, stair);
        int step2 =stair[n-2]+climbstair_cost(n-2, stair);
        return Math.min(step1, step2);
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number of the stair");
        int n =input.nextInt();
        int stair[] =new int[n];
        System.out.println("enter the number of the stairs value");
        for(int i =0;i<n;i++){
            stair[i]= input.nextInt();
        }
        int cost =climbstair_cost(n,stair);
        System.out.println("TH ECOST IS "+  cost);

    }
    
}
