
/* 
 

        declare an arraylist  add elements to it
        display the list  
        delete the third element

        display the final   list  
        


 */



import java.util.ArrayList;

public class question  {
    public static void main(String[] args) {
        System.out.println("question  \n");

        ArrayList<Integer> arr =  new ArrayList<>();
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(7);

        System.out.println(arr);

        arr.remove(2);
        System.out.println(arr);


    }
    
}
