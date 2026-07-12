/*
   GIVEN A STRING  RETURN  THE NUMBER OF PALINDROMIC SUBSTRING

                IN THE GIVEN   S_TRING


*/

import java.util.Scanner;

public class sub_string_palindrome {

    public static boolean IS_palindrome(String str){

    
         int i =0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i) != str.charAt(j)){
                
                return false;
            }
            i++;
            j--;
        }
         
        return true;    
    }
    public static void main(String[] args) {
        System.out.println("\n sub_string_palindrome\n\n");

        Scanner sc  = new Scanner(System.in);


        // String str =sc.next();
        String str  = "abcba";
        System.out.println("String = "+str);

        int count =0;

        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                if(IS_palindrome(str.substring(i,j)) ==true){

                    System.out.println(str.substring(i,j)+" ");
                    count++;
                }
            }
        }
        System.out.println("\nno of palindromic sub string ="+count);



    }
    
}
