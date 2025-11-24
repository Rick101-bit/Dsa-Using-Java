import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class cycle {
    List<List<Integer>> adjList;
    cycle(int node){
        adjList =new ArrayList<>();
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }

    }
    List<List<Integer>> addEdgesToList(int node, int[][] edges){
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
                System.out.print(j +",");
            }
            System.out.print("]");
            System.out.println();
        }
    }
    boolean isCycle(List<List<Integer>> adjList){
        int node =adjList.size();
        boolean[] visited = new boolean[node];
        for(int i =0;i<node;i++){
            if(!visited[i] && checkCycle(i,adjList,visited)){
                return true;
            }
            
          
        }
        return false;
    }
    boolean checkCycle(int sr,List<List<Integer>> adjList,boolean[] visited){
        Queue<int[]> queue =new LinkedList<>();
        visited[sr] =true;
        queue.offer(new int[]{sr,-1});
        while(!queue.isEmpty()){
            int[] pair =queue.poll();
             int node =pair[0];
             int parent =pair[1];
             for(int neighbour: adjList.get(node)){
                if(neighbour ==parent) continue;
                if(visited[neighbour]) return true;
                else{
                    queue.offer(new int[]{neighbour, node});
                    visited[neighbour] =true;
                }
             }
        }
        return false;

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
       Scanner input =new Scanner(System.in);
       System.out.println("enter the numbmer of node");
       int n=input.nextInt();
       int[][] edges ={{0,1},{0,2},{0,3},{1,3},{2,4},{1,4}};
       cycle obj =new cycle(n);
       List<List<Integer>> adjList =obj.addEdgesToList(n, edges);
       System.out.println("the list is ");
       obj.printList(adjList);
       boolean result =obj.isCycle(adjList);
       if(result){
        System.out.println("yes there is cycle");
       }
       else{
         System.out.println("there is no cycle");
       }
      

       


    }
    
}
