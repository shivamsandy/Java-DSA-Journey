

/*
 * 
 *   INFIX TO  POSTFIX   by using stack  
 * 
 */

import java.util.Stack;

public class V_infix_to_postfix {
    public static void main(String[] args) {
        System.out.println("\n\n INFIX  ---  POSTFIX  \n\n");
        String infix  =  "9-(5+3)*4/6";


        System.out.print("INFIX  : ");
        System.out.println(infix);

        Stack<String >  val  = new Stack<>();
        Stack<Character>  op  = new Stack<>();

        for(int i  =0;i<infix.length();i++){
            char  ch =  infix.charAt(i);
            int ascii  = (int)ch;
            if(ascii>=48 && ascii<=57){
                String s  = ""+ch;
                val.push(s);
            }
            else if(op.size() == 0 || ch =='(' || op.peek() == '(') op.push(ch);
            else if(ch ==')'){
                while(op.peek() !='('){
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char  o  = op.pop();
                    String x  =  v1+v2+o;
                    val.push(x);
                } op.pop();
            }
            //  now check pariority 
              else{
                    if(ch=='+' || ch =='-'){
                         String v2  = val.pop();
                        String v1  =  val.pop();
                        char o  =  op.pop();
                        String t  =  v1+v2+o;
                        val.push(t);
                        op.push(ch);

                    }
                    if( ch=='*' || ch =='/'){
                        if(op.peek() =='*' || op.peek() =='/'){
                            String v2  = val.pop();
                            String v1  =  val.pop();
                            char o  =  op.pop();
                            String t  =  v1+v2+o;
                            val.push(t);
                            op.push(ch);
                        }
                        else op.push(ch);        
                    }
                }
        }
        while(val.size()>1){
            String v2  = val.pop();
            String v1  =  val.pop();
            char  o  = op.pop();
            String  t =  v1+v2+o ;
            val.push(t);
          
        }

        System.out.print("postfix : ");
        System.out.println(val.peek());


        
























    }
    
}
