import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class primsalgo {
    List<List<int[]>> adj;
    primsalgo(int node){
        adj =new ArrayList<>();
        for(int i =0;i<node;i++){
            adj.add(new ArrayList<>());
        }

    }
    List<List<int[]>> createAdj(int[][] edges){
        for(int edge[] : edges){
            int u =edge[0];
            int v =edge[1];
            int w = edge[2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});

        }
        return adj;
    }
    void printList(List<List<int[]>> adj){
        for(int i =0;i<adj.size();i++){
            System.out.print(i +"  ->");
            for(int[] edge :adj.get(i)){
                System.out.print("("+edge[0]+","+edge[1]+")");
            }
            System.out.println();
            
        }
    } 
    int PrimsAlgo(List<List<int[]>> adj, int src, int node){
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[2] - b[2]);
        boolean[] visited =new boolean[node];
        ArrayList<int[]> edges = new ArrayList<>();
        int sum =0;
        pq.offer(new int[]{-1,src,0});
        while( !pq.isEmpty()){
            int[] object =pq.poll();

            int parent =object[0];
            int nodee =object[1];
            int weight = object[2];
            if(visited[nodee]) continue;
            visited[nodee] =true;
            if(parent != -1){
                    edges.add(new int[]{parent, nodee});
                    sum += weight;
            }
            for(int[] neighbour :adj.get(nodee)){
                int neighbournode =neighbour[0];
                int neighmbourweight =neighbour[1];
                if(!visited[neighbournode]){
                    pq.offer(new int[]{nodee, neighbournode,neighmbourweight});
                }

            }
        }
        return sum;


        
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the numbmer of node ");
        int node = input.nextInt();
        int [][] edges ={{0,1,2},{0,3,4},{1,2,7},{1,3,8},{2,3,5},{3,4,3}};
        primsalgo obj =new primsalgo(node);
        List<List<int[]>> adj =obj.createAdj(edges);
        System.out.println(" the list is ");
        obj.printList(adj);
        System.out.println("enter the  source node");
        int src =input.nextInt();
        int sum = obj.PrimsAlgo(adj, src,node);
        System.out.println("the summation of mst is "+sum);
    
        
    }
    
}
