import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Bfss {
    List<List<Integer>> adjList;
    Bfss(int node){
        adjList =new ArrayList<>();
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }
    }
    List<List<Integer>> addEdgesToList(int[][] edges,int node){
        for(int[] edge: edges){
            int u = edge[0];
            int v =edge[1];
            adjList.get(u).add(v);

        }
        return adjList;
    }
    void printList(List<List<Integer>> adjList){
        for(int i =0;i<adjList.size();i++){
            System.out.print(i +" -> ");
            System.out.print("[");
            for(int j =0;j<adjList.get(i).size();j++){
                System.out.print(adjList.get(i).get(j));
                System.out.print(",");
            }
            System.out.print("]");
            System.out.println();
        }
    }
    ArrayList<Integer> bfsResult(List<List<Integer>> adjList, int sr){
        int n =adjList.size();
        boolean[] visited  =new boolean[n];
        ArrayList<Integer> result =new ArrayList<>();
        Queue <Integer> queue =new LinkedList<>();
        visited[sr] =true;
        queue.offer(sr);
        while(!queue.isEmpty()){
            int node =queue.poll();
            result.add(node);
            for(int neighbour :adjList.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }
            }
        }
        return result;



        

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the numkbmer of node");
        int node =input.nextInt();
        int[][] edges ={{0,1},{0,2},{1,3},{2,4}};
        Bfss obj1 =new Bfss(node);
        List<List<Integer>>adjList =obj1.addEdgesToList(edges,node);
        System.out.println("the  list of grpah is ");
        obj1.printList(adjList);
        System.out.println("enter your starting node");
        int sr =input.nextInt();
        ArrayList<Integer> result =obj1.bfsResult(adjList,sr);
        for(int i =0;i<result.size();i++){
            System.out.print(i +" ");
        }


        

    }
    
}
