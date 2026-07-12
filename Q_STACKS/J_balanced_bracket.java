/*    
       

BALANCE   BRACKET  using satack  


 */
import java.util.Scanner;
import java.util.Stack;
public class J_balanced_bracket {
     public  static boolean Is_balanced(String str){  //  CHECK BRACKET ARE BALANCED OR NOT  

        Stack<Character> st  = new Stack<>();
        

        int n =  str.length();
        if(n%2 !=0) {
            System.out.println("odd number of bracket never balanced");
        }
        for(int i =0;i<n;i++){
            char ch  =  str.charAt(i);
            if(ch  =='('){
                st.push(ch);
            }
            else{
                if(st.size()==0) return false;
                if(st.peek()=='(') st.pop();
            }  
        }
        if(st.size()>0) return false;
        else return true;
        }
    public static void main(String[]  args  ){

        

        System.out.println("\n\n  Balanced_bracket  \n");   
        Scanner  sc  =  new Scanner(System.in);
        System.out.print("\nenter  bracket :  ");

        String  str  =  sc.nextLine();
        

        System.out.println("\n");
        if(Is_balanced(str)){
            System.out.println(Is_balanced(str)+" -- brackets are balance");
        }
        else{
            System.out.println("false -- brackets are not balance");
        }


        System.out.println("\n\n");




       
 

        
    }
    
}
