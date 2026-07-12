
// package F_ARRAY_LIST;


import java.util.ArrayList;
import java.util.Collections;
public class reverse {
   
    static void reverseList(ArrayList<Integer> xyz){
        int i=0,j =xyz.size()-1;
        while(i<j){
            Integer temp = Integer.valueOf(xyz.get(i));
            xyz.set(i,xyz.get(j));
            xyz.set(j,temp);


            i++;
            j--;
        }  
    }
    public static void main(String[] args) {
        ArrayList<Integer> xyz = new ArrayList<>();       // xyz is  ARRAYLIST 
        xyz.add(2);
        xyz.add(7);
        xyz.add(745);
        xyz.add(9);
        xyz.add(6);
        System.out.println("original xyz "+xyz);
        System.out.println();
        reverseList(xyz);
        System.out.println("reversed xyz"+ xyz);
        System.out.println();
        System.out.println("reverseing through  collection class");
        Collections.reverse(xyz);
3
        System.out.println(xyz);

        // sorting an arraylist
        System.out.println();

        System.out.println("sort arraylist");
        Collections.sort(xyz);
        System.out.println(xyz);

        Collections.sort(xyz, Collections.reverseOrder());
        System.out.println("decending order "+xyz);
        
        
    }
}
