
        pq.offer(new int[]{-1,src,0});
        visited[src] =true;
        while( !pq.isEmpty()){
            int[] object =pq.poll();
            int parent =object[0];
            int nodee =object[1];
            int weight = object[2];
            if(visited[nodee]) continue;
            visited[nodee] =true;
            if(parent != -1){
                    edges.add(new int[]{parent, node});
                    sum += weight;
            }
            for(int[] neighbour :adj.get(nodee)){
                int neighbournode =neighbour[0];
                int neighmbourweight =neighbour[1];
                if(!visited[neighbournode]){
                    pq.offer(new int[]{node, neighbournode,neighmbourweight});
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
