import java.util.LinkedList;
import java.util.Stack;

public class A_list_interface {
    static void arraylist_example(){
        // ArrayList<Integer> l  = new ArrayList<>();
        LinkedList<Integer> l =  new LinkedList<>();   //  almost similar method present in the LL
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(7);
        l.add(3);
        System.out.println(l); //2 3 4 5 7 
        System.out.println(l.get(2)); // 4
        l.set(1,30);
        System.out.println(l); // 2 30 4 5 7
        System.out.println(l.contains(10));  //  false
        System.out.println( l.poll()); //  retrive and remove head  
        System.out.println();

    }

    static void stack_example(){
        Stack<String> st =  new Stack<>();
        st.push("taplu");
        st.push("japlu");
        st.push("paplu");
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st);

       System.out.println(st.pop());

        System.out.println(st);
        System.out.println(st.size());
        System.out.println(st.isEmpty());


    }
    public static void main(String[] args) {
        System.out.println("\nCOLLECTION FRAMEWORK ");

        arraylist_example();


        stack_example();




    }


    
}
