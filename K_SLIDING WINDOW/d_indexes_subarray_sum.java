import java.util.ArrayList;
import java.util.HashMap;

public class d_indexes_subarray_sum { // GFG
    public static void main(String[] args) {
        int arr[]  = { 1, 2, 3, 7, 5};
        int target  =  12;

        int sum  =0;
        HashMap<Integer,Integer> map  =  new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        map.put(0,-1);

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            int com =sum - target;
            if(map.containsKey(com)){

                int start = map.get(com) + 1;
                int end = i;

                list.add(start + 1);  // 1-based
                list.add(end + 1);    // 1-based

                break;
            }else{
                map.put(sum, i);
            }
        }

        System.out.println(list);








    }
    
}
