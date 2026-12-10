package GithubCodeRepo.Java_Stuff;
import java.util.*;

public class Seatwork {
    static void print(Object x) 
    {
        System.out.print(x);
    }
    
    static void println(Object y){
        System.out.println(y);
    }

    static void PE_Solver(float mass, float gravity, float height, float PE){
        if (mass == 0){
            mass = Math.round(PE / (gravity * height));
            println("The object's mass is " + mass + " kg\n");
        }
        if (height == 0){
            height = Math.round(PE / (gravity * mass));

            println("The object's mass is " + height + " meters\n");
        }
        if (gravity == 0){
            gravity = Math.round(PE / (mass * height));
            println("The object's mass is " + gravity + " m/s^2\n");
        }
        if(PE == 0) {
            PE = Math.round(mass * gravity * height);
          
            println("The object's PE is " + PE + " Joules\n");
        }
    }
   
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    float gravity, mass, height , PE ; 

    println("------------------------ POTENTIAL ENERGY SOLVER ------------------------");

    print("\nEnter the Object's mass (0 if unknown): ");
    mass = input.nextFloat();
    print("\nEnter the Object's height (0 if unknown): ");
    height = input.nextFloat();
    print("\nEnter the Object's Experienced Gravity (0 if unknown): ");
    gravity = input.nextFloat();
    print("\nEnter the Object's Total Potential Energy (0 if unknown): ");
    PE  = input.nextFloat();

    PE_Solver(mass, gravity, height, PE);
    input.close();

    println("------------------------ PROGRAM END ------------------------");
    
    }

    
    
    
}