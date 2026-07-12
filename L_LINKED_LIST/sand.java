import java.util.LinkedList;


public class sand {

public static class node{
    int data;
    node next;
    public node(){

    }

    public node(int data){
        this.data=data;
    }
}

    public static void main(String[] args) {
        node x= new node(0);
        node y=new node(1);
        node z=new node(2);

        x.next=y;
        System.out.println(y);

        


    }
}
