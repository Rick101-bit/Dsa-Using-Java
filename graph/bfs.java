import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ForkJoinPool;

public class bfs {
    List<List<Integer>> adjList;
    bfs(int node){
        adjList =new ArrayList<>();
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }
    }
    List<List<Integer>> createBfs(int[][] edges,int node){
        for(int[] edge:edges){
            int u =edge[0];
            int v =edge[1];
            adjList.get(u).add(v);
        }
        return adjList;

    }
    void printList(List<List<Integer>> adjList){
        for(int i =0;i<adjList.size();i++){
            System.out.print(i+" ->");
            System.out.print("[");
            for(int j =0;j<adjList.get(i).size();j++){
                System.out.print(adjList.get(i).get(j)+" ");
            }
            System.out.print("]");
            System.out.println();
        }
    }
    ArrayList<Integer> bfsRessult(int node,List<List<Integer>> adjList){
        boolean[] visited = new boolean[node];
        ArrayList<Integer> result =new ArrayList<>();
        Queue<Integer> queue =new LinkedList<>();
        visited[0] =true;
        queue.offer(0);
        while(! queue.isEmpty()){
            int nodee =queue.poll();
            result.add(nodee);
            for(int neighbour : adjList.get(nodee)){
                if(!visited[neighbour]){
                    visited[neighbour] =true;
                    queue.offer(neighbour);
                }
            }
        }
        return result;


    }

    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of the node");
        int node = input.nextInt();
        int[][] edges ={{0,1},{0,2},{1,3},{2,4}};
        bfs obj1 =new bfs(node);
        List<List<Integer>> adjList = obj1.createBfs(edges,node);
        obj1.printList(adjList);
        ArrayList<Integer> result =obj1.bfsRessult(node,adjList);
        System.out.println("th ebfs result is ");
        for(int i =0;i<result.size();i++){
            System.out.print(i +" ");
        }

    }
    
}
