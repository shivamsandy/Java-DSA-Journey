public class Box {
    double l;
    double h;
    double w;
    Box(){
        this.l =-1;
        this.h =-1;
        this.w =-1;

    }
    //cube
    Box(double side){
        this.w =side;
        this.h =side;
        this.l =side;
    }
    Box(double l,double h,double w){
        this.l =l;
        this.h =h;
        this.w =w;
    }

    public void information(){
        System.out.println("running the box");
    }







    
    
}
