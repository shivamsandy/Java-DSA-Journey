public class t_diameter_of_tree {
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

        System.out.println(diameter_of_tree(root));
      
         
    }
    public static int left_height(node root){
        int count =1;
        while(root.left!=null){
            count++;
            root =root.left;
        }
        return count;
    }
      public static int right_height(node root){
        int count =1;
        while(root.left!=null){
            count++;
            root =root.right;
        }
        return count;
    }

    public static int diameter_of_tree(node root){
        if(root == null){
            return 0;
        }
        int left  = left_height(root.left);
        int right =  right_height(root.right);
        
        return 1+ Math.max(diameter_of_tree(root.left),diameter_of_tree(root.right));
        
    }
    
}
