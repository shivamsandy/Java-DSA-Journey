import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class group_anangram {
    public static void main(String[] args) {
        
        String arr[] = {"eat","tea","tan","ate","nat","bat"};

        List<List<String>> ans  =  new ArrayList<>();
 
        boolean[] used = new boolean[arr.length];

        for(int i = 0; i<arr.length;i++){

            List<String>  group =  new ArrayList<>();

            for(int j=i;j<arr.length;j++){

                if (!used[j] &&
                    check_anagram(arr[i]).equals(check_anagram(arr[j]))) {
                    group.add(arr[j]);
                    used[j] = true;

                }
                
            }
            ans.add(group);

        }


    }
    public static HashMap<Character,Integer> check_anagram(String s){
        HashMap<Character,Integer> map  = new HashMap<>();

        for(int i =0;i<s.length();i++){
            char ch =  s.charAt(i);
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }

        return map;
    }
    
}
