/*
 * 
 * 
 * 
 * 
 *   do conversion  from  prefix to  infix 
 */

import java.util.Stack;

public class X_03_postfix_to_infix {
    public static void main(String[] args) {
        

        System.out.println("\n\nPREFIX  TO infix  ");

        String postfix  = "953+4*6/-";
        Stack <String> val  =  new Stack<>();
        for(int i=0;i<postfix.length();i++){
            char ch  =  postfix.charAt(i);
            int ascii  = (int)ch;
            if(ascii>=48 && ascii<=57){
                val.push(ch+" ");
            }else{
                String v2  =  val.pop();
                String v1  =  val.pop();
               char op = ch;
               //v1 op v2
                String t  = "(" + v1 + op + v2 + ")";
                val.push(t);

            }
        }


        System.out.println("postfix = "+ postfix);
        System.out.println("infix  = "+val.peek());



    }
    
}
