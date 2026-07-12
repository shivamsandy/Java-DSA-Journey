import java.util.*;

public class a_array_sum {


    static float taking_input(float arr[], Scanner sc){
        float float_sum =0;
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextFloat();
            float_sum += arr[i];
        }
        return float_sum;
    }




    public static void main(String[] args) {
        System.out.println();

        System.out.println();
        float marks[] = new float[5];
        Scanner sc  =  new Scanner(System.in);
        System.out.println("enter your elements ___");
        

        System.out.println("sum = "+taking_input(marks, sc));








        // for(int i=0;i<5;i++){
        //     marks[i] = sc.nextFloat();

        // // }

        // float float_sum =0;
        // for(int i=0;i<5;i++){
        //     float_sum +=marks[i];
        // }
        // System.out.print("sum ="+float_sum);




    }
    
}
