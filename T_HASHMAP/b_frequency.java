/*      given an array  find the most frequent element in it  and its frequency


 * 
 *    arr[]   =  { 1,3,2,1,4,1}
 */

import java.util.HashMap;

public class b_frequency {
    public static void main(String[] args) {
        System.out.println("\nfrequency of element \n");

        int[] arr  = {1,4,2,5,1,4,4,6,4,4,4,5};

        HashMap<Integer,Integer> freq = new HashMap<>();

        for(int el : arr){
            if(!freq.containsKey(el)){
                freq.put(el,1);
                
            }else{
                freq.put(el,freq.get(el)+1);
            }
        }

        System.out.println("\nfrequency map ");
        System.out.println(freq.entrySet());


        int mxfreq  =0 , ansKey =-1;
        for(var x : freq.entrySet()){
            if(x.getValue()>mxfreq){
                mxfreq = x.getValue();
                ansKey = x.getKey();
            }
        }
        System.out.printf("%d is occurring %d times ",ansKey,mxfreq);

        System.out.println("\n");

        int MXFREQ =0 ,ANSKEY  =-1;
        for(var key : freq.keySet()){
            if(freq.get(key)>MXFREQ){
                MXFREQ = freq.get(key);
                ANSKEY = key;
            }
        }
         System.out.printf("%d is occurring %d times ",ANSKEY,MXFREQ);


 


    }
    
}
