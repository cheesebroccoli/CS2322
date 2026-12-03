import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class prehash
{
    HashMap<Integer,String> wordList = new HashMap<>();
    void main()
    {
        /**
         * TODO: 
         * still need to read file then call function
         * need for it to loop for every word
         */
        try
        {
          File raven = new File("TheRavenForAlgoB26.txt");
          Scanner read = new Scanner(raven);
          while(read.hasNextLine())
          {
           compileHashes("Raven line hello hi Raven");
           printHashMap(); 
          }
           
        } 
        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        }
            

        // LevitinHash("Raven", 123, 1000);
        // for(Integer i: wordList.keySet())
        // {
        //     System.out.println("key: "+i+" value: "+ wordList.get(i));
        // }
     
    }
    /**
     * TODO:
     * check for duplicates
     */
    void compileHashes(String line)
    {
        String[] lineArray = line.split(" ");
              
        for(String s: lineArray)
        {
            int hashCode = LevitinHash(s, 123, 1000);
            while(wordList.containsKey(hashCode))
            {
                hashCode++;
            }
            
            wordList.put(hashCode,s);
        }   
       
        /*
        for each line
        hash the word
        while hash number is taken
            add one to hash 
        
        */
    }


    //modulus should be prime
    int LevitinHash(String word,int constant,int modulus)
    {       
        int h = 0;
        // int constant = 123;
        // int modulus = 1000;
        for(int i=0; i< word.length(); i++)
        {
            
            h = (h*constant + word.charAt(i))%modulus;
           
        }
        return h;
    }


    void printHashMap()
    {
        for(Integer i: wordList.keySet())
        {
            System.out.println("key: " + i + " value: " + wordList.get(i));
        }
    }
}