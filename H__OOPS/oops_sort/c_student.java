package oops_sort;

public class c_student {   // class
    public String name ;
    public int rno;
    public double percentage ;
    final String college_Name = "HIT";  // for finalise answer   for all class 
    private String girl_Friend =  " dtdg  ";
    private double mobile_no =950860318 ;   // using long we add L in last of digit 
    static int total_Students;


    public String getgirl_friend(){   //  gettters
        return girl_Friend;
    }
    public double getmobile_no(){
        return mobile_no;
    }


    public void setgirl_Friend(String  girl_Friend){
        this.girl_Friend = girl_Friend;  //   for similar variable name 
    }
    
    public c_student(){   //  default constructor

    }
    public c_student(String name,int rno,double per ){   //  constructor
        this.name= name;
        this.rno=rno;
        percentage = per;
        total_Students++;


        
    }
 
}
