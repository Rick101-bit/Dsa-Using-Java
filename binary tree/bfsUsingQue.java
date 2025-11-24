import java.util.LinkedList;
import java.util.Queue;

public class bfsUsingQue {
    public static class node {
        int val;
        node left;
        node right;
        public node(int val){
            this.val =val;
        }
    
        
    }
    public static void displayr(node root){
        if(root == null){
            return;
        }
        System.out.print(root.val +" -> ");
        if(root.left != null){
            System.out.print(root.left.val+" ");

        }else{
            System.out.print("null ");
        }
        if(root.right != null){
            System.out.print(root.right.val+" ");
        }
        else{
            System.out.print("null ");
        }
        System.out.println();
        displayr(root.left);
        displayr(root.right);
    }
    public static void bfsusingqueue(node root){
        Queue<node> q =new LinkedList<>();
        if(root != null){
            q.add(root);
        }
        while(q.size()>0){
            node temp =q.peek();
            if(temp.left != null){
                q.add(temp.left);
            }
            if(temp.right!= null){
                q.add(temp.right);
            }
            System.out.print(temp.val +" ");
            q.remove();
        }
    }
    public static void main(String[] args) {
        node root =new node(1);
        node a =new node(2);
        node b =new node(3);
        root.left =a;
        root.right =b;
        node c =new node(4);
        node d =new node(5);
        node e =new node(6);
        node f =new node(7);
        a.left = c;
        a.right =d;
        b.left =e;
        b.right =f;
        displayr(root);
        System.out.println("the  traversal of the tree in bfs way way is  ");
        bfsusingqueue(root);


        
    }
    
}
