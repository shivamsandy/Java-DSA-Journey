

public class T_twin_sum {
    public static class node {
        int data;
        node next;
        node(){

        }
        node(int data){
            this.data  = data;
        }

    }

    public static class T_twin{
        node head  = null;
        node  tail  = null;

        void inser_at_end(int data){
            node temp  =new node(data);

            if(head == null){
                head =temp;
            }else{
                tail.next= temp;
            }
            tail = temp;
        }

        void display(){      //  dsiplay function under ll class
        node temp = head ;
        while(temp != null){
            System.out.print(temp.data + "  ");
            temp  = temp.next;
        }
        System.out.println();
        }




        public int twin_sum() {
            if (head == null || head.next == null) return 0;   //  base condtion  
        
            // ✅ Step 1: Find left middle using slow-fast pointer
            node slow = head;
            node fast = head;
            while (fast != null && fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
        
            // ✅ Step 2: Reverse second half
            node secondHalf = reverse_using_pointers(slow.next);
            slow.next = secondHalf; // Optional: to actually link reversed half back
            node firstHalf = head;
        
            // ✅ Step 3: Calculate max twin sum
            int maxTwinSum = 0;
            while (secondHalf != null) {
                int sum = firstHalf.data + secondHalf.data;
                maxTwinSum = Math.max(maxTwinSum, sum);
                firstHalf = firstHalf.next;
                secondHalf = secondHalf.next;
            }
        
            return maxTwinSum;
        }
        
        
    }
    public static void main(String[] args) {
        System.out.println(" \n\n\t TWIN SUM");
        T_twin obj = new T_twin();

        obj.inser_at_end(5);


        obj.inser_at_end(10);
        obj.inser_at_end(15);
        obj.inser_at_end(20);
        obj.inser_at_end(25);
        obj.inser_at_end(33);
        obj.inser_at_end(26);
        obj.display();


        int ans = obj.twin_sum();
        System.out.println("Max Twin Sum: " + ans);

        
        
    }
    public static node reverse_using_pointers(node head){
        node current = head;
        node prev  = null;
        node agla =  null;

        while(current != null){
            agla = current.next;
            current.next = prev;
            prev  = current;
            current  = agla;

        }
        return prev;
    }
    public static void display(node head){
        if(head==null){
            System.out.println();
            return;
        }
        System.out.print(head.data+" ");
        display(head.next);
    }
    
}
