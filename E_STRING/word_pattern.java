import java.util.HashMap;
import java.util.HashSet;

public class word_pattern {
    public static void main(String[] args) {

        String s = "dog cat cat dog";
        String pattern = "abba";

        String[] str = s.split(" ");
        HashSet<String> set = new HashSet<>();

        Boolean flag = true;

        HashMap<Character, String> map = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String mapped_word = str[i];

            if (map.containsKey(c)) {
                if (!map.get(c).equals(mapped_word)) {
                    flag = false;
                }
            } else if (set.contains(mapped_word)) {
                flag = false;
            }

            else {
                map.put(c, mapped_word);
                set.add(mapped_word);
            }

        }

        System.out.println(flag);

    }

}
