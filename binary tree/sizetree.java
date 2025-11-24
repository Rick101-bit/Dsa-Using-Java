public class sizetree {
    public static class node{
        int val;
        node left;
        node right;
        public node(int val){
            this.val = val;

        }
    }
    public static void displayTree(node root){
        if(root == null){
            return;
        }
        System.out.print(root.val+ " -> ");
        if(root.left != null){
            System.out.print(root.left.val+ " ");
        }
        else{
            System.out.print("null ");
        }
        if(root.right != null){
            System.out.print(root.right.val+" ");
        }
        else{
            System.out.print("null ");
        }
        System.out.println();
        displayTree(root.left);
        displayTree(root.right);
    }
    static int sizeOfTree(node root){
        if(root == null){
            return 0;
        }
        return 1+sizeOfTree(root.left)+sizeOfTree(root.right);
    }
    public static void main(String[] args) {
        node root =new node(1);
        node a =new node(2);
        node b =new node(3);
        root.left =a;
        root.right =b;
        node c =new node(4);
        node d = new node(5);
        node e = new node(6);
        a.left =c;
        a.right =d;
        b.right =e;
        displayTree(root);
        int size = sizeOfTree(root);
        System.out.println("the size of the tree is"+ size);
        

        
    }
    
}
