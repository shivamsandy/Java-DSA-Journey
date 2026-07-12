


public class human {
     int age;
    String name ;
    int salary;
    Boolean married;
    static long population;
    human(int age ,String name ,int salary ,Boolean married){ // cons
            this.age =age;
            this.name =name ;
            this.salary =salary;
            this.married =married;
            human.population +=1;
        }
        human(){  //def cons

        }


        static void message(){
                System.out.println("its 11 PM");
        }



     
}