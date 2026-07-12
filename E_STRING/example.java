// public package E_STRING;
import java.util.Scanner;
class example {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("\n");
        
        String  name  ="SHIV";

        String deprt ="  CSE-AIML097";

        System.out.println(name);
        System.out.println(name.length()); //  length of string

        // char[]  xyz  = new char[10];

        // System.out.print("word = ");
        // String s  =     sc.next();
        // System.out.println(s);
        // System.out.println();

        // sc.nextLine();
        
        // System.out.print("line = ");
        // String sy  = sc.nextLine();
        // System.out.println(sy);

        // char ch  =  name.charAt(3);
        // System.out.println(ch);
      
        // int xy  =  name.indexOf('A');
        // System.out.println(xy);

        // System.out.println(deprt);

        // System.out.println(name.compareTo(deprt)); // give +ve value bcoz ASCII(S)>ASCII(C)

        // System.out.println(name.contains("SH"));

        // System.out.println(name.toLowerCase());
        // System.out.println(name.toUpperCase());

        // String s3= name.concat(deprt);
         
        // System.out.println(name.concat(deprt));

        for(int i  =0;i<name.length();i++){
            for(int j=i+1;j<=name.length();j++){
                System.out.print(name.substring(i, j)+" ");
            }
        }



        
        
    }
}   