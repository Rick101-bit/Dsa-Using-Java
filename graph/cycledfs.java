import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class cycledfs {
    List<List<Integer>> adjList;
    cycledfs(int node){
        adjList =new ArrayList<>();
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }

    }
    List<List<Integer>> addEdgesToList(int[][] edges){
        for(int[] edge: edges){
            int u =edge[0];
            int v =edge[1];
            adjList.get(u).add(v);
        }
        return adjList;
    }
    void printList(List<List<Integer>> adjList){
        for(int i =0;i<adjList.size();i++){
            System.out.print(i+" -> ");
            System.out.print("[");
            for(int j =0;j<adjList.get(i).size();j++){
                System.out.print(adjList.get(i).get(j)+" ");
            }
            System.out.print("]");
            System.out.println();

        }
    }
    boolean isCycle(List<List<Integer>> adjList){
        int n =adjList.size();
        boolean[] visited = new boolean[n];
        for(int i =0;i<n;i++){
            if(!visited[i] && checkCycle(i,-1, adjList,visited)){
                return true;
            }
        }
        return false;
    }
    boolean checkCycle(int node,int parent,List<List<Integer>> adjList, boolean[] visited){
        visited[node] =true;
        for(int neighbour: adjList.get(node)){
            if(neighbour == parent) continue;
            if(visited[neighbour]){
                return true;
            }
            else{
                if(checkCycle(neighbour, node, adjList, visited)){
                    return true;
                }
            }
        }
        return false;


    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of node ");
        int node = input.nextInt();
        int[][] edges ={{0,2},{0,1},{0,3},{1,3},{2,4}};
        cycledfs obj =new cycledfs(node);
        List<List<Integer>> adjList =obj.addEdgesToList(edges);
        System.out.println("the list is ");
        obj.printList(adjList);
        boolean result =obj.isCycle(adjList);
        if(result){
            System.out.println("yes cycle present ");

        }
        else{
            System.out.println("nom cycle is not present ");
        }


    }
    
}
