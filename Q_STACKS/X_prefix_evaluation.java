import java.util.Stack;
/*
 * 
 *   IN PREFIX EVALUATION AND CONVERSION LOOP STRT
 *     FROM END AND V1 IS THE PEEK ELEMENT OF THE STACK  
 */

public class X_prefix_evaluation {
    public static void main(String[] args) {
        
        String prefix  = "-9/*+5346";
        Stack<Integer>  val  =  new Stack<>();
        for( int i =prefix.length()-1;i>=0;i--){
            char ch =  prefix.charAt(i);
            int ascii   =  (int)ch;
            if(ascii >=48 && ascii<=57){
                val.push(ascii-48);
            }
            else{
                int v1  = val.pop();
                int  v2 = val.pop();
                if(ch=='+')val.push(v1+v2);
                if(ch=='-')val.push(v1 - v2);
                if(ch=='*')val.push(v1*v2);
                if(ch=='/')val.push(v1/v2);
            }


            
        }

        System.out.print("\n\nprefix evaluation  is  ");

        System.out.println(val.peek());

    }
    
}
