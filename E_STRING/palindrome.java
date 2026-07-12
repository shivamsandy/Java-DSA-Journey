
/*

    CHECK STRING IS PALINDROME OR NOT



*/


public class palindrome {
    public static void main(String[] args) {
        System.out.println("\npalindrome\n\n");

        String str="abcfba";
        System.out.println("string ="+str);
        boolean flag =true;

        int i =0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i) != str.charAt(j)){
                // System.out.println("NOT Palindrome");
                flag =false;
                
                break;
            }
            i++;
            j--;
        }
        if(flag==true) System.out.println("palindrome");
        if(flag==false) System.out.println(" not palindrome");










    }
    
}
