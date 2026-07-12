import java.util.Arrays;

public class e_valid_anagram {
    public static void main(String[] args) {
        
        System.out.println("VALID ANAGRAM  ");

        String s  =  "listen";
        String t  =  "silent";

        System.out.println(is_angaram(s,t));

        System.out.println();



    }

    public static boolean is_angaram(String s, String t){

        if(s.length() != t.length()) return false;
    
        char[] s1 = s.toCharArray();
        char[] t1 = t.toCharArray();
        System.out.println(s1);
        System.out.println(t1);

        Arrays.sort(s1);
        Arrays.sort(t1);

        return Arrays.equals(s1, t1);
 

        
    }
}
