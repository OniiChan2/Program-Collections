package GithubCodeRepo.Java_Stuff;

import java.util.*;


public class ProgOne_Test{

    //Used For OUTPUT Alias 
    static void print(Object x) 
    {
        System.out.print(x);
    }
    static void println(Object y){
        System.out.println(y);
    }

    static void ShowDetails(String name, int age, String address) {
        println("Your Given Name is " + name);
        println("Your Given Age is " + age + " yr/s Old");
        println("Your Current Address is " + address + "\n");

    }



    //main method 
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in); // declaring the input / System.in variable 

        //User's Variables 
        String name, address; 
        int age; 
        println("\n");

        print("Enter Your Name: ");
        name = input.nextLine();

        print("Enter Your Age: ");
        age = input.nextInt();
        input.nextLine();
        
        print("Enter Your Address: ");
        address = input.nextLine();

        println("\n");

        ShowDetails(name, age, address);

        input.close();

        
        
    }
}