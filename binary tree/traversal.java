public class traversal {
    public static class node{
        int val;
        node left;
        node right;
        public node(int val){
            this.val = val;
        }
    }
    static void displayTree(node root){
        if(root == null)return;
        System.out.print(root.val+" -> ");
        if(root.left != null){
            System.out.print(root.left.val +" ");
        }
        else{
            System.out.print("null"+" ");
        }
        if(root.right != null){
            System.out.print(root.right.val+" ");
        }
        else{
            System.out.print("null");
        }
        System.out.println();
        displayTree(root.left);
        displayTree(root.right);
    }
    static void preorder(node root){
        if(root == null){
            return;

        }
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    static void inorder(node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
    static void postorder(node root){
        if(root == null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.val);
    }
    public static void main(String[] args) {
        node root =new node(1);
        node a =new node(2);
        node b =new node(3);
        root.right =b;
        root.left =a;
        node c =new node(4);
        node d =new node(5);
        node e = new node(6);
        node f =new node(7);
        a.left =c;
        a.right =d;
        b.left =e;
        b.right =f; 
        displayTree(root); 
        System.out.println("this is preorder traversal");
        preorder(root); 
        System.out.println("the onorder traversal is ");  
        inorder(root); 
        System.out.println("the postorder traversal of the tree is ");
        postorder(root);     
    }
    
    
}
