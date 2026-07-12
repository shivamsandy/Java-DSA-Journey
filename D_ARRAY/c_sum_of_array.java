public class c_sum_of_array {  // CALSSSS


    void sumofarray(){    // METHODS
        int arr[] =  {1,2,3,4,5,6,7,8,9,10};
        int sum =0;
        for(int add : arr ){
            System.out.println(add);
            sum = sum+add;
        }
        
        System.out.println("SUM = " +sum);
        System.out.println();
    }

     
    public static void main(String[] args) { 

        
        System.out.println("\n SUM OF ARRAYS \n");
        c_sum_of_array obj =new c_sum_of_array();
        obj.sumofarray();  //  CALLING A METHOD
        
        
        String names[] =  {"ram ","sita ","radha ","krishna " };
        for(int i=0;i<names.length ;i++){
            System.out.println(names[i]);
        }
        System.out.println();
        
        int arr[] =  {1,2,3,4,5,6,7,8,9,10};
        int sum =0;
        for(int i=0;i<arr.length;i++){
            sum = sum+arr[i];   
        }
        System.out.println("SUM = "+ sum);
        
        
    }
    
}


