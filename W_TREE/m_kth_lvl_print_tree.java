import java.util.ArrayList;

public class m_kth_lvl_print_tree {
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
        int k  =2;

        ArrayList<Integer> ans = kdistance(root, k);

        System.out.println("Nodes at distance " + k + ": " + ans);

        
    }
    
    public static  ArrayList<Integer> kdistance(node root, int k) {

        ArrayList<Integer> ans = new ArrayList<>();

        solve(root, k, ans);

        return ans;
    }

    public static void solve(node root, int k, ArrayList<Integer> ans) {

        if (root == null)
            return;

        if (k == 0) {
            ans.add(root.val);
            return;
        }

        solve(root.left, k - 1, ans);
        solve(root.right, k - 1, ans);
    }
    
}
