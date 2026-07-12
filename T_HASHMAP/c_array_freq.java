
/* for this array   must  be soted */


public class c_array_freq{
    public static void main(String[] args) {
        int arr[] = {1,1,2,5,1,4,4};
        int max_count  =0 ,
        count= 1;
        int max_feq = arr[0];

        for(int i=0;i<arr.length-1;i++){
            if(arr[i] ==arr[i+1]){
                count++;
            }else{
                count =1;
            }
            if(count >max_count){
                max_count = count;
                max_feq =arr[i];
            }
        }

        
        System.out.println(" number ="+max_feq);
        System.out.println(" max freq ="+max_count);
        



    }
    
}
