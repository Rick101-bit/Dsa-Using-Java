import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class bellmanFord {
    ArrayList<ArrayList<Integer>> edgees ;
    bellmanFord(int node){
        edgees =new ArrayList<>();    

    }
    ArrayList<ArrayList<Integer>> createEdgess(int[][] edges){
        for(int[] edge : edges){
            int u = edge[0];
            int v =edge[1];
            int w =edge[2];
            ArrayList<Integer> E = new ArrayList<>();
            E.add(u);
            E.add(v);
            E.add(w);
            edgees.add(E);
        }
        return edgees;
    }
    int[]  BellmanFord(ArrayList<ArrayList<Integer>> edgees,int src, int node){
        int[] dist = new int[node];
        for(int i =0;i<node;i++){
            dist[i] =(int)1e8;
            
        }
        dist[src] =0;
        for(int i =0;i<node-1;i++){
            for(ArrayList<Integer> it :edgees){
                int u =it.get(0);
                int v =it.get(1);
                int w =it.get(2);
                if(dist[u] != 1e8 && dist[u]+w <dist[v]){
                    dist[v] =dist[u]+w;
                }
            }

        }

        for(int i =0;i<node-1;i++){
            for(ArrayList<Integer> it :edgees){
                int u =it.get(0);
                int v =it.get(1);
                int w =it.get(2);
                if(dist[u] != 1e8 && dist[u]+w <dist[v]){
                   int[] temp = new int[1];
                   temp[0]=-1;
                   return temp;
                }
            }

        }
        return dist;

    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of node ");
        int node =input.nextInt();
        int[][] edges ={{0,1,5},{1,2,-2},{1,5,-3},{2,4,3},{3,2,6},{3,4,-2},{5,3,1}};
        bellmanFord obj =new bellmanFord(node);
        ArrayList<ArrayList<Integer>> edgees =obj.createEdgess(edges);
        System.out.println("the edges list is ");
        System.out.println(edgees);
        System.out.println("enter the src node ");
        int src =input.nextInt();
        int[] dist =obj.BellmanFord(edgees,src,node);
        System.out.println("the distandce array is ");
        for(int i:dist){
            System.out.print(i+" ");
        }
    }
    
}
