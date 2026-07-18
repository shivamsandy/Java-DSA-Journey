import java.util.ArrayList;

public class l_bst_to_max_Heap {
    static int idx =0;
    public static void main(String[] args) {
        
        
        Integer[] arr = { 4,2,6,1,3,5,7};

        node root = node.buildTree(arr);
        node.display(root);
        System.out.println("\n\t VISUAL");
        node.printTree(root);


        ArrayList<Integer> inorder_list = new ArrayList<>();
        inorder(root,inorder_list);

        max_heap_tree(root, inorder_list);

        System.out.println("\n\t MAX HEAP ");
           node.printTree(root);






    }
    public static void inorder(node root , ArrayList<Integer> in){
        if(root == null) return ;
        inorder(root.left, in);
        in.add(root.val);
        inorder(root.right, in);
    }
    public static void max_heap_tree(node root, ArrayList<Integer> in){
        if(root == null) return ;
        max_heap_tree(root.left, in);
        max_heap_tree(root.right, in);
        root.val  =  in.get(idx++);
    }
    
}
