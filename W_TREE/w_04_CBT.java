import java.util.LinkedList;
import java.util.Queue;

public class w_04_CBT {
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
        System.out.println("Is Tree is CBT : "+ check_CBT(root));
    }
    public static boolean check_CBT(node root){
        Queue<node> q  = new LinkedList<>();
        boolean seen = false;
        q.add(root);
        while(!q.isEmpty()){
            node current  = q.poll();
            if(current==null){
                seen = true;
            }else{
                if(seen){
                    return seen;
                }
                q.add(current.left);
                q.add(current.right);
            }
        }
        return seen;
    }
}
