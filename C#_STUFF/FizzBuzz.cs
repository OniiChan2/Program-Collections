using System.Runtime.Intrinsics.X86;

namespace ConsoleApp1;

public class FizzBuzz 
{
    static void Main()
    {
        int n = 5;
        List<string> FizzBuzzList = new List<string>();
        for(int i = 1; i <= n; i++)
        {
            if (i % 3 == 0 && i % 5 == 0)
            {
                FizzBuzzList.Add("FizzBuzz");
            }
            else if (i % 3 == 0)
            {
                FizzBuzzList.Add("Fizz");
            }
            else if(i % 5 == 0)
            {
                FizzBuzzList.Add("Buzz");
            }

            else
            {
                FizzBuzzList.Add(i.ToString());
            }

        }
         foreach(string s in FizzBuzzList)
            {
                Console.Write($"{s}, ");
            }

    }   
}
