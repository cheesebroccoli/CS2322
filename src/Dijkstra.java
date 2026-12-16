
import java.util.ArrayList;
import java.util.Scanner;

public class Dijkstra
{
    // int[][] matrix = 
    // {
    //     {0,4,8,0,0}, //A : 0
    //     {4,0,3,6,0}, //B : 1
    //     {8,3,0,0,2}, //C : 2
    //     {0,6,0,0,10}, //D : 3
    //     {0,0,2,10,0}, //E : 4
    // };
    // String[] node = {"A","B","C","D","E"};
    int[][] matrix = 
        {
            //column A is A's connection to others and their weights.
            //Row is other's onnection to A, they are symetrical in that way
            //A's connection is in [0][1] and J's connetion to A is [1][0]
           {0, 50, 7, 9, 0, 0, 0, 0, 0, 0},
           {50, 0, 30, 0, 2 ,0, 98, 0, 0, 0},
           {7, 30, 0, 6 ,27, 15, 0, 0, 0, 0},
           {9, 0, 6, 0, 0, 10, 0, 0, 3, 0},
           {0, 2, 27, 0, 0, 11, 120, 105, 0, 0},
           {0, 0, 15, 10, 11, 0, 0, 119, 4, 0},
           {0, 98, 0, 0, 120, 0, 0, 5, 0, 66},
           {0, 0, 0, 0, 105, 119, 5, 0, 122, 62},
           {0, 0, 0, 3, 0, 4, 0, 122, 0 ,190},
           {0, 0, 0, 0, 0, 0, 66, 62, 190, 0}
        };
        String[] node = {"A","J","M","R","S","K","S","L","N","T","D"};
    ArrayList<String> path = new ArrayList<>();
    int[] pathWeight = new int[matrix.length];
    int[] previousNode = new int[matrix.length];

    void main() {
        for(int i = 0; i<matrix.length;i++)
        {
            pathWeight[i] = Integer.MAX_VALUE;
        }
        Scanner scan = new Scanner(System.in);
        System.out.println("please input the node you want to start from. You have the following options: ");
        for(String i : node)
        {
            System.out.print(i+", ");
        }
        System.out.println("please only put it one letter, no spaces. Input here: ");
        String in = scan.next().toUpperCase();
        int input = 0;
        for(int i = 0; i<node.length;i++)
        {
            if(in.equals(node[i]))
            {
                input = i;
            }
        }
        pathWeight[input] = 0;
        dijkstra(input);
        
        System.out.println("Here are the most efficient ways to get to A from each node");
        for(int i = 0; i<previousNode.length; i++)
        {
            System.out.print(node[i] +": ");
            int prev = previousNode[i];
            if(i == input)
            {
                System.out.print(node[input]);
            }
            else{
                System.out.print(node[i]+" -> ");
            while(prev!=input)
            {
                System.out.print(node[prev]+ " -> ");
                prev = previousNode[prev];
            }
            System.out.print(node[prev]); 
            }
            System.out.println();                   
        }

    }
    
    void dijkstra(int startingNodeIndex)
    {
        int s = startingNodeIndex;
        int lowestDistance = Integer.MAX_VALUE;
        int nodeIndex = 0;
        path.add(node[s]);
        int currentPathWeight;
        //i is current node
        for (int i = 0; i < matrix.length; i++) {
            if(matrix[s][i] != 0) //if connected to the current node
            {
                currentPathWeight = pathWeight[s] + matrix[s][i];
                if(currentPathWeight<pathWeight[i])
                {
                    pathWeight[i] = currentPathWeight;
                    previousNode[i] = s;
                }
            }
            //this code finds the closest next node and uses that for the next 
            for(int j = 0; j<pathWeight.length;j++)
            {
                if(pathWeight[j]<lowestDistance && !path.contains(node[j]))
                {
                lowestDistance = pathWeight[j];
                nodeIndex = j; 
                }
            }           
        }
        if(path.size() <matrix.length && !path.contains(node[nodeIndex]))
        {
            dijkstra(nodeIndex);
        }
    }

}