public class k_03_path_sum {
   public static int count=0;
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

        node h = new node(1);
        g.right = h;
        node.display(root);

        int target  =  22;

        System.out.println(path_sum(root, target));

  





    }
    
    public static int _count_no_of_path(node root, int target ){
        if(root==null){
            return 0;
        }
        int count =0;
        if(root.val==target){
            count++;
        }
       
       return count+ _count_no_of_path(root.left, target -root.val) 
        + _count_no_of_path(root.right, target-root.val);
         
    }   


    public static int path_sum(node root,int target ){
        if(root==null ) return 0;
        int count = _count_no_of_path(root, target);
        count+= path_sum(root.left, target) +path_sum(root.right, target);

        return count;

    }
}