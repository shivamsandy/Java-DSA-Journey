// package W_TREE;
/*
    building preorder tree in java 
*/

import java.util.LinkedList;
import java.util.Queue;

public class a_tree_implementation {
    static class node{
        int data;
        node left;
        node right;
        node(int data){
            this.data =data;
            this.left =null;
            this.right  =null;
        }
    }
        static class BinaryTree{
            static int idx =-1;
            public static node BuildTree(int node[]){
                idx++;
                if(node[idx]==-1){
                    return null;
                }
                node new_node = new node(node[idx]);
                new_node.left = BuildTree(node);
                new_node.right =BuildTree(node);

                return new_node;
            }

            public  static void preorder(node root){
                if(root ==null){
                    return;
                }
                System.out.print(root.data+" ");
                preorder(root.left);
                preorder(root.right);
            }
        public static void inorder(node root){
            if(root==null) return;

            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
        public static void postorder(node root){
            if(root ==null) return;
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
        public static void levelOrder(node root){
            if(root ==null){
                return;
            }
            Queue<node> q =new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                node currntNode =q.remove();
                if(currntNode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currntNode.data);
                    if(currntNode.left !=null){
                        q.add(currntNode.left);
                    }
                    if(currntNode.right!=null){
                        q.add(currntNode.right);
                    }
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("\nTree\n");

        int node[] ={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree  tree = new BinaryTree();
        node root =tree.BuildTree(node);

        System.out.println("ROOT = "+root.data);

        System.out.println("preorder traversal");
        tree.preorder(root);

        System.out.println();

        System.out.println("inorder traversal");
        tree.inorder(root);
        
        System.out.println();

        System.out.println("postorder traversal");
        tree.postorder(root);
        System.out.println("\nlevelorder traversal");
        tree.levelOrder(root);
        


    }
}
