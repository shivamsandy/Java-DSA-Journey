public class _rotate_String {
    public static void main(String[] args) {
        String s  =  "abc";
        String  goal = "ab";

        if(s.length()!= goal.length()){
            System.out.println("eske ander nhi hai malik");
        }

        String k  =  s+s;
        System.out.println(k);
        if(k.contains(goal)){
            System.out.println(goal);
        }else{
            System.out.println("eske ander nhi hai malik");
        }

    }
    
}
