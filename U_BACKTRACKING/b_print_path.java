// package U_BACKTRACKING;

//  2 DIRECTION MAZE PATH    print path 


public class b_print_path {
      public static void main(String[] args) {
        System.out.println("\nmaze path problem \n");
        int rows  =3;
        int colm = 3;


  maze_path(1,1,rows,colm ,"");

  int x  = a_maze_path.maze_path(1,1, rows, colm); //  no of paths
  System.out.println(x);




    }
     static void maze_path(int sr,int sc, int er ,int ec ,String s){

        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        // on going right

        maze_path(sr,sc+1,er,ec,s+"R");

        // on going down
        maze_path(sr+1,sc,er,ec,s+"D");

            



        
    }
    
}
