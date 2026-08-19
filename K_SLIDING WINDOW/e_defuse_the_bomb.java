public class e_defuse_the_bomb {
    public static void main(String[] args) {
        
        int arr[] ={5,7,1,4};
        int k  =3;

        int sum =0;
        int y =0;
        // for(int x:arr){
        //     sum+=x;
        // }

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(i==k){
                sum -= arr[i-k];
                arr[y++]=sum;
            }
        }
        
        
















    }
    
}
 