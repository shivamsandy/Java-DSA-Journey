public class h_mirror_tree {

    public static void main(String[] args) {

        System.out.println("\n mirror tree \n");

        node root = new node(1);

        node a = new node(2);
        node b = new node(3);

        root.left = a;
        root.right = b;

        node c = new node(4);
        node d = new node(5);

        a.left = c;
        a.right = d;

        node e = new node(7);
        node f = new node(6);

        b.left = f;
        b.right = e;

        System.out.println("Tree before the inversion");
        node.display(root);

        mirror_tree(root);

        System.out.println("Tree after inversion");
        node.display(root);
    }


    public static void mirror_tree(node root) {

        if (root == null)
            return;

        node temp = root.left;
        root.left = root.right;
        root.right = temp;

        mirror_tree(root.left);
        mirror_tree(root.right);
    }
}