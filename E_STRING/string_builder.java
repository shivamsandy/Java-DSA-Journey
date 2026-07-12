public class string_builder {
    public static void main(String[] args) {


        System.out.println("\n string builder \n");


        StringBuilder str = new StringBuilder("hii ");

        str.append("shivam");
        // str.setCharAt(4, 'v');



        System.out.println(str);

        str.insert(2, 'r');

        System.out.println(str);



        str.reverse();
        System.out.println(str);



        
    }
    
}
