import java.util.HashMap;
import java.util.Map;

public class D_map_interface {
    public static void main(String[] args) {
        System.out.println("\n");



        Map<Integer,String> mp  =  new  HashMap<>();
        mp.put(1,"shreya" );
        mp.put(3,"divya" );
        System.out.println(mp);
        mp.put(2,"radha" );
        mp.put(4,"shagun" );


        System.out.println(mp.containsKey(6));
        System.out.println(mp.containsValue("radha"));

        
        
        mp.put(1, "rekha");  //  ths will overwrite
        mp.putIfAbsent(1,"kanika" );  //  this will not
        
        System.out.println(mp);
        
        
        
        
        System.out.println(mp.get(4));
        System.out.println(mp.entrySet());
        System.out.println(mp.keySet());
        System.out.println(mp.values());

        // w e can iterate over  the keys and crossponding values
        
        for(String x : mp.values()){
            System.out.println(x);
        }
        
    }
    
}
