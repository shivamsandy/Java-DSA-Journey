import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class i_reverse_odd_levl_binary_tree {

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

        System.out.println("Before:");
        node.display(root);

        root = reverse_odd_levels(root);

        System.out.println("After:");
        node.display(root);



    }

    public static node reverse_odd_levels(node root) {
        Queue<node> q = new LinkedList<>();
        if (root != null)
            q.add(root);
        int level = 0;
        
        while (!q.isEmpty()) {
            int size = q.size();
            ArrayList<node> list = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                node temp = q.remove();
                if (temp.left != null) {
                    q.add(temp.left);
                }
                if (temp.right != null) {
                    q.add(temp.right);
                }
                if (level % 2 != 0) {
                    list.add(temp);
                }
            }
            if (level % 2 != 0) {
                int r = 0;
                int l = list.size() - 1;
                while (r < l) {
                    int temp = list.get(r).val;
                    list.get(r).val = list.get(l).val;
                    list.get(l).val = temp;
                    r++;
                    l--;
                }
            }

            level++;

        }

        return root;
    }

}
