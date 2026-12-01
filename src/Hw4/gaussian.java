/**
 * this program will print out in order the solution to each problem through backtracking
 */

public class gaussian{
    void main()
    { 
    double[][] arrayOne = {{1,3,6},{2,7,14},{0,2,5}};
    double[] arrayTwo = {25,58,19};
    
    double[][] array = {{1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 364.0},
{1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 4.0},
{0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 16.0},
{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 36.0},
{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 64.0},
{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 100.0},
{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 79.0},
{0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 61.0},
{0.0, 0.0, 0.0, 0.0, 0.0, 4.0, -3.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0},
{0.0, 0.0, 0.0, 3.0, -2.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0},
{0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 0.0, 0.0, 0.0},
{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, -42.0}};
double[]solutions = new double[array[0].length];
double[][] matrix = new double[array.length][array[0].length-1];

//splits it into 1 arrays;
   for(int i= 0; i<array.length; i++)
   {
     //soltion array
     solutions[i] = array[i][array.length];
     //matrix array that is assumed to be nxn length
     for(int j = 0; j<array[0].length-1;j++)
     {
        matrix[i][j] = array[i][j];
     }
   }

    // betterElimination(arrayOne,arrayTwo);
    betterElimination(matrix,solutions);
  
    
    }


 /**
  * this program takes in an upper triangular matrix that is nxn+1 
  * and splits out the solution
  */
 //assumes nxn+1 matrix
    double[]gaussJordanElimination(double[][] matrix)
    {
    int n = matrix.length-1;
    double[] solution = new double[n+1];
    for(int i = 0; i<matrix.length; i++)
    {
       solution[i] = matrix[i][n+1];
    }
    //copy the matrix
    double[][] answer = new double[matrix.length][matrix[0].length-1];
    for(int i = 0; i<matrix.length; i++)
    {
        for(int j = 0; j<matrix[0].length-1; j++)
        {
            answer[i][j] = matrix[i][j];
        }
    }
    //set up first column
    solution[n] /= answer[n][n];
   
    //backtracking formula - mulitply by row and divide by column
    for(int row = n-1; row>-1;row--)
    {
        double g = 0;
        for(int j = 0; j<n+1;j++)
        {
            if(matrix[row][j]!=0)
            {
                g = matrix[row][j];
                break;
            }
        }
        double sum = 0;
        double coefficient = 0;
        double variable = 0;
        for(int j = n; j>row;j--) //starting from the second to the left until we get to the variable that we need
       {  
         variable = solution[j];
         coefficient = answer[row][j];
         sum+= coefficient * variable;
        //  System.out.println(" Coefficient: "+coefficient+" variable: "+ variable + " sum: "+ sum);
       }
       solution[row] = (solution[row] - sum)/g;
    }

    for(double[]i:answer)
    {
        for(double j:i)
        {
            if(j!=1)
            {
                j = 0;
            }
        }
    }
    
    for(int i = 0; i<answer.length;i++)
    {
        for(int j = 0; j<answer[0].length;j++)
        {
            System.out.print(answer[i][j]+" ");
        }
        System.out.println(solution[i]);
    }

    //prints solution from top to bottom;
    for(double i:solution)
    {
        System.out.println(i);
    }

    return solution;
    
}


    /**
     * this program takes a nxn matrix and the solution matrix and puts it into upper triangular form
     * we need the solution matrix because the solutions column does change
     */
 void betterElimination(double[][] matrix, double[] solution)
 {
    int n = matrix.length;
    double[][] m = new double[n][n+1];

    //puts array together
    for(int i = 0; i<n;i++)
    {
        System.arraycopy(matrix[i], 0, m[i], 0, n);
        m[i][n] = solution[i];
    }
   

    //for each row
    for(int i = 0; i<n-1;i++)
    {
        int pivotRow = i;   //assumes that first index is pivot
        //finds pivot
        for(int j = i+1; j<n; j++)
        {
            //goes through each row and finds biggest number. that's new pivot
          if(Math.abs(m[j][i])>Math.abs(m[pivotRow][i]))
          {
          pivotRow = j;
          }
        }
        // // swap(A[i, k], A[pivotrow, k])
        for(int k = n; k>=i; k--)
        {  
        
         double swapVal = m[i][k];
         m[i][k] = m[pivotRow][k];
         m[pivotRow][k] = swapVal;  
        }

        //upper triangular form
        for(int j = i+1; j<n;j++)
        {
            double temp = m[j][i]/m[i][i];
            for(int k = n; k>=i;k--)
            {
                m[j][k]-=(m[i][k]* temp); 
            }
        }       
        
    }
    gaussJordanElimination(m);  
  }
     
    

}


/**
 *  // System.out.println("upper triangle");
    // printout(m);
    // System.out.println("elimination");
 */

//     void printout(double[][] m)
// {
//     for(double[]i : m)
//     {
//         for(double j:i)
//         {
//             System.out.print(j+" ");
//         }
//         System.out.println();
//     }
// }

    // int[][] arrayThree = new int[arrayOne.length][arrayOne[0].length];
    // for(int i = 0; i<arrayOne.length; i++)
    // {
    //     // int x = arrayTwo[i];
    //     arrayThree[i][arrayOne[0].length-1] = arrayTwo[i];
    // }

    //  for(int[]i : arrayThree)
    // {
    //     for(int j:i)
    //     {
    //         System.out.print(j+" ");
    //     }
    //     System.out.println();
    //     //should print
    //     /**
    //      * 1 3 6 25
    //      * 0 1 2 08
    //      * 0 0 1 03
    //      */
    // }

    
    
    /**
     * divide by row (left most number not 0)
     * multiply by columns
     *
     */
    
    // for(double[] i : matrix)
    // {
        // for(double j:solution)
        // {
        //     System.out.print(j+" ");
        // }
        // System.out.println();
    // }

    
    //divides by row. Sets up bottom row
    //multiply by column starting from the bottom
    
    // for(int i = n-1; i>=0;i--)
    // {
    //     double sum = 0;
    //     double coefficient = 0;
    //     double variable = 0;
    //     System.out.println("row: "+ i);
    //     for(int j = n-1; j>=i;j--) //starting from the second to the left until we get to the variable that we need
    //    {  
    //      variable = solution[j];
    //      coefficient = matrix[i][j];
    //      sum+= coefficient * variable;
    //      System.out.println("Column: "+ j);
    //      System.out.println(" Coefficient: "+coefficient+" variable: "+ variable + " sum: "+ sum);
    //    }
    // }  
    //    //subtracts itself the sum of all the other numbers
    //    //like 7.0 * 3 and 2.5 *7
    //   solution[i]-= sum;
        
    // }
    // for(double i: solution)
    // {
    //     System.out.println(i);
    // }
    // for(int i = 0; i<n+1;i++)
    // {
    //     for(int j = 0; j<n+1;j++)
    //     {
    //         if(matrix[i][j]!=0)
    //         {
    //             g = matrix[i][j];
    //             break;
    //         }
    //     }
    //     for(int j = 0; j<=n+1;j++)
    //     {
    //         matrix[i][j]/=g;
    //     }
        
    // }

    //  for(double[]i : betterElimination(arrayOne,arrayTwo))
    // {
    //     for(double j:i)
    //     {
    //         System.out.print(j+" ");
    //     }
    //     System.out.println();
    //     //should print
    //     /**
    //      * 1 3 6 25
    //      * 0 1 2 08
    //      * 0 0 1 03
    //      */
    //     /**
    //      * 1 0 0 1
    //      * 0 1 0 2
    //      * 0 0 1 3
    //      */
    // }
