import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class listUnweighted {
    List<List<Integer>> adjlist;
    listUnweighted(int node){
       adjlist = new ArrayList<>();
        for(int i =0;i<node;i++){
            adjlist.add(new ArrayList<>());
        }

    }
    List<List<Integer>> addEdgesToList(int[][] edges, boolean isdirected){
        for(int[] edge :edges){
            int u =edge[0];
            int v =edge[1];
            if(isdirected){
                adjlist.get(u).add(v);
            }
            else{
                adjlist.get(u).add(v);
                adjlist.get(v).add(u);
            }
        }
        return adjlist;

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
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of node");
        int node = input.nextInt();
        int[][] edges ={{0,1},{0,2},{1,3},{2,3}};
        listUnweighted g =new listUnweighted(node);
        List<List<Integer>> adjList = g.addEdgesToList(edges, false);
        g.printList(adjList);
    }
    
}
