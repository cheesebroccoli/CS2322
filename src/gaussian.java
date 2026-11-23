/**
 * Modify the BetterForwardElimination algorithm to perform Gauss-Jordan elim-
ination to solve a system of n linear equations in n unknowns with the form
Ax = b, where A is an n × n matrix of real coefficients, and b is a column
vector with n real entries
 */
/**
 * for i ← 1 to n do A[i, n + 1] ← b[i] //appends b to A as the last column
for i ← 1 to n − 1 do
pivotrow ← i
for j ← i + 1 to n do
if |A[j, i]| > |A[pivotrow, i]| pivotrow ← j
for k ← i to n + 1 do
swap(A[i, k], A[pivotrow, k])
for j ← i + 1 to n do
temp ← A[j, i] / A[i, i]
for k ← n+1 to i do
A[j, k] ← A[j, k] − A[i, k] ∗ tem

n = length-1
 */

void main()
{ 
    double[][] arrayOne = {{1,3,6},{2,7,14},{0,2,5}};
    // int[][] arr = new int[arrayOne.length][arrayOne[0].length];
    // System.out.println(arrayOne.length); //3 <- row
    // 
    double[] arrayTwo = {25,58,19};
    
     for(double[]i : betterElimination(arrayOne,arrayTwo))
    {
        for(double j:i)
        {
            System.out.print(j+" ");
        }
        System.out.println();
        //should print
        /**
         * 1 3 6 25
         * 0 1 2 08
         * 0 0 1 03
         */
        /**
         * 1 0 0 1
         * 0 1 0 2
         * 0 0 1 3
         */
    }

}


//find first value that isn't a 0 in that row;
//divide everything by that number
double[][]gaussJordanElimination(double[][] matrix)
{
    int n = matrix.length-1;
    double[] solution = new double[n+1];
    double z =  matrix[n][n];
    double g = 0;
    for(int i = 0; i<matrix.length; i++)
    {
       solution[i] = matrix[i][n];
    }
    //divides by row. Sets up bottom row
    //multiply by column starting from the bottom
    for(int i = n-1; i>=0;i--)
    {
        double sum = 0;
        double coefficient = 0;
        double variable = 0;
        System.out.println("row: "+ i);
        for(int j = n-1; j>=i;j--) //starting from the second to the left until we get to the variable that we need
       {  
         variable = solution[j];
         coefficient = matrix[i][j];
         sum+= coefficient * variable;
         System.out.println("Column: "+ j);
         System.out.println(" Coefficient: "+coefficient+" variable: "+ variable + " sum: "+ sum);
       }
       
       //subtracts itself the sum of all the other numbers
       //like 7.0 * 3 and 2.5 *7
      solution[i]-= sum/matrix[i][i];
        
    }
    for(double i: solution)
    {
        System.out.println(i);
    }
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
    return matrix;
}


//puts it into upper triangular form
double[][] betterElimination(double[][] matrix, double[] solution)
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
                // int temp = 5;
            for(int k = n; k>=i;k--)
            {
                m[j][k]-=(m[i][k]* temp); 
            }
        }       
        
    }
    // return m;
    return gaussJordanElimination(m);
    
}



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