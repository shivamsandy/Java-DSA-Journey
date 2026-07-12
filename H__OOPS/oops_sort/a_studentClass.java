// package H_OOPS;
public class a_studentClass {

    public static  class student {   //  calss
        public String name;
        public int rno;
        public double percentage ;  // attribute
        private String girl_friend ;     //  private attribute   in student class 
    }



    public static class Car{   // class 

        public String name ;
        public String type;
        public int  price;
    }


    
        public static void main(String[] args) {   //  main function


        System.out.println();
        System.out.println("\t OOPS__");




        student   x =   new student();  //  object
        x.name  = "shivam";
        x.rno  = 1;
        x.percentage  =  56;
        x.girl_friend ="yes";

        System.out.println();

        System.out.println(x);
        System.out.println("name = "+x.name );
        System.out.println(x.rno);
        System.out.println(x.percentage + 12);





        student y = new student();    // object
        y.name =  "rohan";
        y.rno = 2;
        y.percentage = 67;
        y.girl_friend = " nandani";

        System.out.println();
        System.out.println("name = "+y.name);
        System.out.println(y.rno);
        System.out.println(y.percentage);
        System.out.println(y.girl_friend);
        System.out.println();




        
        Car g1 = new Car();    // object  of car class
        g1.name = "aulto ";
        g1.price = 300000;
        g1.type =  "hatchback";  


        System.out.println("car =  "+g1.name );
        System.out.println(g1.price);
        System.out.println(g1.type);



        System.out.println();
        System.out.println();

        

    }
    
}  
