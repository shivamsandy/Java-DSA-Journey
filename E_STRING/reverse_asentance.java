
/*
 *   REVERSE A SENTANCE  // NOT EACH WORD
 * 
 *           EX  =   I LIKE TO RIDE CAR
 *              OUTPUT  = CAR RIDE TO LIKE I 
 * 
 * 
 */

import java.util.Scanner;

public class reverse_asentance {
    public static void main(String[] args) {
        
        Scanner sc  =  new Scanner(System.in);

        String str =  "I LIKE TO RIDE CAR"; 
        System.out.println("\n"+str);

        String[] word  =  str.trim().split(" ");
        
        StringBuilder rev = new StringBuilder();
        for(int i =word.length-1;i>=0;i--){

            rev.append(word[i]);
            if(i !=0){

                rev.append(" ");
            }
        }

        System.out.print(rev+"\n");

        




    }

}
