import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;

public class prehash
{
    HashMap<Integer,String> wordList = new HashMap<>();
    
    /**
     * TODO:
     * read file
     * check compile hashes
     */
    void main()
    {
        try{
            String raven = Files.readString(Paths.get("/Users/chenc/IdeaProjects/cs2322/CS2322/TheRavenForAlgoB26.txt"));
            String Heart = Files.readString(Paths.get("/Users/chenc/IdeaProjects/cs2322/CS2322/TellTaleHeartForAlgoB26.txt"));
            String Cask = Files.readString(Paths.get("/Users/chenc/IdeaProjects/cs2322/CS2322/TheCaskOfAmontilladoForAlgoB26.txt"));

            String cleaned = raven.replaceAll("[^A-Za-z'-]+", " ").trim();
            // String cleaned = heart.replaceAll("[^A-Za-z'-]+", " ").trim();
            // String cask = heart.replaceAll("[^A-Za-z'-]+", " ").trim();
            cleaned = removeDupes(cleaned);
           
            // System.out.print(cleaned);
            compileHashes(cleaned);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
         printHashMap(); 
         exploreHashTable();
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
             //TODO:
                // we need to keep the original hashcode and print it when we print the hashset
            int hashCode = LevitinHash(s, 123, 1000);
            while(wordList.containsKey(hashCode))
            {
               
                hashCode++;
            }
            
            wordList.put(hashCode,s);
        }   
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

    void exploreHashTable()
     {
        int emptySets = 0;
        for(int i = 0; i <wordList.size(); i++)
        {
            if(wordList.get(i)!=null)
            {
                emptySets++;
            }
        }
        System.out.println("not empty values: "+emptySets);
        int longestEmptyPart = 0;
        int lastVal = 0;
        for(Integer i: wordList.keySet())
        {  
            int currHighest = 0;
            if(wordList.get(i)!=null && lastVal == i-1)
            {
                currHighest++;
            }
            if(currHighest>longestEmptyPart)
            {
                longestEmptyPart = currHighest;
            }
        }
        int longestNotEmptyPart = 0;
        for(Integer i: wordList.keySet())
        {  
            int currHighest = 0;
            if(wordList.get(i)!=null && lastVal == i-1)
            {
                currHighest++;
            }
            if(currHighest>longestEmptyPart)
            {
                longestEmptyPart = currHighest;
            }
        }
     }

    String removeDupes(String input)
    {
       HashSet<String> wordSet = new HashSet<>();
       StringBuilder result = new StringBuilder();
       String[] line = input.split("\\s+");
       for(String w:line)
       {
        if(!wordSet.contains(w))
        {
            wordSet.add(w);
            result.append(w).append(" ");
        }
       }
       return result.toString().trim();
    }


    void printHashMap()
    {
        for(Integer i: wordList.keySet())
        {
            System.out.println("key: " + i + " value: " + wordList.get(i));
        }
    }
}