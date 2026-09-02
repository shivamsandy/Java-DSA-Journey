public class s_sum_of_left_leaves {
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

        int left_sum =0;
        
        node.display(root);

        System.out.println("sum = " +sumOfLeftLeaves(root));


      
         


    }

    public static int sumOfLeftLeaves(node root ) {

        int sum =0;
        
        if(root==null){
            return 0;
        }
        if (root.left != null &&
            root.left.left == null &&
            root.left.right == null) {

            sum += root.left.val;
        }
        

         
        return sum +sumOfLeftLeaves(root.left)+sumOfLeftLeaves(root.right);
    }
    
}
