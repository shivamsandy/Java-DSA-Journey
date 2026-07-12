/*

level order traversal using queue

*/

import java.util.LinkedList;
import java.util.Queue;

public class g_BFS {
    public static class node {
        int val;
        node right;
        node left;
        node(int val){
            this.val= val;
        }    
    }


    public static void bfs(node root){
        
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
        node e = new node(6);
        node f = new node(7);
        b.left=f;   
        b.right =e;

        // display(root);
        bfs(root);











    }
      public static void display(node root){
            if(root == null) return;
            System.out.println(root.val);
            display(root.left);
            display(root.right);
        }
    
}
