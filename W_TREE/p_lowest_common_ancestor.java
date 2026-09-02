public class p_lowest_common_ancestor {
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
        System.out.println(LCA(root, e, f).val);
      
    }
    public static node LCA(node root, node p, node q){
        if(root==null || root==p || root==q){
            return root;
        }
        node leftchild =  LCA(root.left, p, q);
        node rightchild =  LCA(root.right, p, q);

        if(leftchild==null){
            return rightchild;
        }else if(rightchild ==null){
            return leftchild;
        }else{
            return root;
        }
       
    }
    
}
