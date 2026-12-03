import java.util.ArrayList;

/**
 * this program takes in a grid and find the path with the most amount of gems, returns the path as well as number of gems taken
 */
public class pirate
{
    ArrayList<ArrayList<Integer> > mostOptimalPath =  new ArrayList< >();
    int bestSum = 0;
    // int[][] grid = {{20, 0, 0},{1,8,0},{0,1,5}};
    int[][] grid = {{35, 89, 52, 66, 82, 20, 95, 21},
{79, 5, 14, 23, 78, 37, 40, 74},
{32, 59, 17, 25, 31, 4, 16, 63},
{91, 11, 77, 48, 13, 71, 92, 15},
{56, 70, 47, 64, 22, 88, 67, 12},
{83, 97, 94, 27, 65, 51, 30, 7},
{10, 41, 1, 86, 46, 24, 53, 93},
{96, 33, 44, 98, 75, 68, 99, 84}};
    int gridLimit = grid.length;
    
    public void main()
    {
        //start with nothing inside the current path because it hastn't gone anywhere yet
        ArrayList<ArrayList<Integer> > nothingBurger = new ArrayList< >();
        for(int i = 0; i<gridLimit;i++)
        {
            //starts at the bottom of every starting sqaure
            maxPath(i, 0, nothingBurger,0);
        }
        System.out.println("best sum: "+bestSum);
       for(ArrayList<Integer> i :mostOptimalPath)
       {
            for(Integer j: i)
            {
                System.out.print(j+" ");
            }
            System.out.println();
       }
        
    }
    
    //calling this once will get the most optimal path for ONE starting square
    //needs x and y as parameters because those numbers change. because recusion.

    /**
     * it checks for the highest like this
     * given the current square find the one above it, to the right and to the left and comparing it to the most optimal path. If it's anywhere below row 8 it mathmatically won't be because 8 numbers will be higher than 7 numbers if every number is positive (unless your algorithm isn't working I suppose)
     * And so it is checking for every possibility of every square from the starting square because it will compare between the 3 options, check between that and the other 2 options (since we are recursing twice) for every square.
     *
     * I'm not sure if that made sense
     */
    void maxPath(int x, int y, ArrayList<ArrayList<Integer>> path, int sum)
    {
        //adds the sum we have gotten with the stuff in the current sqaure
        int newSum = grid[x][y] + sum;
        //creates an array for each point
        ArrayList<Integer> point = new ArrayList<>();
        point.add(x);
        point.add(y);

        //copies current path and adds the point we are on with it    
        ArrayList<ArrayList<Integer> > currentPath =  new ArrayList< >();
        currentPath.addAll(path);
        currentPath.add(point);

        //we check if this path is the best one. if it is, we make it the best one
        if(newSum>bestSum)
        {
            mostOptimalPath = currentPath;
            bestSum = newSum;
        }
       
       //if is not too high
        if(y<grid[0].length-1)
        {
            maxPath(x, y+1, currentPath, newSum); //goes up
            if(x>1)
            {
                maxPath(x-1, y+1, currentPath, newSum); //goes left
            }
            //or too right
            if(x<grid.length-1)
            {
                maxPath(x+1, y+1, currentPath, newSum); //goes right
            }

            //it will find the best path at that point
        }
    }
    // void maxPath(int x, int y, int[][] path, int sum)
    // {
    //     int newsum = grid[x][y] + sum
    //     int[][] newpath = path.clone() //path that you have already been
    //     newpath[y] = [x,y] //adding the new place you have been to
    //     if(newsum > bestSum){
    //         mostOptimalpath = newpath
    //         bestSum = newsum
    //     }
    //     if(y < 8){
    //         if(x > 1){// goes left
    //             maxpath(x-1, y+1, newpath)
    //         }
    //         if(x < grid.length){ //goes right
    //             maxpath(x+1, y+1, newpath)
    //         }
    //          maxPath(x, y+1, newpath, newsum) //goes up
    //     }

    // }
/**
 * for each starting square  
 *      for each square
 *         next most optimal next move. store move in current path and store sum
 *      compare currentPath to mostOptimal path
 * 
 * for each square
 * compare each move and find the most optimal next move
 * ^ this will be most optimal path
 */


}