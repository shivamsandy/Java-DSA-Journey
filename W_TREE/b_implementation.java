public class b_implementation {

 
    public static void main(String[] args) {

        System.out.println("\n trees implementation \n");

        node root = new node(2);    
        node a = new node(4);
        node b = new node(10);
        root.left =a;
        root.right =b;
        node c = new node(6);   
        node d = new node(5);
        a.left =c;
        a.right =d;
        node e = new node(11);
        node f = new node(8);
        b.left=f;   
        b.right =e;
        System.out.println("Tree");
        node.display(root);
        

    }
}
