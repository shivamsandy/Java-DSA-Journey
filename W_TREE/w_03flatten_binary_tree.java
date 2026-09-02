public class w_03flatten_binary_tree {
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
        flatten(root);
      
         


    }
   static node next_right = null;

public static void flatten(node root) {

    if (root == null) return;

    flatten(root.right);
    flatten(root.left);

    root.left = null;
    root.right = next_right;

    next_right = root;
}
    
}
