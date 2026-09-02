import javax.swing.tree.TreeNode;

public class j_symmetric_tree {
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


      

    }
    public boolean isSymmetric(TreeNode root) {
        mirror(root.right);
        return identical_tree(root.left,root.right);   
    }
    public static void mirror(TreeNode root){
         if (root == null) return;
        TreeNode temp  =  root.left;
        root.left  =  root.right;
        root.right  =  temp;
        mirror(root.left);
        mirror(root.right);
    }

    public static boolean identical_tree(TreeNode p,TreeNode q){
        if(p ==null && q ==null) return true;
        if(p ==null || q ==null) return false;
        if(p.val != q.val) return false;
        return identical_tree(p.left,q.left) && identical_tree(p.right,q.right);
    }
}
