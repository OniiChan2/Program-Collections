using System;
using System.Data;
using System.Diagnostics.Contracts;

class Gacha
{
    static void print(object x) => Console.Write(x);
    static void println(object y) => Console.WriteLine(y);

    // private static void GachaSystem()
    // {   
    // }

    static void Main()
    {
        int pity = 0, pullAmount = 0, selection = 0; 
        double randOutput;
        string lastPullOutcome; 
        string pullResult = ""; 
        char ExitOutcome;
        Random rand = new Random();
        string[] Common = {"Dull Blade", "Harbinger of Dawn", "Messenger", "Recurve Bow", "Sharpshooter's Oath", "Sky Rider Greatsword", "Ferrous Shadow"};
        string[] Rare = {"Compound Bow", "Chain Breaker", "Cloudforged", "The Catch", "End of the Line", "Fading Twilight", "Favonious Greatsword","Favnious Lance"};
        string[] Legendary = {"Furina"};
        var outcomes = new System.Collections.Generic.Dictionary<double, string>
        {
            {0.1, "Legendary"},
            {0.5, "Rare"},
            {1.0, "Common"}
        };
        do {
        println("Pull for a Weapon or Character?");
        println("1: For One Pull\n2: For Ten Pull");
        do {

        print("Enter your Selection:");
        selection = Convert.ToInt32(Console.ReadLine());
        if (selection != 1 && selection != 2)
            {
                println("PLEASE INSERT A SELECTION WITHIN THE OPTIONS\n");
            }

        } while(selection != 1 && selection != 2);
        print("\n\n");
        
        if (selection == 1)
        {
            pullAmount = 1;
        }
        else if(selection == 2)
        {
            pullAmount = 10;
        }
        for (int pullCount = 0; pullCount < pullAmount; pullCount++)
        {
            pity++;
            randOutput = rand.NextDouble();
            foreach(var value in outcomes)
            {
                if (randOutput < value.Key)
                {
                  lastPullOutcome = value.Value;
                  if((pity % 10) == 0)
                    {
                        lastPullOutcome = "Rare";
                    }
                  if(pity == 100)
                        {
                            lastPullOutcome = "Legendary";
                            pity = 0;
                        }
                    switch (lastPullOutcome)
                    {
                        case "Legendary":
                             pullResult = Legendary[rand.Next(Legendary.Length)];
                            break;
                        case "Rare":
                            pullResult = Rare[rand.Next(Rare.Length)];
                            break;
                        case "Common":
                            pullResult = Common[rand.Next(Common.Length)];
                            break;

                        default:
                            break; 
                    }
                    break;
                }
            }
            print($"{pullResult}\n");
        }
        println($"\n{pity}");
        print("Do you still want to Continue Y or N?: ");
        ExitOutcome = Convert.ToChar(Console.ReadLine());
        } while (ExitOutcome == 'y' || ExitOutcome == 'Y');





        
        

        

      
    }
}