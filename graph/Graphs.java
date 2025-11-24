import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Graphs {
    int[][] adjMatrix;
    List<List<Integer>> adjList;

    Graphs(int node) {
        adjMatrix = new int[node][node];
        adjList = new ArrayList<>();
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }
    }
    int[][] createAdjMatrix(int[][] edges, int node,boolean type){
        for(int[] edge: edges){
            int u =edge[0];
            int v =edge[1];
            if(type){
                adjMatrix[u][v] =1;
            }
            else{
                adjMatrix[u][v] =1;
                adjMatrix[v][u] =1;
            }
        }
        return adjMatrix;
    }
   void printMatrix(int[][] adjMatrix){
        for(int i =0;i<adjMatrix.length;i++){
            for(int j =0;j<adjMatrix[i].length;j++){
                System.out.print(adjMatrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    List<List<Integer>> createAdjList(int[][] edges,boolean type){
        for(int[] edge:edges){
            int u =edge[0];
            int v =edge[1];
            if(type){
                adjList.get(u).add(v);
            }
            else{
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }


        }
        return adjList;
    }
    void printList(List<List<Integer>> adjList){
         for(int i = 0;i<adjList.size();i++){
            System.out.print(i+" ->");
             System.out.print("[");
            for(int j =0;j<adjList.get(i).size();j++){
               System.out.print(adjList.get(i).get(j) +",");

            }
            System.out.print("]");
            System.out.println();
        }
    }
    void degree(int[][] adjMatrix){
        int n =adjMatrix.length;
        int degree[] =new int[n];
        for(int i =0;i<n;i++){
            for(int j =0;j<adjMatrix[i].length;j++){
                if(adjMatrix[i][j] ==1){
                    degree[i]++;
                }
            }
        }
        for(int i =0;i<n;i++){
            System.out.println(i +"  ->"+" "+degree[i]);
        }
    }
    void degrees(List<List<Integer>> adjList){
        int degree[] = new int[adjList.size()];
         for(int i =0;i<adjList.size();i++){
            for(int j =0;j<adjList.get(i).size();j++){
                degree[i]++;

            }

         }
         for(int i =0;i<degree.length;i++){
            System.out.println("degree"+i+"->"+""+degree[i]);
         }
   }
    @SuppressWarnings("resource")
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number of nodes");
        int node = input.nextInt();
        int[][] edges = { { 0, 2 }, { 0, 1 }, { 1, 3 } };
        System.out.println("is is directedc? if yes enter true otherwise false");
        boolean type = input.nextBoolean();
        Graphs g = new Graphs(node);
        int[][] adjMatrix =g.createAdjMatrix(edges, node, type);
        g.printMatrix(adjMatrix);
        List<List<Integer>> adjList = g.createAdjList(edges,type);
        System.out.println();
        g.printList(adjList);
        System.out.println("the degree of the adjmatrix is ");
        g.degree(adjMatrix);
        System.out.println("the degree of acdjacency list is");
        g.degrees(adjList);

    }

}
