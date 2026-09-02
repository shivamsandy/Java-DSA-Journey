import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// import D_linkedlist_implementatio.link_list_queue;

// import D_linkedlist_implementatio.link_list_queue;

public class v_right_view {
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

        System.out.println(right_view(root));


    }
    public static List<Integer> right_view(node root){
        List<Integer> list  =  new ArrayList<>();
        Queue<node> pq  =  new LinkedList<>();
        if(root!=null){
            pq.add(root);
        }else{
            return  list;
        }

        
        while(!pq.isEmpty()){
            int size =pq.size();
            for(int i=1;i<=size;i++){
                node temp  =  pq.remove();
                if(temp.left!=null) pq.add(temp.left);
                if(temp.right!=null) pq.add(temp.right);
                if(i==size){
                    list.add(temp.val);
                }
            }


        }
         return list;


    }
    
}
