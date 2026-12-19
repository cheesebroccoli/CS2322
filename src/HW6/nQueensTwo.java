/**
 * Sources used:
 * https://www.youtube.com/watch?v=p9m2LHBW81M backtracking
 * https://www.youtube.com/watch?v=Ak-fxEwAR14 also bascktracking
 * https://www.youtube.com/watch?v=Ph95IHmRp5M python n-queens
 */
public class nQueensTwo
{
    void main() {
        int[] arrayFour = {2,2,0,0}; 
        BoardTwo illegalFour = new BoardTwo(arrayFour);  
        // illegalFour = illegalFour.nextBoard(illegalFour, illegalFour.boardSize()-1);
        // illegalFour.showBoard();

        // BoardTwo b = illegalFour.nextBoard(illegalFour, illegalFour.boardSize()-1);
        // System.out.println(b.isLegalPosition());
        // BoardTwo b = nextLegalPosition(illegalFour);
        int[] r = {1,1,1,1};
        BoardTwo blankBoard = new BoardTwo(r);
        BoardTwo b = firstSolution(blankBoard);
        b.showBoard();
    }

    BoardTwo nextLegalPosition(BoardTwo b)
    {
        if(b.isLegalPosition())
        {
            return b;
        }
        BoardTwo newBoard = b.nextBoard(b, b.boardSize()-1);
        return nextLegalPosition(newBoard);       
    }
    BoardTwo firstSolution(BoardTwo blankBoard)
    {
        BoardTwo b = new BoardTwo(blankBoard);
        /**
        * base case (when it's done): it is legal and the solution is full
        * choice: a number within the length of an array
        * contraints: has to be legal - prune if not!
        * backtrack: subtract one from the row (or go up a row)
        * 
        */
        
        
        return b;
    }
}