import java.util.TreeSet;

public class C_set_interface {

    public static void main(String[] args) {
        System.out.println("\n  SET   interface  \n\n");



        // HashSet<Integer> st =  new HashSet<>(); //  unorder , unique ,
        // LinkedHashSet<Integer> st  =  new LinkedHashSet<>();  //  ordered manner
        TreeSet<Integer> st  =  new TreeSet<>();  //  sorted manner
        st.add(3);
        st.add(3);
        st.add(2);
        st.add(7);
        st.add(78);
        st.add(7);
        System.out.println(st);
        st.add(2);  
        st.add(445);
        System.out.println(st.contains(34));
        System.out.println(st);
        
        


    }
    
}
