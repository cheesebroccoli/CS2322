
import java.util.ArrayList;

public class DijkstraTwo
{
    ArrayList<String> path = new ArrayList<>();
   
    int currSum;
    // int[][] matrix = 
    //     {
    //         //column A is A's connection to others and their weights.
    //         //Row is other's onnection to A, they are symetrical in that way
    //         //A's connection is in [0][1] and J's connetion to A is [1][0]
    //        {0, 50, 7, 9, 0, 0, 0, 0, 0, 0},
    //        {50, 0, 30, 0, 2 ,0, 98, 0, 0, 0},
    //        {7, 30, 0, 6 ,27, 15, 0, 0, 0, 0},
    //        {9, 0, 6, 0, 0, 10, 0, 0, 3, 0},
    //        {0, 2, 27, 0, 0, 11, 120, 105, 0, 0},
    //        {0, 0, 15, 10, 11, 0, 0, 119, 4, 0},
    //        {0, 98, 0, 0, 120, 0, 0, 5, 0, 66},
    //        {0, 0, 0, 0, 105, 119, 5, 0, 122, 62},
    //        {0, 0, 0, 3, 0, 4, 0, 122, 0 ,190},
    //        {0, 0, 0, 0, 0, 0, 66, 62, 190, 0}
    //     };
    //     String[] nodes = {"A","J","M","R","S","K","S","L","N","T","D"};

    int[][] matrix = 
    {
        {0,4,8,0,0}, //A : 0
        {4,0,3,6,0}, //B : 1
        {8,3,0,0,2}, //C : 2
        {0,6,0,0,10}, //D : 3
        {0,0,2,10,0}, //E : 4
    };
    String[] node = {"A","B","C","D","E"};
    int[] pathWeight = new int[matrix.length];
    int lowestNumber = 100000000;
    /**TODO: have input for starter node */
    void main() {       
        
        System.out.println(path);
        for(int i = 0; i<matrix.length;i++)
        {
            pathWeight[i] = lowestNumber;
        }
        // printMatrix(matrix);
        //set every node to infinity
        int nextNode = 0;
        // System.out.println(Dijkstra(0));
        for(int i = 0; i<matrix.length;i++)
        {
            System.out.print(pathWeight[i]+" ");
        }
        while(path.size()!=matrix.length) //while it hasn't explored everything
        {
            
            //select next node;
        }

       
    }
    /**
     * Given an input of starting and end node,
     * print out node path
     * print out length of path
     * OR
     * Given an input of starting node
     * print shortest path to every vertex
     * return nodes and length
     */
     ArrayList<String> Dijkstra(int startingNode)
     {
         int s = startingNode;
         for(int i = 0; i<matrix.length; i++)
         {
            if(matrix[s][i]!=0)
            {
               pathWeight[i] += matrix[s][i];
            }
         }
        
         // path.add(nodes[s]);
        
        /**
         * 
         * go to node A
         * select node B  that is connected to it
         *      add weight of node A +  path weight
         *      if its the shortest way to get there
         *       node B's weight = that calculation
         * New node A -> lightest node connected to node A (this idk how to do) 
         * 
         **/        

        return path;
     }


    
     /**
     * Dijkstra's algorithm
     * given a graph, return shortest path from source to destination
     * 1. sets current shortest path to infinity
     * 2. it looks at all the adjacent vertexes
     * 3. at every point, add the weight and the path to get there to the current path
     * 4. if it's the shortest, add that one to current path
     *
     */

    /**
     * if non zero value, they are connected.
     * if we are at A, we are going to look at J, M, and R
     * while(y<matrix.ylength)
     * if(matrix[startnode][j]!=0)
     * {
     * //there is a item
     *   dijkstra(j, bestpath)
     * }
     * 
     */
    //startNode is x, endNode is y, their corresponding node[startNode] is the name of the starting node
     



    void printMatrix(int[][] matrix)
    {
         for(int[] i: matrix)
        {
            for(int h:i){
                System.out.print(h+" ");
            }
            System.out.println();
        }

    }

}
