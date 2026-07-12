// package H_OOPS.kunal_kushwaha;

public class basic {

    static class student{
        int roll;
        String name;
        float marks;
        final int admission_n0 =1;

        student(int roll,String name ,float marks){ // 
            this.roll =roll;
            this.name= name;
            this.marks =marks;

        }
        student(){
            this.roll =0;
            this.name = "unknown";
            this.marks = 0;
             


        }  // default constructor


        //functions
        void greet(){
            System.out.println("my name is "+this.name);
        }
        void changename(String newName){
            name =newName;
        }


    }

    public static void main(String[] args) {

        student sandy  = new student();
        System.out.println(sandy);

        sandy.name ="shivam";
        sandy.roll = 1;
        sandy.marks =99;
        // sandy.salary  =78888;


        System.out.println("roll = "+sandy.roll);
        System.out.println("name = " +sandy.name);
        System.out.println("marks = " +sandy.marks);

        sandy.greet();
        sandy.changename("king");
        System.out.println(sandy.name);
        // sandy.admission_n0 =56;





        student women  = new student();

        System.out.println(women.marks);
        
        A obj1 =new A("vinod");

        // for(int i =0;i < 100000000; i++){
        //     obj1 =new A("xyz");
        // }
        
        System.out.println(obj1);








        


    }
   static  class Address {
        String name ;
        String city;
        String country;
    }

    static class A{
        final int num  =10;
        String name ;
        public A(String name){
            System.out.println("object is created");
            this.name =name;
        }
        A(){}

        @Override
        protected void finalize() throws Throwable {
            // TODO Auto-generated method stub
            System.out.println("object is distroyed");
            // super.finalize();
        }
    }
    
}
