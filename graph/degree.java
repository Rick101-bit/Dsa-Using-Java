import java.util.Scanner;

public class degree {
    static int[] degree(int[][] edges, int node, boolean type){
       int[] degre =new int[node];
        for(int[] edge: edges){
            int u =edge[0];
            int v =edge[1];
            degre[u]++;
            degre[v]++;
        }
        return degre;

    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer of nodes");
        int node = input.nextInt();
        int[][] edges ={{0,2},{0,1},{1,3},{2,3},{3,0}};
        System.out.println("entter tat yuour graph is directed or not if yes, enter true , otherwise return false");
        boolean type =input.nextBoolean();
        int[] degre =degree(edges, node,type);
        for(int i =0;i<node;i++){
            System.out.println(i +" degree->"+degre[i]);
        }

    }
    
}
