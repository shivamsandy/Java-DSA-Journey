/*
 *      THE STRING SHOULD BE COMPRESSED SUCH THAT consecutive
 * duplicates of characters are replaced with the character and followed by the number of consecutive duplicates
 *      
 * 
 *              EX = aaabbbbccddde
 *            output = a3b4c2d3e
 * 
 *      
 */

public class Compressed_string {
    public static void main(String[] args) {
        String str ="aaabbbbcdddee";
        int count =1;
        String ans = ""+ str.charAt(0);

        for(int i=1;i<str.length();i++){
            char current =str.charAt(i);
            char past  = str.charAt(i-1);
            if(current==past){
                count++;
            }else{
                 if(count>1) ans +=count;
                 count =1;
                 ans +=current;
                }
            }
            
        if(count>1) ans +=count;


        System.out.println("  \n"+str);
 
        System.out.println();

        System.out.println(ans);

        
    }
    
}
