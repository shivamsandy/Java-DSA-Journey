//   using recursion 

//  2 DIRECTION MAZE PATH COUNT NO . OF PATH




public class a_maze_path {
    public static void main(String[] args) {
        System.out.println("\n rat maze path problem \n");
        int rows  =3;
        int colm = 3;

        int count  = maze_path(1,1,rows,colm);
        
        System.out.println("No of path  = "+count);

    }
     static int maze_path(int sr,int sc, int er ,int ec){

        if(sr>er || sc >ec) return 0;
        if(sr==er && sc==ec) return 1;

        int downways =  maze_path(sr+1, sc, er, ec);
        int rightways  = maze_path(sr, sc+1, er, ec);

        
        int total_ways  = downways + rightways;

        return total_ways;
     }
}
