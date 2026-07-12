package oops_sort;
public class e_fraction {   //  file class

    public static int gcd(int num,int den){   //  function
        int min = Math.min(num,den);
        for(int i=min;i<=1;i--){
            if(num%i==0 && den%i==0) return i;
        }
        return min;
    }

    public static class fraction{  //CLASS 
        int num;
        int den;
        public fraction(){

        }
        public fraction(int num, int den){    //   constructor
            this.num = num; 
            this.den = den; 
            simplify();   //  for simplify fraction at intialization
        }
        public void simplify(){   //  function
        int hcf = gcd(num,den);
        num /=hcf;
        den /=hcf;

        }
    }
    
    public static void main(String[] args) {
        System.out.println("\n\t Fraction");

        fraction f1 = new fraction();
        f1.num =3;
        f1.den = 7;
        System.out.println(f1.num+"/"+f1.den);

        fraction f2 = new fraction(4,20);
        System.out.println(f2.num+"/"+f2.den);  // before 

        // f2.simplify();  //     function 

        System.out.println(f2.num+"/"+f2.den); // after 


    }
    
}
