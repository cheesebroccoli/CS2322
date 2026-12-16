import java.util.ArrayList;
public class Board
{
    public int[][] board;
    ArrayList<Integer> columns = new ArrayList<>();
    ArrayList<Integer> negDiagonal = new ArrayList<>();
    ArrayList<Integer> posDiagonal = new ArrayList<>();

    public Board(int n)
    {
        board = new int[n][n];
    }

    public Board(Board b)
    {
        this.board = b.board;
    }

//      public DummyBean(DummyBean another) {
//     this.dummy = another.dummy; // you can access  
//   }

    public int boardSize()
    {
        return board.length;
    }

//a 1 means there is a queen there.
    public void setUpBoard(int[] array)
    {
        if(array.length!= boardSize())
        {
            System.out.println("invalid board input");
            return;
        }
        for(int i = 0; i<boardSize(); i++)
        {
            // if it's a partial solution, if we're not given a full board then we don't need to fill it
            if(array[i] == 0)
            {
                break;
            }
            //if there is something in the 1 position, then it goes into index 0
            board[i][array[i]-1] = 1;
           
        }
    }

//prints out the board
    public void showBoard()
    {
        for(int[]i:board)
        {
            
            System.out.print(i+": ");//REMOVE
            for(int j:i)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    } 

    //returns the board in the next position
    /**
     * @param lastRow is the lastrowINDEX, so don't put in 8 if it's 8-queen board, put in 7. It will break otherwise. I shouldn't have coded it that way but I was worried that if I went lastRow -=1 it would subtract by 2 every run.
     */
    public Board nextBoard(Board currentBoard, int lastRow)
    {
        Board newBoard = new Board(currentBoard);
        boolean fullSolution = false;
        int[][] b = newBoard.board;
        //once we're on the last row, we return the board
        if(lastRow<0)
        {
           
            return newBoard;
        }
        for(int j = currentBoard.boardSize()-1; j>-1;j--) //we go backwards to avoid the overflow error
        {
            if(b[lastRow][j]!=0) //if there's anything on this row
            {
                fullSolution = true; //there is a solution, it's not necessarily a fullSolution 
                if(j == boardSize()-1) //if on the last column, go up!
                {
                    // System.out.print()
                    nextBoard(currentBoard,lastRow-1);
                    break;
                }
                //otherwise we move the current queen right
                b[lastRow][j] = 0;
                b[lastRow][j+1] = 1;
            }
        
        }
        //if it's partial solution
        if(!fullSolution)
        {
            nextBoard(currentBoard,lastRow-1);
        }
        
        //pseudocode
        /**
         * if(board +1 is good)
         * return
         * else
         * if the last spot overflows
         * set back to 0
         * do it again but up one row
         */

        return newBoard;
    }



    /**
 * Given the way the parameters are set up, we cannot get 2 queens in a row. However, here is how I would do it
 * boolean row = false;
 * for(int j:row)
 * {
 *  //the flag that there is something in the row is on, and there's another 1 (queen) in this row
 *      if(row && j) 
 *      {
 *      return false;
 *      }
 * //if there is a queen
 *    if(j)
 *      {
 * row = true;
 *      }
 *   
 * }
 */
 /**
  * @return if the (partial) board is valid
  */
    boolean isLegalPosition()
    {
     for(int i = 0; i<boardSize(); i++)
     {       
       for(int j = 0; j<boardSize(); j++) 
       {
         
           if(board[i][j]!= 0 && (columns.contains(i) || posDiagonal.contains(i+j) || negDiagonal.contains(i-j)))
           {
             return false;
           }
          if(board[i][j]!= 0)
          {
            columns.add(i);
            posDiagonal.add(i+j);
            negDiagonal.add(i-j);         
          }
       }
      
     } 
        return true;
    }  

    
}