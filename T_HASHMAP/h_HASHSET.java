/*
 
     BASIC METHOD USED IN HASHSET  

*/

import java.util.HashSet;

public class h_HASHSET {
    public static void main(String[] args) {

        System.out.println("\n HASHSET \n");


        HashSet<String> st  =  new HashSet<>();

        st.add("komal");  //  ading element
        st.add("vikram");
        System.out.println(st);  //  print hashset  
        System.out.println(st.size());  //  size  
        
        System.out.println(st.contains("rekha"));  //  contains check weather  it is present in  it or not 
        st.remove("komal");
        System.out.println(st);
        System.out.println();

        st.add("patlu");  //  addd
        st.add("tera");   
        st.add("prechand");  //  add

        for(String x :st){ //  traversing a hashset  
            System.out.println(x);   
        }
        
        
        





         


        
    }
}
