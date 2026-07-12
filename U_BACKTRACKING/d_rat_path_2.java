 
/*
 RAT maze_path problem with Obstacle means something,
  that blocks the path or prevents movement.

  rat can move forwar,downward ,leftward ,upward

  in maze matrix dead block is denoted by zero and active is denoted by 1 .


 */
    
 

class d_rat_path_2 {
    public static void main(String[] args) {
        System.out.println("\nRAT maze_path\n");

        int rows  =3;
        int colm  =4;
        int maze[][] = {
            {1,0,1,1},
            {1,1,1,1},
            {1,1,0,1},
            
        };

        maze_path(0,0,rows-1,colm-1,"",maze);

    }
    static void maze_path(int sr,int sc,int er,int ec,String s,int[][] maze){
         if(sr<0 || sc<0)  return;

        if(sr>er || sc>ec) return;
         

        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }

        if(maze[sr][sc]==0)return;

        if(maze[sr][sc]==-1)return;
        
        maze[sr][sc]=-1;

    

        // on going right
        maze_path(sr,sc+1,er,ec,s+"R",maze);

        // on going down
        maze_path(sr+1,sc,er,ec,s+"D",maze);

        // on going left
        maze_path(sr,sc-1,er,ec,s+"L",maze);
        
        // on going up
        maze_path(sr-1,sc,er,ec,s+"U",maze);
        
        maze[sr][sc]=1;  //  backtrack to again at the point of choice path



        
    }

    
}
