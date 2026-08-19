//*     921 leetcode     */

import java.util.Stack;

public class L_add_min_bracket {
    public static void main(String[] args) {
        

        String s  = "(((";
        Stack<Character> st  =  new Stack<>();
        
        for(int i=0;i<s.length();i++){
            char ch   =  s.charAt(i);
            if(ch =='('){
                st.push(ch);
            }else if(!st.isEmpty() &&st.peek()== '('){
                st.pop();
            }else{
                st.push(ch);
            }
        }

        System.out.println(st.size());




    }
    
}
