import java.util.ArrayList;
 
public  class w_01_BOUNDARY_TRAVERSAL {
    static ArrayList<Integer> list = new ArrayList<>();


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

        // moving only left boundary 
        traverse_left(root);
        traverse_leaf(root);
        traverse_right(root);
      
        

        System.out.println(list);





    }
    public static void  traverse_left(node root){

        while(root!=null){

            list.add(root.val);
            root =root.left;
        }   
    }
    
    public static void  traverse_right(node root){

        while(root!=null){
           if(!list.contains(root.val)){
                list.add(root.val);
            }
            root =root.right;
        }   
    }


    public static void  traverse_leaf(node root){
        if(root== null){
            return;
        }   
        if(root.left==null && root.right==null){ // leaf node condition
            if(!list.contains(root.val)){
                list.add(root.val);
            }
        }
        traverse_leaf(root.left);
        traverse_leaf(root.right);
    }

}