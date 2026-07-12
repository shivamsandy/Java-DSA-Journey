import java.util.HashMap;
import java.util.Map;

public class a_strt {

   static void Hashmap(){

        HashMap<String , Integer> mp  =  new HashMap<>();
        mp.put("akash", 21);
        mp.put("yash", 16);
        mp.put("soham", 67);
        mp.put("ram",166);
        mp.put("KANHA",45);
        System.out.println(mp.get("ram"));
        mp.put("ram",1000); // changing / updating

        System.out.println(mp.get("ram"));
        System.out.println(mp.get("rahul")); // return null if key is not  present 
        System.out.println("\n");
        
        mp.remove("yash"); //  remove key 
        System.out.println(mp);
        // check if key  exits in the map  
        System.out.println(mp.containsKey("yash"));
        System.out.println(mp.containsKey("ram"));

        // ading a new element  only if  doesn't exits
        mp.putIfAbsent("aksah",890);

        //  get all  keys in the  hashmap
        System.out.println(mp.keySet());
        
        //  get all the key-val in the hashmap
        System.out.println(mp.values());

        // get all entries in the hashmap
        System.out.println("\n"+mp.entrySet());

        // traversing all entries in hashmap --  multiple method  
         for(String key : mp.keySet()){  // trveraversing over key set 
            System.out.printf( "Age of  %s is %d\n",key,mp.get(key));
         }
         System.out.println();

         for(Map.Entry<String,Integer>  e : mp.entrySet()){
            System.out.printf("age  of %s  is %d\n",e.getKey(),e.getValue());
         }

         System.out.println();
           
         for(var e :mp.entrySet()){   // this is best to use
            System.out.printf("age  of %s  is %d\n",e.getKey(),e.getValue());
         }
         
 


         





    } 
    public static void main(String[] args) {


        System.out.println("\n\n HASHMAP  \n");

         Hashmap();

















    }
    
}
