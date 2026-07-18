import java.util.LinkedList;
import java.util.Queue;

public class node {
    int val;
    node left;
    node right;

    public node(int val) {
        this.val = val;
    }

    public static void display(node root) {
        if (root == null)
            return;
        System.out.print(root.val + "->");

        if (root.left != null)
            System.out.print(root.left.val + "  ");
        if (root.right != null)
            System.out.print(root.right.val + "  ");
        System.out.println();

        display(root.left);
        display(root.right);
    }

    public static node buildTree(Integer[] arr) {

        if (arr.length == 0 || arr[0] == null)
            return null;

        node root = new node(arr[0]);

        Queue<node> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {

            node current = queue.poll();

            // Left Child
            if (i < arr.length && arr[i] != null) {
                current.left = new node(arr[i]);
                queue.offer(current.left);
            }
            i++;

            // Right Child
            if (i < arr.length && arr[i] != null) {
                current.right = new node(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void printTree(node root) {
        printTree(root, "", true);
    }

    private static void printTree(node root, String indent, boolean last) {

        if (root == null)
            return;

        System.out.print(indent);

        if (last) {
            System.out.print("└── ");
            indent += "    ";
        } else {
            System.out.print("├── ");
            indent += "│   ";
        }

        System.out.println(root.val);

        printTree(root.left, indent, false);
        printTree(root.right, indent, true);
    }

}
