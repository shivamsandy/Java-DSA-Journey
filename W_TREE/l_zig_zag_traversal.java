import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class l_zig_zag_traversal {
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
        System.out.println(levelOrder(root));
    }


    public static List<List<Integer>> levelOrder(node root) { 
        List<List<Integer>> outr_list = new ArrayList<>();

        Queue<node> q  =  new LinkedList<>();
        q.offer(root);
        int lvl  =0;
         
        while(!q.isEmpty()){
            List<Integer> list  =  new ArrayList<>();
            int size  =q.size();
            
            for(int i=0;i<size;i++){
                node temp  =  q.remove();
                if(temp.left!=null)q.add(temp.left);
                if(temp.right!=null)q.add(temp.right);
                if(lvl%2!=0){
                    list.addFirst(temp.val);
                }else{
                    list.add(temp.val);
                }
            }
            lvl++;
            outr_list.add(list);

        }
        
        return outr_list;
    }
    
}
