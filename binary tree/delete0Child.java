import java.util.LinkedList;
import java.util.Queue;

public class delete0Child {
    public static class node{
        int val;
        node left;
        node right;
        public node(int val){
            this.val =val;

        }
    }
        public static node constructTree(String[] arr){
            int x =Integer.parseInt(arr[0]);
            int n =arr.length;
            node root = new node(x);
            Queue<node> q =new LinkedList<>();
            q.add(root);
            int i =1;
            while(i<n-1){
                node temp =q.remove();
                node left =new node(10);
                node right =new node(100);
                if(arr[i].equals("")){
                    left =null;
                }
                else{
                    int l =Integer.parseInt(arr[i]);
                    left.val =l;
                    q.add(left);
                }
                if(arr[i+1].equals("")){
                    right =null;
                }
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
        public static void inOrder(node root){
            if(root == null){
                return;
            }
            inOrder(root.left);
             System.out.print(root.val +" ");
             inOrder(root.right);
        }
        public static void deleteNode(node root, int target){
            if(root == null){
                return;
            }
            if(root.val>target){
                if(root.left.val == target){
                    root.left =null;
                }
                else{
                    deleteNode(root.left, target);
                }
            }
            else{
                if(root.right== null){
                    return;
                }
                if(root.right.val ==  target){
                    root.right =null;
                }
                else{
                    deleteNode(root.right, target);
                }
            }
        }
    
    public static void main(String[] args) {
        String[] arr ={"50","20","60","17","34","55","89","10","","28","","","","70","","","14"};
        node root =constructTree(arr);
        inOrder(root);
        deleteNode(root,14);
        System.out.println();
        inOrder(root);
    }
    
}
