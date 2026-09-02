import javax.swing.tree.TreeNode;

public class e_height {

  
    // public static void display(node root){
    // if(root == null) return;
    // System.out.println(root.val);
    // display(root.left);
    // display(root.right);
    // }
  

    public static int height(node root) {
        if (root == null || (root.left == null && root.right == null))
            return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }


    public static int height_(node root) {

    if (root == null)
        return 0;

    int leftHeight = height(root.left);
    int rightHeight = height(root.right);
    

    return 1 + Math.max(leftHeight, rightHeight);
}



    public static int minimum(node root) {
        if (root == null)
            return Integer.MAX_VALUE;
        int a = root.val;
        int b = minimum(root.left);
        int c = minimum(root.right);
        return Math.min(a, Math.min(b, c));
    }

    public static int sum(node root) {
        if (root == null)
            return 0;
        return root.val + sum(root.left) + sum(root.right);
    }

    public static long product(node root) {
        if (root == null)
            return 1;
        return root.val * product(root.left) * product(root.right);
    }

    public static void main(String[] args) {
        System.out.println("\n height of binary   tree");
        node root = new node(5);
        node a = new node(40);
        node b = new node(220);
        root.left = a;
        root.right = b;
        node c = new node(70);
        node d = new node(90);
        a.left = c;
        a.right = d;

        node e = new node(56);
        node f = new node(67);
        b.left = e;
        b.right = f;

        node h = new node(43);
        f.right = h;

        node.display(root);

        System.out.println("height = " + height(root));
        System.out.println("minimum = " + minimum(root));

        System.out.println("sum  =" + sum(root));
        System.out.println("product  =" + product(root));

    }

}
