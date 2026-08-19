/*
  given an array of integer height representing the histogram bar height ,
  where the width of each bar is 1 
  return the area of the largest rectangle in the histogram 


*/

import java.util.Stack;

public class P_HISTOGRAM{

  static int are_a_HISTOGRAM(int arr[]){
    int n  =  arr.length;
    int nse[]  =  new int[n];  // next  smaller element
    int pse[]  =  new int[n];   // previous smaller elements
    
    Stack<Integer> st  =  new Stack<>();

      
    //  for NEXT  SMALLER ELEMENTS 
    st.push(n-1);
    nse[n-1] =n;
    for(int i =n-2;i>=0;i--){

      while(st.size()>0 && arr[st.peek()] >= arr[i]){
        st.pop();
      }
      if(st.size()==0){
        nse[i] = n;   
      }else{
        nse[i] =st.peek();
      }
      st.push(i);
    }
    //  empty  the stack  
    st.clear();
    // while(st.size()!=0){
    //   st.pop();
    // }




    //  for PREVIOUS SMALLER ELEMENTS 
    st.push(0);
    pse[0]   = - 1;
    for(int i  =1;i<=n-1;i++){
      while(st.size()!=0 && arr[st.peek()] >=  arr[i]){
        st.pop();
      }
      if(st.size() ==0){
        pse[i] = -1;
      }else{
        pse[i] = st.peek();
      }
      st.push(i);
    }

    int max  = -1;
    for(int i  =0;i<n;i++){
      int area =  arr[i]*(nse[i] -pse[i]-1);
      max  =  Math.max(max,area);
    }
  return max;


  }
    public static void main(String[] args) {
        System.out.println("\n\t LARGEST RECTANGLE  HISTOGRAM ");

        int arr[]   =  { 2,1,5,6,2,3};

        System.out.println(are_a_HISTOGRAM(arr));


        
    }
}