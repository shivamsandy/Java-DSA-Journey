import java.util.LinkedList;
import java.util.Queue;

public class __node {  
        int val;
        node right;
        node left ;
        __node(int val){
            this.val= val;
        } 


    public static void display(node root) { // display
        printTree(root, "", true);
    }

    public static void printTree(node root, String prefix, boolean isLeft) {
        if (root == null)
            return;

        if (root.right != null) {
            printTree(root.right, prefix + (isLeft ? "│   " : "    "), false);
        }

        System.out.println(prefix + (isLeft ? "└── " : "┌── ") + root.val);

        if (root.left != null) {
            printTree(root.left, prefix + (isLeft ? "    " : "│   "), true);
        }
    }




  public static int size(node root){   // size
        if(root==null) return 0;
        int size = 1 + size(root.left)+size(root.right);

        return size;
    }



    public static void bfs(node root){  // bfs
        Queue<node> q  =new LinkedList<>();
        if(root !=null) q.add(root);
        while(q.size()>0){
            node temp  = q.peek();
            if(temp.left != null) q.add(temp.left);
            if(temp.right != null) q.add(temp.right);
            System.out.print(temp.val+" ");
            q.remove();
        }
    }


}
