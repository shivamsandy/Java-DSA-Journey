public class k_path_sum {
    public static void main(String[] args) {
        node root = new node(5);

        node a = new node(4);
        node b = new node(8);

        root.left = a;
        root.right = b;

        node c = new node(11);
        a.left = c;

        node d = new node(7);
        node e = new node(2);

        c.left = d;
        c.right = e;

        node f = new node(13);
        node g = new node(4);

        b.left = f;
        b.right = g;

        node h = new node(1);
        g.right = h;
        node.display(root);
        int target  =  22;
        System.out.println(path_sum(root, target));


    }

    public static boolean path_sum(node root,int target ){

    if(root == null)
        return false;

    // leaf node checking 
    if(root.left == null && root.right == null) {
        return target == root.val;
    } 

    return path_sum(root.left, target - root.val)
        || path_sum(root.right, target - root.val);

    }

}
