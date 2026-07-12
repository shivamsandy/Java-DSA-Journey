/*
 *
 *       toggle each alphabet in a word
 *          
 *      ex = phYsicS
 *          output  =  PHySICs
 */

public class toggle{
    public static void main(String[] args) {
        System.out.println("\n toggle each alphabet in a word\n");

        StringBuilder sub  =  new StringBuilder(" phYsicS   g");

        System.out.println(sub);

        for(int i =0;i<sub.length();i++){

            char ch = sub.charAt(i);
            int ascii =(int)ch;

            boolean flag  = true;

            if(ch == ' ') continue;

            if(ascii >97) flag = false;

            if(flag == true){
                ascii +=32;
                char dh = (char)ascii;
                sub.setCharAt(i,dh);
            }else{
                 ascii -=32;
                char dh = (char)ascii;
                sub.setCharAt(i,dh);
            }

            
        }


        System.out.println(sub);







    }
}
    

