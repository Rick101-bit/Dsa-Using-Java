import java.util.Scanner;

public class degreedirected {
    static void degreeOfDirectedGraph(int[][] edges,int node){
        int[] indegree =new int[node];
        int[] outdegree =new int[node];
        for(int[] edge: edges){
            int from =edge[0];
            int to =edge[1];
            indegree[to]++;
            outdegree[from]++;
        }
        for(int i=0;i<node;i++){
            System.out.print("node"+i+"indegree is"+"->"+indegree[i]+"    ");
            System.out.print("node"+i+"outdegree is"+"->"+outdegree[i]);
            System.out.println();
        }

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number of node");
        int node = input.nextInt();
        int[][] edges ={{0,1},{0,2},{1,2},{2,3},{3,1}};
        degreeOfDirectedGraph(edges,node);

    }
    
}
