import java.util.HashMap;
import java.util.HashSet;

public class f_isomorphic_string {

    static boolean  check(String str,String gtr){

        HashMap<Character,Character>  mp  =  new HashMap<>();
        HashSet<Character> st = new HashSet<>();
        
        if(str.length() !=gtr.length()) return false;

        for(int i=0;i<str.length();i++){
            Character ch =  str.charAt(i);
            char xy = gtr.charAt(i);

            if(mp.containsKey(ch)){
                if(mp.get(ch) !=xy) return false;
            } else if (st.contains(xy)){
                return false;
            }else{
                mp.put(ch,xy);
                st.add(xy);
            }
        }

        System.out.println(mp.entrySet());


        return true;
 
    }


    public static void main(String[] args) {


        System.out.println("\n ISOmorphoc String\n");
        String str  = "abacd";
        String gtr  = "xyxzx";

        

        System.out.println(str);

        System.out.println(check(str, gtr));

         

        






    }
    
}
