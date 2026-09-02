public class d_max_node {
    // public static class node{
    //     int val;
    //     node left;
    //     node right;

    //     node(int val){
    //         this.val =val;
    //     }
    // }

    public static void display(node root){
        if(root == null)  return;
        
        System.out.println(root.val);
        display(root.left);
        display(root.right);
    }
    public static int max(node root){
        if(root==null) return Integer.MIN_VALUE;
        int a= root.val;
        int b =max(root.left);
        int c = max(root.right);
        return Math.max(a, Math.max(b,c));
    }
    public static void main(String[] args) {
        System.out.println("\nfind the maximum node in th tree\n");

        node root = new node(2);
        node a = new node(4);
        node b = new node(10);
        root.left=a;
        root.right=b;
        node c = new node(6);   
        node d = new node(15);
        a.left =c;
        a.right =d;
        node e = new node(11);
        // node f = new node(7);
        // b.left=f;   
        b.right =e;
        System.out.println("trees nodes are ...");
        node.display(root);
        System.out.println("max  = "+max(root));



    }
}
