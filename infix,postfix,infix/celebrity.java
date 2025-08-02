import java.util.Scanner;

public class celebrity {
    static int celebrityProblem(int[][] array){
        int n = array.length;
        for(int i =0;i<n;i++){
            boolean iscelebrity =true;
            for(int j =0;j<n;j++){
                if(i ==j)continue;
                if(array[i][j] == 1 || array[j][i] ==0){
                    iscelebrity =false;
                    break;
                }
            }
            if(iscelebrity == true){
                return i;
            }
        }
     
        return -1;
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the matrix");
        int n =input.nextInt();
        int [][] array =new int[n][n];
        System.out.println("enter the matrix");
        for(int i =0;i<n;i++){
            for(int j =0;j<n;j++){
                int ele =input.nextInt();
                array[i][j] =ele;

            }
        } 
        System.out.println("the array is ");
        for(int i =0;i<n;i++){
            for(int j =0;j<n;j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        } 
         int celeb = celebrityProblem(array);  
         if(celeb ==-1){
            System.out.println("no celebrity is found ");
         } 
         else{
            System.out.println("the index of the celebrity is "+celeb);
         }   
    }
    
}
