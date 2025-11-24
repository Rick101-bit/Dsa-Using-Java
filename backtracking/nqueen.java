import java.util.Scanner;

public class nqueen {
     public static void nqueens(Character[][] board, int row){
        int n =board.length;
        if(row == n){
            for(int i =0;i<board.length;i++){
                for(int j =0;j<n;j++){
                    System.out.print(board[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        for(int j =0;j<n;j++){
            if(isSafe(board,row,j)){
                board[row][j] ='Q';
                nqueens(board, row+1);
                board[row][j] ='X';
            }
        }
     }
     static boolean isSafe(Character[][] board,int row,int col){
        int n =board.length;
        //check row
        for(int j =0;j<n;j++){
            if(board[row][j] =='Q'){
                return false;
            }
        }
        //check column
        for(int i =0;i<n;i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //north east 
        int i =row;
        int j =col;
        while(i>=0 && j<n){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }
        //check south east
         i =row;
         j =col;
        while(i<n && j<n){
            if(board[i][j] == 'Q'){
                return false;
            }
            i++;
            j++;
        }
        //check south west
         i =row;
         j =col;
        while(i<n && j>=0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i++;
            j--;
        }
        //check north west 
         i =row;
         j =col;
        while(i>=0 && j>=0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j--;
        }
        return true;
     }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("ewnter the  number of quuen to be inserted ");
        int n = input.nextInt();
        Character [][] board = new Character[n][n];
        for(int i = 0;i<n;i++){
            for(int j =0;j<n;j++){
                board[i][j] ='X';
            }
        }
        nqueens(board,0); 
        
    }
    
}
