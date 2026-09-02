public class f_max_sum_circular_array {
    public static void main(String[] args) {
        
        int arr[] = { 1,2,-3,-2,6};

        int curr_sum=arr[0];
        int min_sum =  arr[0];
        int total_sum =arr[0];

        for(int i =1;i<arr.length;i++){

            total_sum +=arr[i];

     
            curr_sum = Math.min(arr[i], curr_sum + arr[i]);


            min_sum =Math.min(min_sum, curr_sum);

        }


        System.out.println(total_sum -min_sum);


    }

    
}
