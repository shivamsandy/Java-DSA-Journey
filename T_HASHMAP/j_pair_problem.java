/*
 *    you are  n  distinct pairs .eachh pairs is  numbered from 1 to n
 * all there pairs are put in the bag.
 * 
 *  "you need to pairs of this number has been already been taken out of the bag  or not
 *  if not then put put the current number on the table "
 * 
 * print the MAX NUMBER that were on the table at the same 
 * 
 */

import java.util.HashSet;

public class j_pair_problem {
    public static int maxNumberOnTable(int bag[]){
        HashSet<Integer> table = new HashSet<>();
        int max  =0;
        for(int i =0;i<bag.length;i++){
            int num = bag[i];
            if(table.contains(num)){
                table.remove(num);
            }else{
                table.add(num);
                max=Math.max(max,table.size());
            }
        }



        return max;
    }


    public static void main(String[] args) {
        System.out.println("pair problem on the table");

        int num[] = { 2,1,1,3,2,3};
        System.out.println(maxNumberOnTable(num));
    }
    
}
