import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class dfs {
    List<List<Integer>> adjList;

    dfs(int node) {
        adjList = new ArrayList<>();
        for (int i = 0; i < node; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    List<List<Integer>> addedgestolist(int[][] edges, int node) {
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }

    void printList(List<List<Integer>> adjList) {
        for (int i = 0; i < adjList.size(); i++) {
            System.out.print(i + " -> ");
            System.out.print("[");
            for (int j = 0; j < adjList.get(i).size(); j++) {
                System.out.print(adjList.get(i).get(j) + ",");
            }
            System.out.print("]");
            System.out.println();
        }
    }

    ArrayList<Integer> dfsResult(int node,List<List<Integer>> adjList){
        ArrayList<Integer> result =new ArrayList<>();
        boolean[] visited =new boolean[node];
        for(int i =0;i<node;i++){
        if(!(visited[i])){
            createDfs(i,visited,result,adjList);
        }
        }
        return result;

    }
      static void createDfs (int node,boolean[] visited,ArrayList<Integer> result,List<List<Integer>> adjList){
        visited[node] =true;
        result.add(node);
        for(int v:adjList.get(node)){
            if(!(visited[v])){
            createDfs(v,visited,result,adjList);
        }

        }


     }
    

    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the numbewr of node ");
        int node = input.nextInt();
        int[][] edges = { { 0, 1 }, { 0, 2 }, { 0, 3 }, { 3, 4 } };
        dfs obj1 = new dfs(node);
        List<List<Integer>> adjList = obj1.addedgestolist(edges, node);
        obj1.printList(adjList);
        ArrayList<Integer> result = obj1.dfsResult(node, adjList);
        System.out.println("the result ogf dfs traversal is ");
        for(int e: result){
            System.out.print(e+" ");
        }

    }

}
