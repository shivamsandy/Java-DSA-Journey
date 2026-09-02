public class o_maximum_depth {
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
      

         System.out.println(find_max_depth(root)+1);


    }
    public static int find_max_depth(node root){
        if (root == null || (root.left == null && root.right == null))
            return 0;
        return 1 + Math.max(find_max_depth(root.left), find_max_depth(root.right));
    }
    
}
