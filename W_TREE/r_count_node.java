public class r_count_node {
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
        
        node.display(root);

        int x  = count_node(root);
        System.out.println(x);

    }
    public static int count_node(node root){
        if (root == null)
        return 0;

        return 1+ count_node(root.left) +count_node(root.right);
    }
    
}
