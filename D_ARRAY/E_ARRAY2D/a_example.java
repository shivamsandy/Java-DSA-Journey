public class a_example {



    void multi_array(){          //  METHODS
        int[][] arr_1 =  new int[5][3];


        int arr[][] = {{12,2},{33,45},{55,66}};
        System.out.println();
        System.out.print(arr[0][0]);
        System.out.println("  "+arr[0][1]);
        System.out.println();
        System.out.print(arr[1][0]);
        System.out.println("  "+arr[1][1]);
        System.out.println();

        System.out.print(arr[2][0]);
        System.out.println("  "+arr[2][1]);


        arr_1[0][0] =1000;
        System.out.println(arr_1[0][0]);
    }

    public static void main(String[] args) {
        System.out.println("\n\t 2D -- array");
        a_example obj = new a_example();
        obj.multi_array();    // CALLING A METHODS

    }
    
}
