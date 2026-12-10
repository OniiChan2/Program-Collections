package GithubCodeRepo.Java_Stuff;
import java.util.*;

class PROGRAM_2_QUIZ_D {
    static void print(Object x) {
        System.out.print(x);
    }
    static void println(Object y){
        System.out.println(y);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maxIterations = 10; 
        int maxScore = 100, minScore = 50; 
        int failCount = 0, passCount = 0; 
        float usrInput = 0; 
        String usrNameInput;
        println("=============== Student Grade Checker ===============\n");
        for (int iterator = 1; iterator <= maxIterations; iterator++) {
            print("Insert Student Name " + " # " + iterator + ": ");
            usrNameInput = input.nextLine();
           
            do { 
                print("Enter Student" + " # " + iterator + "'s Grade: ");
                usrInput = input.nextFloat();
                input.nextLine();
                if (usrInput > maxScore || usrInput < minScore){
                    print("\nENTER A VALID GRADE BETWEEN 50 AND 100!");
                }
            } while (usrInput > maxScore || usrInput < minScore);
            if(usrInput >= 75){
                println( usrNameInput + " is PASSED.\n");
                passCount++; 
            }
            else {
                println(usrNameInput + " is FAILED.\n");
                failCount++; 
            }
        }
        println(passCount + " Students Passed.");
        println(failCount + " Students Failed.");
        input.close();
        println("=============== Program End. ===============\n");
    }

}
