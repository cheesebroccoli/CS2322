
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
      int[] array4 = {2,4,1,0};
      Board illegalFour = new Board(4);
      illegalFour.setUpBoard(array4);
      // illegalFour.showBoard();
      // System.out.println(illegalFour.isPartialSolution());

      illegalFour = illegalFour.nextBoard(illegalFour, illegalFour.boardSize()-1);
      illegalFour.showBoard();
      
      // nextValidSolution(illegalFour);
      // printAllSolutions();

     }


/**
 * Write a method NextLegalPosition(board,n) that takes a (possibly par-
tial) position and n as arguments and returns a board/position/array that rep-
resents the next legal position, or (01, 02, . . . , 0n) if no legal position succeeds
“board”
 */
   void nextValidSolution(Board b)
   {
    // System.out.println(b.isLegalPosition());
    
      if(b.isLegalPosition() && !b.isPartialSolution()) 
      {
        allValidSolutions.add(new Board(b)); //it creates a copy of the valid board
        return; //and leaves the function
      }
      b = b.nextBoard(b, b.boardSize()-1); //otherwise it will make a new board with the next position that may potentially be a legal position
      nextValidSolution(b);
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

  void allSolutions(Board og)
  { 
    ;   
    
    /**
     * 1. find a solution -> in nextValidSolution
     * 2. add it to a list -> also in nextValidSolution
     * repeat until there's no more solutions
     * nextValidSolution(og) <-
     * 
     *    if(b.isEmpty())
     * {
     * return;
     * }
     * else
     * {
     *  allSolutions(og+1?);
     * }
     */
  }
 
 /*
 * We saw that the 4-Queens problem has solutions (2, 4, 1, 3) and (3, 1, 4, 2) as
its distinct solutions. Your output should be the first of these.
 */
 void firstSolution()
 {
//go through each board.b and keep a pointer of the one that is most left.
 }

 void numberOfSolutions()
 {
//print length of allSolutions array
 }

 void printAllSolutions()
 {
  for(int i = 0; i<allValidSolutions.size();i++)
  {
    allValidSolutions.get(i).showBoard();
    // System.out.println();
  }
 }

}
/**
 * 
      
        // int[] array = {1,6,8,3,7,4,2,4};
        // Board illegalEight = new Board(8);
        // illegalEight.setUpBoard(array);
       
        // int[] array2 = {1,6,8,3,7,4,2,5};
        // Board legalEight = new Board(8);
        // legalEight.setUpBoard(array2);

        // Board nowLegalEight =  nextValidSolution(illegalEight);
 */