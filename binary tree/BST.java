import java.util.LinkedList;
import java.util.Queue;

public class BST {
    public static class node{
        node left ;
        node right;
        int val;
        public node(int val){
            this.val =val;
        }
    }
    public static node constructBFS(String[] arr){
        int x = Integer.parseInt(arr[0]);
        int n =arr.length;
        node root =new node(x);
        Queue<node> q =new LinkedList<>();
        q.add(root);
        int i =1;
        while(i<n-1){
            node temp =q.remove();
            node left =new node(10);
            node right =new node(100);
            if(arr[i].equals(""))left =null;
            else{
                int l =Integer.parseInt(arr[i]);
                left.val =l;
                q.add(left);
            }
            if(arr[i+1].equals("")) right =null;
            else{
                int r =Integer.parseInt(arr[i+1]);
                    right.val =r;
                    q.add(right);
            }
            temp.left =left;
            temp.right =right;
            i+=2;

        }
        return root;


    }
    public static void preorder(node root) {
        if(root == null){
            return;
        }
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    
        
    }
    public static void main(String[] args) {
        String[] arr = {"10","5","15","2","8","12","17"};
        node root =constructBFS(arr);
        preorder(root);
        
    }
    
}
