import java.util.Scanner;

public class weightedGraph {
    int[][] adjMatrix ;
    weightedGraph(int node){
        adjMatrix =new int[node][node];
    }
    int[][] addEdges(int[][] edges, boolean type){
        for(int[] edge :edges){
            int u =edge[0];
            int v =edge[1];
            int w =edge[2];
            if(type){
                adjMatrix[u][v] =w;
            }
            else{
                adjMatrix[u][v] =w;
                adjMatrix[v][u] =w;
            }
        }
        return adjMatrix;
    }
    void printArray(int[][] matrix){
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
        }
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the nuimbmer of nodes");
        int node =input.nextInt();
        int[][] edges ={{0,1,10},{1,2,23},{1,3,34},{2,3,21}};
        weightedGraph g =new weightedGraph(node);
        System.out.println("enter that is your graph is directed or not if yes write true , idf not  write false");
        boolean type = input.nextBoolean();
         int[][] adjMatrix =g.addEdges(edges, type);
         g.printArray(adjMatrix);

    }
}
