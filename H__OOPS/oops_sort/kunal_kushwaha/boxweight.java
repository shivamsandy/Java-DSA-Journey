public class boxweight extends Box {
    double weight;


    public boxweight(double weight){
        this.weight =-1;
    }
    public boxweight(){

    }

    
    public boxweight(double l, double h,double w,double weight){
        super(l,h,w);
        this.weight =weight;
    }


    
}
