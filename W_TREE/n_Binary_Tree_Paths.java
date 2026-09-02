import java.util.ArrayList;
import java.util.List;

public class n_Binary_Tree_Paths {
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

        // List<String>  str  = new ArrayList<>(binaryTreePaths(root));
        System.out.println(binaryTreePaths(root));
      
         
    }
    public static List<String> binaryTreePaths(node root) {
        List<String> ans  =  new ArrayList<>();
        helper(root,ans,"");
        return ans;
        
    }
    public static void helper(node root ,List<String> ans , String s){
        if(root == null) return ;
        if(root.left==null && root.right==null){
            s+=root.val;
            ans.add(s);
            return;
        } 
        helper(root.left, ans, s+root.val+"->");
        helper(root.right, ans, s+root.val+"->");
    }

}
