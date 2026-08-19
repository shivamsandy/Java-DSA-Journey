

// min stack  means -- finding the mininmumm value in the stack  
                //   after an operation

// ERROR 




import java.util.Stack;

public static class Q_min_stack {
    Stack<Integer>  mainStack  =  new Stack<>();
    Stack<Integer>  MIN_Stack  =  new Stack<>();

    void push(int val){
        if(mainStack.isEmpty()){
            mainStack.push(val);
            MIN_Stack.push(val);
         
        }else{
            mainStack.push(val);
            if(val<=MIN_Stack.peek()){
                MIN_Stack.push(val);
            }
        }
    
    int pop(){
        if(mainStack.isEmpty()){
            System.out.println("stack is empty ");
            return -1;
        }else{
            mainStack.pop();
            MIN_Stack.pop();
        }
        return mainStack.peek();
    }
    int getMin(){
        if(mainStack.isEmpty()){
            System.out.println("stack is empty");
        }
        return MIN_Stack.peek();
    }





    public static void main(String[] args) {

        Q_min_stack minStack = new Q_min_stack();  //  object 
        minStack.push(5);
        minStack.push(2);
        minStack.push(10);
        minStack.push(1);

        System.out.println("Minimum element: " + minStack.getMin()); // Output: 1
        minStack.pop();
        System.out.println("Minimum element after pop: " + minStack.getMin()); // Output: 2
    }
}