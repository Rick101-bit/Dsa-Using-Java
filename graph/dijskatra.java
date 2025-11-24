
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class dijskatra {
    List<List<int[]>> adjList;
    dijskatra(int node){
        this.adjList = new ArrayList<>();
    }
    List<List<int[]>> createAdjList(int[][] edges, int node){
        for(int i =0;i<node;i++){
            adjList.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u =edge[0];
            int v =edge[1];
            int w =edge[2];
            adjList.get(u).add(new int[]{v,w});
            adjList.get(v).add(new int[]{u,w});
        }
        return adjList;

    }
    void printList(List<List<int[]>> adjList){
        for(int i =0;i<adjList.size();i++){
            System.out.print(i+" ->   ");
            System.out.print("[");
            for(int j =0;j<adjList.get(i).size();j++){
                System.out.print("[");
                int[] v =adjList.get(i).get(j);
                System.out.print(v[0]);
                System.out.print(",");
                System.out.print(v[1]);
                System.out.print("]");
                System.out.print(",");

            
            }
            System.out.print("]");
             System.out.println();
        }
        System.out.println();

    }
    int[] dijskatraa(int node,List<List<int[]>> adjList, int src){
        int[] dist = new int[node];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] =0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        pq.offer(new int[]{src, 0});
        while(! pq.isEmpty()){
            int[]pair =pq.poll();
            int u =pair[0];
            int d =pair[1];
            if (d>dist[u]) {
                continue;
                
            }
            for(int[] neighbour:adjList.get(u)){
                int v =neighbour[0];
                int w =neighbour[1];
                if(dist[u]+w< dist[v]){
                    dist[v]= dist[u]+w;
                     pq.offer(new int[]{v,dist[v]});
                }
               
            }
            
        }
        return dist;

    }
    
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("rnter the numbmer of node ");
        int node = input.nextInt();
        int[][] edges ={{0,1,2},{0,3,3},{1,2,5},{1,4,3},{1,3,1},{2,4,1},{3,4,1}};
        dijskatra obj =new dijskatra(node);
        List<List<int[]>> adjList =obj.createAdjList(edges,node);
        obj.printList(adjList);
        System.out.println("enter the source node");
        int source =input.nextInt();
        int[] dist = obj.dijskatraa(node,adjList,source);
        System.out.println("the array is ");
        for(int i =0;i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }

    }
    
}
