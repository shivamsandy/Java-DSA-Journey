import java.util.ArrayList;
import java.util.Stack;

public class w_02_correct_boundary_boundary {
    static ArrayList<Integer> list = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("\n TREE \n");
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

        node.display(root);

        list.add(root.val);

        list.add(root.val);
        
        if (!is_leaf(root)) { // edge case handling


            traverse_left(root);
            leaf_traverse(root);
            traverse_right(root);
        }

        System.out.println(list);

    }

    public static void traverse_left(node root) {

        node Leftnode = root.left;

        while (Leftnode != null) {
            if (is_leaf(Leftnode)) {
                break;
            }
            list.add(Leftnode.val);
            if (Leftnode.left != null) {
                Leftnode = Leftnode.left;
            } else {
                Leftnode = Leftnode.right;
            }
        }
    }

    public static void traverse_right(node root) {

        node Rightnode = root.right;
        Stack<Integer> st = new Stack<>();

        while (Rightnode != null) {
            if (is_leaf(Rightnode)) {
                break;
            }
            st.push(Rightnode.val);
            if (Rightnode.right != null) {
                Rightnode = Rightnode.right;
            } else {
                Rightnode = Rightnode.left;
            }
        }
        while (!st.isEmpty()) {
            list.add(st.pop());
        }
    }

    public static void leaf_traverse(node root) {

        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) { // leaf node condition
            list.add(root.val);
        }
        leaf_traverse(root.left);
        leaf_traverse(root.right);

    }

    public static boolean is_leaf(node root) {
        if (root.left == null && root.right == null) {
            return true;
        }
        return false;
    }

}
