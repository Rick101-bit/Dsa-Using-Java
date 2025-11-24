import java.util.LinkedList;
import java.util.Queue;

public class delete1Child {
    public static class  node {
        node left;
        node right;
        int val;
        public node(int val){
            this.val =val;
        }
    
        
    }
    public static node constructTree(String[] arr){
        int x = Integer.parseInt(arr[0]);
        int n =arr.length;
        node root =new node(x);
        Queue<node> q =new LinkedList<>();
        q.add(root);
        int i =1;
        while(i<n-1) {
            node temp =q.remove();
            node left =new node(10);
            node right = new node(100);
            if()
            
        }
    }
    public static void main(String[] args) {
        String[] arr = {"50","20","60","17","34","55","89","10","","28","","","","70","","","14"};
        node root = constructTree(arr);
    }
    
}
