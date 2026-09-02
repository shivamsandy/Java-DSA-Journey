import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class customnode {
    Node node;
    int col;

    customnode(Node node, int col) {
        this.node = node;
        this.col = col;
    }
}

public class w_top_view{

    public static ArrayList<Integer> topView(Node root) {

        ArrayList<Integer> res = new ArrayList<>();

        if (root == null) return res;

        Queue<customnode> queue = new LinkedList<>();

        queue.offer(new customnode(root, 0));

        TreeMap<Integer, Integer> map = new TreeMap<>();

        while (!queue.isEmpty()) {

            customnode curr = queue.poll();

            Node node = curr.node;
            int col = curr.col;

            if (!map.containsKey(col)) {
                map.put(col, node.data);
            }

            if (node.left != null) {
                queue.offer(new customnode(node.left, col - 1));
            }

            if (node.right != null) {
                queue.offer(new customnode(node.right, col + 1));
            }
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            res.add(entry.getValue());
        }

        return res;
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        Node a = new Node(2);
        Node b = new Node(3);

        root.left = a;
        root.right = b;

        Node c = new Node(4);
        Node d = new Node(5);
        Node e = new Node(6);
        Node f = new Node(7);

        a.left = c;
        a.right = d;

        b.left = e;
        b.right = f;

         

        ArrayList<Integer> ans = topView(root);

        System.out.println("Top View: " + ans);
    }
}