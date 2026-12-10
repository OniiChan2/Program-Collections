package GithubCodeRepo.Java_Stuff;
import java.util.*;

public class PROGRAM_1_QUIZ {

    static void print(Object x) {
        System.out.print(x);
    }

    static void println(Object y){
        System.out.println(y);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int max_num_in = 101; 
        int min_num_in = 75;
        int maxLoopIteration = 5;
        float numInput = 0 ; 
        float InputSum = 0;
        println("=============== Sum of Five Numbers (NO ARRAYS) ===============\n");
        for (int iterator = 1; iterator <= maxLoopIteration; iterator++){
            do { 
            print("Insert Integer Number " + iterator + " :");
                numInput = input.nextFloat();
            if (numInput < min_num_in || numInput > max_num_in) {
                print("Please enter a number between " + min_num_in + " and " + max_num_in + ".\n");
             }
            } while(numInput < min_num_in || numInput > max_num_in);
                
            InputSum += numInput;
        }
        input.close();

        print("\nThe Sum of the Five Integers Is: " + InputSum +"\n\n"); 
        println("=============== Program End. ===============\n");
    }
}
