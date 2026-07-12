package oops_sort;

public class b_function {
    
    public static class bike {    // class 
        public String name ;
        public String type;
        public int price ;

    }
    public static void fun(bike b1){    //  function
        System.out.println(b1.name);
        System.out.println(b1.type);
        System.out.println(b1.price);
        System.out.println();
        return;
    }


    public static void main(String[] args) {   //  main function
        System.out.println();
        System.out.println("\t function \n");


        bike b1 =  new bike ();   //object 
        b1.name = "BULLET ";
        b1.type = "heavy";
        b1.price =  300000;
        bike b2 =  new bike ();
        b2.name = "HERO_HONDA";
        b2.type = "light ";
        b2.price =  120000;



        
        System.out.println("BIKE NAME AND DETAILS-----__ \n" );

        fun(b1);
        fun(b2);


        c_student xyz = new c_student();  //  class in different file 
        xyz.name = "khushi ";
        xyz.rno = 2;
        xyz.percentage = 99;
        System.out.println(xyz.name);
        System.out.println(xyz.rno);
        System.out.println(xyz.percentage);
        System.out.println();


    

    }
    
}
