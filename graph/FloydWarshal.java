import java.util.Arrays;
import java.util.Scanner;

public class FloydWarshal {
    int[][] adjMatrix;
    FloydWarshal(int node){
        adjMatrix =new int[node][node];
        for(int i =0;i<adjMatrix.length;i++){
             Arrays.fill(adjMatrix[i], Integer.MAX_VALUE);
        }    
        for(int i =0;i<node;i++){
            for(int j =0;j<node;j++){
                if(i ==j){
                    adjMatrix[i][j] =0;
                }
            }
        }

    }
    int[][] createAdjMatrix(int[][] edges){
        for(int[] edge: edges){
            int u =edge[0];
            int v =edge[1];
            int w =edge[2];
            adjMatrix[u][v]=w;
        }
        return adjMatrix;
    }
    void printMatrix(int[][] adjMatrix){
        for(int i =0;i<adjMatrix.length;i++){
            for(int j =0;j<adjMatrix[i].length;j++){
                if (adjMatrix[i][j] == Integer.MAX_VALUE) {
                    System.out.print("INF"+" ");
                    
                }
                else{
                    System.out.print(adjMatrix[i][j]+" ");
                }
            }
            System.out.println();
        }
    }
    int[][] floydWarshal(int[][] adjMatrix){
        int n =adjMatrix.length;
        for(int via =0;via<n;via++){
            for(int i =0;i<n;i++){
                for(int j =0;j<n;j++){
                    if (adjMatrix[i][via] != Integer.MAX_VALUE &&
                    adjMatrix[via][j] != Integer.MAX_VALUE){
                        adjMatrix[i][j]= Math.min((adjMatrix[i][j]), (adjMatrix[i][via]+adjMatrix[via][j]));

                    }
                    
                }
            }
        }
        return adjMatrix;
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("enter the number of nodes ");
        int node = input.nextInt();
        FloydWarshal obj =new FloydWarshal(node);
        int edges[][] ={{0,2,2},{0,1,6},{0,3,4},{2,4,1},{2,1,3},{3,1,1},{4,1,1}};
        int[][] adjMatrix =obj.createAdjMatrix(edges);
        System.out.println("the mnatrix is ");
        obj.printMatrix(adjMatrix);
         int [][] result =obj.floydWarshal(adjMatrix);
         System.out.println();
         System.out.println("the final result is ");
         obj.printMatrix(result);
    }
    
}
