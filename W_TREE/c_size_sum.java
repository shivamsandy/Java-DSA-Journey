

/*
 FINDING SIZE OF BINARY
*/
public class c_size_sum {
    static int size = 0;  //  global varibale

    public  static class node {
        int val;
        node left;
        node right;
        public  node(int val){
            this.val=val;
        }  
    }

     public static void display_preorder(node root) {
        if(root==null) return;
        size++;
        System.out.println(root.val+" ");
        display_preorder(root.left);
        display_preorder(root.right);
    }

    public static int size(node root){
        
        if(root==null) return 0;
        int size = 1 + size(root.left)+size(root.right);

        return size;
    }
    public static int sum(node root){
        if(root ==null) return 0;
        int sum =root.val +sum(root.left)+sum(root.right);

        return sum;
    }
    public static void main(String[] sandy) {

        System.out.println("\nSIZE OF TREE \n");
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
        display_preorder(root);
        // System.out.println("size  = "+size); // using global variable

       System.out.println( "size = "+size(root));
        
       System.out.println("sum =" +sum(root));
        

    }
    
}
