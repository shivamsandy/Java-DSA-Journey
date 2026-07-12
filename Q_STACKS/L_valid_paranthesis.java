
/*
 *     A valid paranthesis for combined threee  brackets
 * 
 * 
 * 
 */


import java.util.Scanner;
import java.util.Stack;

public class L_valid_paranthesis {
    public static boolean valid_paranthesis(String str){

        int n  = str.length();
        if(n%2!=0){
            return false;
        }
        Stack<Character> st =  new Stack<>();
        for(int  i =0 ;i<n;i++){
            char ch =  str.charAt(i);
            if(ch =='(' || ch == '['|| ch =='{'){
                st.push(ch);
            }
            else{
                if(st.isEmpty()) return false;

                char  top =  st.peek();

                if(ch==')' &&  top  !='('){
                    return false;
                    } else if(ch==']' &&  top  !='['){
                     return false;
                    }
                    else if(ch=='}' &&  top  !='{'){
                    return false;
                } else{
                    st.pop();
                }
            }
        }
            
        
        return (st.size()==0);
    }


    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        
        System.out.print("\n\nenter bracket : ");
        String s  =  sc.nextLine();
        System.out.println("\n"+valid_paranthesis(s));
        




    }
    
}
