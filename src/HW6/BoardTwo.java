import java.util.ArrayList;
public class BoardTwo
{
    public int[] board;

    public BoardTwo(int[]b)
    {
       this.board = b;
    }
    public BoardTwo(BoardTwo b) {
        this.board =  b.board.clone();
    }

   
    public int boardSize()
    {
        return board.length;
    }

 /**   
    this.board = new int[b.board.length][]; ay
    for (int i = 0; i < b.board.length; i++) {
       this.board[i] = b.board[i].clone();
    }
     */

//row: i, column: board[i]-1
    public void showBoard()
    {
        int[][] b = new int[boardSize()][boardSize()];
        
       
        //makes the board
        for(int i = 0; i<boardSize();i++)
        {
            for(int j = 0; j<boardSize();j++)
            {

               if(board[i]-1 == j)
               {
                 b[i][j] = 1;
               }
               else
               {
                b[i][j] = 0;
               }
                System.out.print(b[i][j]+" ");
            }
           System.out.println();
            
        }      
    } 
    

    boolean isFullSolution() 
    {
       for(int i: board)
       {
         if(i == 0)
         {
            return false;
         }
       }
        return true;
    }

/**
 * @param row cannot has to be <boardSize()-1
 * (ie, if it's a 4x4 grid, then put in 3 max)
 */
    public BoardTwo nextBoard(BoardTwo currentBoard, int row) 
    {
        BoardTwo newBoard = new BoardTwo(currentBoard);
        int[] b = newBoard.board; 
        if(row<0)
        {
            return newBoard;
        }
        //if it's between 1 and n-2. at n-1 it should recurse. at 0, it should recurse.
        if((b[row]<newBoard.boardSize()-1 && b[row]>=0))
        {
            b[row]++; //we want to add move the queen to the right.
            return newBoard;  
        }  
        b[row] = 0; //might be redundant if it's just already 0
        return nextBoard(newBoard,row-1);  
    }
     

      /**
 * Given the way the parameters are set up, we cannot get 2 queens in a row. However, here is how I would do it
 * boolean row = false;
 * for(int j:row)
 * {
 *  //the flag that there is something in the row is on, and there's another 1 (queen) in this row
 *      if(row && i) 
 *      {
 *      return false;
 *      }
 * //if there is a queen
 *    if(i)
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
        ArrayList<Integer> columns = new ArrayList<>();
        ArrayList<Integer> negDiagonal = new ArrayList<>();
        ArrayList<Integer> posDiagonal = new ArrayList<>();
        // showBoard();
        for(int i = 0; i<boardSize();i++)
        {
            int j = board[i]-1;
            if(columns.contains(j) || negDiagonal.contains(i-j) || posDiagonal.contains(i+j))
            {
                return false;
            }
            columns.add(j);
            negDiagonal.add(i-j);
            posDiagonal.add(i+j);
        }
        return true;
    }  

    
}