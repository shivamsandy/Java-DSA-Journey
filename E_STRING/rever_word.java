/*
 * 
 * 
 *  reverse each word 
 * 
 *      ex = i am an educator
 *      output = i ma na rotacude
 */

public class rever_word {
    public static void main(String[] args) {

        String str = "i am an educator";

        String ans  ="";

        
        StringBuilder conatainer  =  new StringBuilder();

        for(int i =0;i<str.length();i++){
            char ch = str.charAt(i);

            if(ch != ' '){
                conatainer.append(ch);
            }else{
                 conatainer.reverse();
                 ans+=conatainer;
                 ans+=" ";
                 conatainer =new StringBuilder("");
            }
            
        }


        conatainer.reverse();
        ans+=conatainer;

        System.out.println("\n"+str);

        System.out.println();

        System.out.println(ans);
 

 
        
    }
}
