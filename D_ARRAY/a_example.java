import java.util.Scanner;
import input.e_taking_input;
public class a_example {



    void demoArray(){   //    METHOD 

        int ages[] = new int[3];
        float[] weights = new float[3];
        String[] names =  new String[3];
        ages[0]= 1;
        ages[1]= 2;
        ages[2]= 5;
        // ages[5]= 10;    // out of bound  ERROR 

        weights[0]= 70;
        weights[1]= 38;
        weights[2]= 33;

        String[] namm ={"rahul","raj" ,"aradhya", "roy"};



        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println();
        System.out.println(namm[0]);
        System.out.println(namm[1]);
        System.out.println(namm[2]);

        System.out.println();
        System.out.println(ages.length);
        System.out.println(weights.length);
        System.out.println(namm.length);

    }
    public static void main(String[] args) {
        System.out.println("\n\t ARRAY \n");

        a_example obj = new a_example();
        obj.demoArray();
        Scanner sc  = new Scanner(System.in);



        System.out.println("size : ");
        int x  = sc.nextInt();
        int arr[] =  new int [x];
        e_taking_input.taking_input(arr,sc);


    }
    
}
