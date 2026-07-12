import java.util.HashMap;
import java.util.PriorityQueue;

public class j_top_freq_ele_heap {
    public static class pair implements Comparable<pair>{
        int num;
        int freq;
        pair(int num,int freq){
            this.freq  =freq;
            this.num = num;
        }
        public int compareTo(pair p){
            if(this.freq == p.freq) return this.num - p.num;
            return this.freq - p.freq;

        }
        
    }
    public static void main(String[] args) {
        System.out.println("top freq element using heap  \n");

        int arr [] = {1,1,1,2,2,3};
        int k  =2;
          HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
        }
        PriorityQueue<pair> pq  =  new PriorityQueue<>();

        for(int key  : mp.keySet()){
            int frq  =  mp.get(key);
            pq.add(new pair(key, frq));
            if(pq.size()>k) pq.remove();
        }




    }
    
}
