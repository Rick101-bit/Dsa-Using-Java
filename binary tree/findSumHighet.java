public class findSumHighet {
    public static class node{
        int val;
        node left;
        node right;
        public node(int val){
            this.val =val;
        }

    }
    static int findMax(node root){
        if(root ==null){
            return 0;
        }
        int a =root.val;
        int b = findMax(root.left);
        int c =findMax(root.right);
        return Math.max(a, Math.max(b, c));
    }
    static int sum(node root){
        if(root == null)
        return 0;
    
    return root.val+ sum(root.left)+ sum(root.right);
    
    }
    static int height(node root){
        if(root == null || (root.left == null && root.right == null)){
            return 0;
        }
        return 1+Math.max(height(root.left), height(root.right));
    }

    public static void main(String[] args) {
        node root =new node(10);
        node a =new node(15);
        node b =new node(20);
        root.left =a;
        root.right =b;
        node c = new node(30);
        node d = new node(40);
        node e =new node(50);
        a.left =c;
        a.right =d;
        b.right =e;
        int max =findMax(root);
        System.out.println("the maximy=um number is "+max);
        int sum =sum(root);
        System.out.println("the summation of all nodes is"+ sum);
        int height =height(root);
        System.out.println("the height of the tree is "+ height);


        
    }
    
}
