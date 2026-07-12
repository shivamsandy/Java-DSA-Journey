/*
 * 
 *   the celebrity is a person  which  is known  to everyone
 *     and he know none of them  
 * 
 * solve for n =3
 *   {{0 1 0 },
 *    {0 0 0 },
 *    {0 1 0}}
 *      
 * 
 *      m[x][y] ==0   it means  x  does not know y 
 *      m[x][y] == 1  it mean x  know  y
 * 
 */

import java.util.Scanner;
import java.util.Stack;

public class Z_THE_CELEBRITY {

    static int THE_CELEBRITY(int m[][] ,int n ){
        Stack<Integer> st =  new Stack<>();
        for(int i=0;i<n;i++){
            st.push(i);
        }
        while(st.size()>1){
            int v1 =  st.pop();
            int v2 =  st.pop();
            if(m[v1][v2]==0) st.push(v1);
            else if(m[v2][v1]==0) st.push(v2);
            if(st.size()==0) return -1;

        }
        int potential_CELEBRITY = st.pop();
        for(int i=0;i<n;i++){
            if(i==potential_CELEBRITY) continue;
            if(m[i][potential_CELEBRITY] ==0) return -1;
        }
        for(int j=0;j<n;j++){
            if(j==potential_CELEBRITY) continue;
            if(m[potential_CELEBRITY][j] ==1) return -1;
        }
        return  potential_CELEBRITY;
    }



    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);

        System.out.println("\nthe celebrity  problem ");
        System.out.print("\n\n SIZE =  ");
        int size  =  sc.nextInt();

        int[][] m  =  new int[size][size];

        for(int i  =0  ;i<size;i++){
            for(int j  =0 ;j<size ;j++){
                m[i][j] =  sc.nextInt();
            }
        }

         System.out.println("\nyour MATRIX ");
        System.out.println();
        for(int i  =0  ;i<size;i++){
            for(int j  =0 ;j<size ;j++){
                 System.out.print(m[i][j] +" ");
            }
            System.out.println();
        }


         


        System.out.println("    \nTHE CILIBRITY IS  : ");

        
        System.out.println(THE_CELEBRITY(m,size));




        sc.close();
        
    }
    
}
