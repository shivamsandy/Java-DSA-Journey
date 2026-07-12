public class d_all {
    public static void main(String[] args) {
        System.out.println("\n\n\t ALL__");


    c_student s1 =  new c_student();  //  new object in c_student class
    s1.name = "komal";
    s1.rno = 2;
    s1.percentage =  456;
    
    System.out.println(s1.name);
    System.out.println(s1.rno);
    System.out.print("girl_Friend = ");
    System.out.println(s1.getgirl_friend());  //  using getter functions 
    System.out.println(s1.getmobile_no());

    s1.setgirl_Friend("single ");  // setting new girlfriend name 
    System.out.println(s1.getgirl_friend());

    System.out.println("\n\t constructor ");  // direct intalize an object
    
    c_student s2 = new c_student("alok",66,78.77);  // with constructor

    System.out.print("name = ");
    System.out.println(s2.name);
    System.out.println(s2.rno);
    System.out.println(s2.percentage);

    System.out.println(s1.college_Name);
    System.out.println(s2.college_Name+"\n");
    
    System.out.println(s1.total_Students);   // not decleare through constructor
    
    c_student s3 =new c_student("kaif",7,99);
    c_student s4 = new c_student("ram",1,56);
    System.out.println(s2.total_Students);
    System.out.println(s3.total_Students);
    System.out.println(s4.total_Students);



    System.out.println();

    System.out.println(" the end ");

    System.out.println();



    }
    
}
