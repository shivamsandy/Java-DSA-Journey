/*
    
     question =  given an  unsorted array  of integer num,return the length  of the longest 
     cnsecutive element sequence;


 */

import java.util.HashSet;

public class i_longest_sequece {

    public static void main(String[] args) {

        System.out.println("\nconsequtive seq\n");
        
        HashSet<Integer> st  =  new HashSet<>();

        int nums[]  = {100,4,200,1,3,2};
        int max_streak=0;

        for(int x :nums) st.add(x); // add element to hashset

        for(int num : st){
            if(!st.contains(num-1)){  // num is starting point of sequence
                int currNum  = num;
                int currStreak =1;
                while(st.contains(currNum+1)){
                    currStreak++;
                    currNum++;
                }
                max_streak = Math.max(max_streak,currStreak);
            }
        }



        System.out.println("length = "+max_streak);





    }
    
}  