
/*
 *  "FIND THE MINIMUM NO OF BRACKET THAT WE NEED 
 *   TO REMOVE/Reverse  TO MAKE THE GIVEN BRACKET SEQUENCED TO BE BALANCED"
 * 
 * 
 * 
 * */




//  Step 1: Agar sequence ki length odd hai, toh usse balanced banana impossible hai, isliye -1 return karta hai.

// Step 2: Agar bracket opening { hai, toh push karenge stack mein. Agar closing } hai aur matching { hai stack ke top pe, toh pop karenge (matlab match mil gaya).

//     Step 3: Baad mein remaining unmatched opening { aur closing } ko count karke minimum reversals ka calculation karte hain.

import java.util.Scanner;
import java.util.Stack;

public class K_minimum_bracket {

    public static int count_rev(String str) {
        
        int n = str.length();

        if (n % 2 != 0) {
            return -1;
        }
        Stack<Character> st = new Stack<>();
         

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '{') {
                st.push(ch);
            } else {
                if (!st.isEmpty() && st.peek() == '{') {
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }

        int open = 0, close = 0;
        while (!st.isEmpty()) {
            if (st.pop() == '{') {
                open++;
            } else {
                close++;
            }
        }

        return (int) (Math.ceil(open / 2.0) + Math.ceil(close / 2.0));
    }

    public static void main(String[] args) {
        System.out.println("\n\n Enter bracket sequence: ");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int result = count_rev(s);
        if (result == -1) {
            System.out.println("Cannot balance the brackets (odd length).");
        } else {
            System.out.println("Minimum brackets to remove: " + result);
        }
    }
}
