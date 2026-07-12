
//  print all path  possible by rat in 4 direction from start to  destination



  class c_rat_maze_path {

    public static void main(String[] args) {
        System.out.println("\nRAT path\n");

        int rows =3;
        int colm =3;
        boolean[][] is_visited  =  new boolean[rows][colm];

        maze_path(0,0,rows-1,colm-1," ",is_visited);




    }
    static void maze_path(int sr,int sc,int er,int ec,String s ,boolean[][] is_visited){
        if(sr<0 || sc<0)  return;
        if(sr>er || sc>ec) return;
        if(is_visited[sr][sc]==true) return; // very important

        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }

        is_visited[sr][sc]=true;

        // on going right
        maze_path(sr,sc+1,er,ec,s+"R",is_visited);

        // on going down
        maze_path(sr+1,sc,er,ec,s+"D",is_visited);
        
        //on going left
        maze_path(sr,sc-1,er,ec,s+"L",is_visited);
        
        // on going up
        maze_path(sr-1,sc,er,ec,s+"U",is_visited);

        is_visited[sr][sc] =false;  // ← THIS IS BACKTRACKING!



    }
    
 }