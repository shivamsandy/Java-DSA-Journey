import java.util.Stack;

public class X_02_postfix_to_prefix{
    public static void main(String[] args) {
          String postfix  = "953+4*6/-";
        Stack< String>  val  =  new Stack<>();
        for(int i  =0;i<postfix.length();i++){
            char ch =  postfix.charAt(i);
            int ascii   =  (int)ch;
            if(ascii >=48 && ascii<=57){
                String s  = ""+ch;
                val.push(s);
            }
            else{
               String v2  = val.pop();   //  peek is v2 
                String v1 = val.pop();
                char o  = ch;
                if(ch=='+')val.push(o+v1+v2);
                if(ch=='-')val.push(o+v1+v2);
                if(ch=='*')val.push(o+v1+v2);
                if(ch=='/')val.push(o+v1+v2);
            }
 

            
        }

        System.out.print("\n\npostfix  = "+postfix);

        System.out.println("\nprefiix = "+val.peek());

        // prefix = -9/*+5346




        





    }
}