import java.util.Stack;

public class X_01prefix_postfix {
    public static void main(String[] args) { 

        String infix  = "9-(5+3)*4/6";
        
        String prefix  = "-9/*+5346";
        Stack<String>  val  =  new Stack<>();
        for( int i =prefix.length()-1;i>=0;i--){
            char ch =  prefix.charAt(i);
            int ascii   =  (int)ch;
            if(ascii >=48 && ascii<=57){
                String s =""+ch;
                val.push(s);
            }
            else{
                String v1  = val.pop();
                String  v2 = val.pop();
                char o  =ch ;
                if(ch=='+')val.push(v1+v2+o);
                if(ch=='-')val.push(v1+v2+o);
                if(ch=='*')val.push(v1+v2+o);
                if(ch=='/')val.push(v1+v2+o);
            }


            
        }
        System.out.print("\n\ninfix = "+infix);

        System.out.print("\n\nprefix = "+prefix);

        System.out.print("\n\npostfix ");

        System.out.println(val.peek());

    }
    
}
