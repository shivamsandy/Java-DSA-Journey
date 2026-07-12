/*
    
    question  is too find all the possible combination  of string



 */


public class e_permutation {

    static void printp(String s, String t){

        if(s.equals("")){
            System.out.println(t);
            return;
        }



        for(int i=0;i<s.length();i++){
            Character ch  =s.charAt(i);

            String left  = s.substring(0, i);
            String right  = s.substring(i+1);

            String rem =  left+right;

            printp(rem, t+ch);

        }
    }


    public static void main(String[] args) {
        System.out.println("\n permutation of string \n");

        String str  =  "abc";
        printp(str,"");
    }


    
}
