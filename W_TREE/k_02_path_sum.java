import java.util.ArrayList;
import java.util.List;

public class k_02_path_sum {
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

        node h = new node(5);
        node i = new node(1);

        g.left = h;
        g.right = i;

        node.display(root);

        int target = 22;
        List<List<Integer>>  output =  new ArrayList<>(Paths(root,target));

        System.err.println(output);

    }

    public static List<List<Integer>> Paths(node root, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        helper(ans, list, root, target);

        return ans;
    }

    public static void helper(List<List<Integer>> ans, List<Integer> arr, node root, int target) {
        if (root == null)
            return;
        arr.add(root.val);
        if ( (root.left == null && root.right == null)) {
            
            if (root.val == target) {
                ans.add(new ArrayList<>(arr));
            }
            arr.remove(arr.size() - 1);
            return;
        }
 
        helper(ans, arr, root.left, target - root.val);
        helper(ans, arr, root.right, target - root.val);
        arr.remove(arr.size() - 1);
    }

}
