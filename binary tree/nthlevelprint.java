public class nthlevelprint {
    public static class node{
        int val;
        node left;
        node right;
        public node(int val){
            this.val =val;
        }
    }
    static void displayr(node root){
        if(root == null){
            return;
        }
        System.out.print(root.val+" -> ");
        if(root.left!= null){
           System.out.print(root.left.val+" ");
        }
        else{
            System.out.print("null");
        }
        if(root.right != null){
            System.out.print(root.right.val+" ");
        }
        else{
            System.out.print("null");
        }
        System.out.println();
        displayr(root.left);
        displayr(root.right);
    }
    static void nthValuePrint(node root,int n){
        if(root == null){
            return;
        }
        if (n ==1) {
            System.out.println(root.val);    
        }
        nthValuePrint(root.left, n-1);
        nthValuePrint(root.right, n-1);

    }
    public static void main(String[] args) {
        node root =new node(1);
        node a =new node(2);
        node b =new node(3);
        root.left =a;
        root.right =b;
        node c =new node(4);
        node d =new node (5);
        node e =new node(6);
        a.left =c;
        a.right =d;
        b.right =e;
        displayr(root);
        int n =3;
        nthValuePrint(root,n);
        
    }
    
}
