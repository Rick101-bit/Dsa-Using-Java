import java.util.Scanner;

 public class Graph{
    int adjMatrix[][];
     Graph(int node){
        adjMatrix =new int[node][node];
     }
      int[][] addEdges(int[][] edges,boolean isdirected){
        for(int[] edge:edges){
            int u =edge[0];
            int v =edge[1];
            if(isdirected){
                adjMatrix[u][v]=1;
            }
            else{
                 adjMatrix[u][v]=1;
                  adjMatrix[v][u]=1;
            }

        }
        return adjMatrix;

     }
     void printedges(int [][] edges){
        System.out.println("the edges of the array is ");
        for(int i =0;i<edges.length;i++){
            for(int j =0;j<edges[i].length;j++){
                System.out.print(edges[i][j]+" ");
            }
            System.out.println();
        }
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
      
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of nodes");
        int node =input.nextInt();
           Graph g =new Graph(node);
        int[][] edges ={{0,1},{2,1},{3,2}};
        g.printedges(edges);
        System.out.println();
        System.out.println("enter that your greaph is directed or not , if yes write true oif not put false");
        boolean isdirected = input.nextBoolean();
       
        int[][] adjMatrix = g.addEdges(edges, isdirected);
        System.out.println("the adjencecy matreix is ");
        g.printedges(adjMatrix);

       
        
    }
}