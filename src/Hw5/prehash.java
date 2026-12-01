
public class prehash
{
    void main()
    {
        

       LevitinHash("Raven",123,1000);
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
        System.out.println(h);
        return h;
    }
}