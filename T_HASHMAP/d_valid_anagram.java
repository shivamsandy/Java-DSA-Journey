
/*
             anagram 

             an anagram of string is that which contain the same char
             order may be different



 */

// import java.util.HashMap;

import java.util.HashMap;

// import oops_sort.e_fraction.fraction;

public class d_valid_anagram {
    public static boolean check_anagram(String s,String t){
        if(s.length() != t.length()) return false;

        HashMap<Character,Integer> mp1 =make_freqMap(s);
        HashMap<Character,Integer> mp2 =make_freqMap(t);

        return mp1.equals(mp2);

       
    }
    public static HashMap<Character, Integer> make_freqMap(String str){
        HashMap<Character,Integer> mp =new HashMap<>();

        for(int i=0;i<str.length();i++){
            Character ch  = str.charAt(i);
            if(!mp.containsKey(ch)){
                mp.put(ch, 1);
            }else{
                int currfreq = mp.get(ch);
                mp.put(ch, currfreq+1);
            }


        }



        return mp;
    }
    public static void main(String[] args) {
        System.out.println("\n valid anagram  \n");

        String s  = "listen";

        String t = "silent";

        System.out.println(s);
        System.out.println(t);

         System.out.println(check_anagram(s,t));

         System.out.println(is_anagram2(s,t));


    }
    static boolean is_anagram2(String s, String t){

        if(s.length() != t.length()) return false;

        HashMap<Character,Integer> mp =make_freqMap(s);


        for(int i =0;i<t.length();i++){
            Character ch  = t.charAt(i);
            if(!mp.containsKey(ch)) return false;
            int currfreq = mp.get(ch);
            mp.put(ch, currfreq-1);
        }

        for(int i : mp.values()){
            if(i !=0) return false;
        }
        return true;

    }
    
}
