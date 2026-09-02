
//  leetcode 111


public class q_minimum_depth {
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

        System.out.println(find_min_height(root));
      
         
    }
    public static int find_min_height(node root){
         
        if (root.left == null && root.right == null)
            return 0;
 
        if (root.left == null)
            return 1 + find_min_height(root.right);
 
        if (root.right == null)
            return 1 + find_min_height(root.left);
 
        return 1 + Math.min(
            find_min_height(root.left),
            find_min_height(root.right)
        );
    }
    
}
