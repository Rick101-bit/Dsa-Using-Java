import java.util.Scanner;

public class dsu {
    int parent[];
    int rank[];
    int components;
    dsu(int node){
        this.parent =new int[node];
        this.rank =new int[node];
        for(int i =0;i<node;i++){
            parent[i]=i;
            rank[i] =0;
        }
        this.components =node;

    }
    int findRoootNodes(int node){
        if(node == parent[node]){
            return node;
        }
       parent[node] =findRoootNodes(node);
       return parent[node];
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the numbmer ogf node ");
        int node =input.nextInt();

    }
    
}
