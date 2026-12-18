public class nQueensTwo
{
    void main() {
        int[] arrayFour = {2,3,0,0}; 
        BoardTwo illegalFour = new BoardTwo(arrayFour);  
        // illegalFour = illegalFour.nextBoard(illegalFour, illegalFour.boardSize()-1);
        // illegalFour.showBoard();

        BoardTwo b = nextValidSolution(illegalFour);  
        b.showBoard();
    }

    BoardTwo nextValidSolution(BoardTwo oldBoard)
    {
        BoardTwo b = new BoardTwo(oldBoard);
        if(b.isLegalPosition() && b.isFullSolution()) 
        {  
          return b; 
        }
        return nextValidSolution(b.nextBoard(b, b.boardSize()-1));
        // return b;
    }
}