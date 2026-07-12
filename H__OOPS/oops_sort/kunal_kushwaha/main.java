public class main {


    public static void main(String[] args) {

        human kunal = new human(12, "kunal", 3456, true);
        human sandy = new human(15, "sandy", 3456, true);

        System.out.println("kunal  age is  "+kunal.age);
        System.out.println("sandy  age is  "+sandy.age);

        System.out.println(human.population);

        main obj =new main();//  to call a non static method from the static on e
        // we need to create an object
        obj.greating();


        
    }
    void greating(){
        System.out.println("have a nice day");

    }
    
}
