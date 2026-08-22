
import java.util.HashMap;
import java.util.PriorityQueue;

public class _sort_char_by_freq {
    public static void main(String[] args) {

        String s = "tree";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
                (a, b) -> map.get(b) - map.get(a));

        
                pq.addAll(map.keySet());
                
        StringBuilder ans = new StringBuilder();

        while (!pq.isEmpty()) {
            char ch = pq.remove();
            int freq = map.get(ch);

            for (int i = 0; i < freq; i++) {
                ans.append(ch);
            }
        }

        System.out.println(ans);

    }
    // PriorityQueue<Character> pq =
    // new PriorityQueue<>(new Comparator<Character>() {

    // public int compare(Character a, Character b) {
    // return map.get(b) - map.get(a);
    // }
    // });
}
