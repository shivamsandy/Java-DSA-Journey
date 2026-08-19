public class f_lvl_order { 
    // public  static class node {
    //     int val;
    //     node right;
    //     node left ;
    //     node(int val){
    //         this.val= val;
    //     }
    // }
    public static void display(node root){
            if(root == null) return;
            System.out.println(root.val);
            display(root.left);
            display(root.right);
        }
    public static int height(node root){
        if(root==null || (root.left==null && root.right==null)) return 0;
        return 1+ Math.max(height(root.left), height(root.right));
    }
        public static void main(String[] args) {
             System.out.println("\n TREE \n");
        node root = new node(1);    
        node a = new node(2);
        node b = new node(3);
        root.left =a;
        root.right =b;
        node c = new node(4);   
        node d = new node(5);
        a.left =c;
        a.right =d;
        node e = new node(6);
        node f = new node(7);
        b.left=f;   
        b.right =e;
        System.out.println("preorder display");
        node.display(root);

        System.out.println();
        int level = height(root);
        for(int i=1;i<=level+1;i++){
            nthLevel(root,i);
            System.out.println();
        }
    
    
    
    }
    public static void nthLevel(node root,int n){
        if(root ==null)return;
        if(n==1) System.out.print(root.val+" ");
        nthLevel(root.left, n-1);
        nthLevel(root.right, n-1);
    }
} 
