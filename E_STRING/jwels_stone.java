public class jwels_stone {
    public static void main(String[] args) {
        String jwels ="aA";
        String stones = "aAAbbbb";

        int count =0;

        for(int i =0;i<stones.length();i++){
            char ch  =  stones.charAt(i);
             if(jwels.length()==2){
                if(ch==jwels.charAt(0) || ch ==jwels.charAt(1)){
                count++;
                }
             }else{
                if(ch== jwels.charAt(0)){
                    count++;
                }
             }
        }
        System.out.println(count);


    }
    
}
