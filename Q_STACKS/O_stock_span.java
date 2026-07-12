

/*
 *        STOCK SPAN PROBLEM
 *
 */

import java.util.Stack;



public  class  O_stock_span{
   public static void stock_span(int arr[]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans[i] = i + 1;
            } else {
                ans[i] = i - st.peek();
            }
            st.push(i);
        }

        for (int x : ans) {
            System.out.print(x + "  ");
        }
        System.out.println();
    }

  
  
    public static void stocl_span(int arr[]){

      int n =  arr.length;
      Stack<Integer> st  =  new Stack<>();

      int ans[] =  new int[n];
      for(int i =0;i<n;i++){

        while(!st.isEmpty() && st.peek()<=arr[i]){
          st.pop();
        }
        if(st.isEmpty()){ 
          ans[i] = 1;
        } else{
          ans[i] =  st.peek();
        }

        st.push(arr[i]);
      }

      for(int x : ans){
        System.out.print(x+"  ");
      }

    }



    public static void main(String[] args) {
        System.out.println("\n\n  STOCK SPAN PROBLEM  \n");

          int arr[]  =  { 100,80,60,70,60,75,85};

          for(int x : arr){
            System.out.print(x+"  ");
          }
      System.out.println();
      System.out.println();
    
          stock_span(arr);
        System.out.println();

    }

  }