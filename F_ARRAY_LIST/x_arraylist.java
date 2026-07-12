import java.util.ArrayList;
public class x_arraylist{
    
    
    public static void main(String[] args) {
        System.out.println();

        System.out.print("\n\t ARRAY_LIST\n");
        
        // ArrayList<Boolean> l2 = new ArrayList<>();
        
        ArrayList<Integer> arr1 = new ArrayList<>();  // it create a array list name arr1
        
        arr1.add(5);
        arr1.add(6);
        arr1.add(7);
        arr1.add(8);
        arr1.add(20);
        arr1.add(2,4);

        System.out.println(arr1.get(0));
        System.out.println(arr1.get(1));
        System.out.println(arr1.get(2));
        System.out.println(arr1.get(3));
        System.out.println("print direct "+arr1);  //  this     will directly print an arraylist


         
        System.out.println();
        System.out.println();

        for(int i=0 ;i<arr1.size();i++){
            System.out.println(arr1.get(i));
        }
        
        // modifying elements at index 1 ;
        arr1.set(1,1000);
        System.out.println();

        for(int i=0 ;i<arr1.size();i++){
            System.out.print(arr1.get(i)+"  ");
        }
        System.out.println();
        System.out.println();
        //  removing an element at index 1;

        arr1.remove(1);
        for(int i=0;i<arr1.size();i++){
            System.out.println(arr1.get(i));
        }
        System.out.println();

        // removing an elemnts e;
        arr1.remove(Integer.valueOf(8));
        for(int i=0 ;i<arr1.size();i++){
            System.out.println(arr1.get(i));
    }
    //     System.out.println();

        // checking if an element exists
        boolean ans  =  arr1.contains(Integer.valueOf(7));
        boolean ans1  =  arr1.contains(Integer.valueOf(100));
        System.out.println(ans);
        System.out.println(ans1);
        System.out.println("\n");
        // if you don't specify the class,you can put anythings inside arr1;
        
        
        ArrayList l = new ArrayList<>();
        
        l.add("pqres");

        l.add(1);

        l.add(true);

        System.out.println(l);

        System.out.println();
        System.out.println();

    System.out.println(arr1);
        System.out.println("size "+arr1.size());
    }
    
}
