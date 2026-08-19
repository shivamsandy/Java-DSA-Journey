public class xxx_basic_format {
    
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
        node e = new node(7);
        node f = new node(6);
        b.left=f;   
        b.right =e;
        System.out.println("preorder display");
        node.display(root);
        }
    
}
