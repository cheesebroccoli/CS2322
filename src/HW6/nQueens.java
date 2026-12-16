
/**
 * Sources used:
 * https://www.youtube.com/watch?v=p9m2LHBW81M backtracking
 * https://www.youtube.com/watch?v=Ak-fxEwAR14 also bascktracking
 * https://www.youtube.com/watch?v=Ph95IHmRp5M python n-queens
 */
import java.util.ArrayList;
public class nQueens
{
  ArrayList<Board> allValidSolutions = new ArrayList<>();
    
    public void main()
    {
        int[] array = {1,6,8,3,7,4,2,4};
        Board illegalEight = new Board(8);
        illegalEight.setUpBoard(array);
       
        int[] array2 = {1,6,8,3,7,4,2,5};
        Board legalEight = new Board(8);
        legalEight.setUpBoard(array2);

        Board nowLegalEight =  nextValidSolution(illegalEight);

     }


/**
 * Write a method NextLegalPosition(board,n) that takes a (possibly par-
tial) position and n as arguments and returns a board/position/array that rep-
resents the next legal position, or (01, 02, . . . , 0n) if no legal position succeeds
“board”
 */
   Board nextValidSolution(Board b)
   {
    if(!b.isLegalPosition())
    {
      b = b.nextBoard(b,b.boardSize()-1);
      nextValidSolution(b);
    }
    return b;
   }
   /**
    * Pseudocode
    * /**
     * if valid:
     *    return board
     * else
     *  createNextBoard();
     *  rerun
     * 
     */


/**
 * We saw that the 4-Queens problem has solutions (2, 4, 1, 3) and (3, 1, 4, 2) as
its distinct solutions. Your output should be the first of these.
 */
 void firstSolution()
 {

 }

 void numberOfSolutions()
 {

 }

}