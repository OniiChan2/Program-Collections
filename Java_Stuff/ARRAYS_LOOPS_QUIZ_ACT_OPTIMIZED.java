package GithubCodeRepo.Java_Stuff;

import java.io.*;
import java.util.*;


public class ARRAYS_LOOPS_QUIZ_ACT_OPTIMIZED {
    static void print(Object x) { //shorthand for System.out.print
        System.out.print(x);
    }
    static void println(Object y){//shorthand for System.out.println
        System.out.println(y);
    }

    //Bubble Sort Algorithm
    static void sortRecordData (String studentName[], boolean passFail[], float qGrade[], float eGrade[], float gradeAve[], int IndexMax){
     for (int k = 0; k < IndexMax - 1; k++) {
         boolean hasSwapped = false;
         for (int p = 0; p < IndexMax - k - 1; p++) {
             if (studentName[p].compareTo(studentName[p + 1]) > 0) {
                        
                 float tempAve = gradeAve[p];
                 gradeAve[p] = gradeAve[p + 1];
                 gradeAve[p + 1] = tempAve;
                
                 float tempQ = qGrade[p];
                 qGrade[p] = qGrade[p + 1];
                 qGrade[p + 1] = tempQ;
                    
                 float tempE = eGrade[p];
                 eGrade[p] = eGrade[p + 1];
                 eGrade[p + 1] = tempE;

                 String tempName = studentName[p];
                 studentName[p] = studentName[p + 1];
                 studentName[p + 1] = tempName;
         
                 boolean tempPassFail = passFail[p];
                 passFail[p] = passFail[p + 1];
                 passFail[p + 1] = tempPassFail;
                 hasSwapped = true;

               }
            }
                if (!hasSwapped) 
                    break;
               }
    }
    
    //Method for reading and appending data to pseudo-database along with the console 
    static void readAppendData(String studentName[], boolean passFail[], float qGrade[], float eGrade[], float gradeAve[], int IndexMax) throws IOException{
        FileWriter fileWriter = new FileWriter("GradesRecordDatabase.txt", true);
        PrintWriter FileOutput = new PrintWriter(fileWriter);
        Date date = new Date();
		String datePrinted = String.format("  Transaction's Date/Time : %tc", date );
        

        FileOutput.println(datePrinted + "\n");
        FileOutput.println("=========================== REMARKS AND RECORDS ===========================\n");
        println("=========================== REMARKS AND RECORDS ===========================\n");
        FileOutput.printf("%-15s %-12s %-12s %-15s %-15s\n", 
                  "STUDENT", "QUIZ GRADE", "EXAM GRADE", "AVERAGE GRADE", "REMARKS");
        System.out.printf("%-15s %-12s %-12s %-15s %-15s\n", 
                  "STUDENT", "QUIZ GRADE", "EXAM GRADE", "AVERAGE GRADE", "REMARKS");
        for (int j = 0; j < IndexMax; j++){
            String remark = (passFail[j] == true) ? "PASSED" : "FAILED";
            
            FileOutput.printf("%-15s %-12.2f %-12.2f %-15.2f %-15s\n", 
                      studentName[j], qGrade[j], eGrade[j], gradeAve[j], remark);
            System.out.printf("%-15s %-12.2f %-12.2f %-15.2f %-15s\n", 
                      studentName[j], qGrade[j], eGrade[j], gradeAve[j], remark);
        }
        FileOutput.println("\n=========================== REMARKS AND RECORDS ===========================\n");
        println("\n=========================== REMARKS AND RECORDS ===========================\n");

        FileOutput.close();
    }
    
   


    public static void main(String[] args) throws IOException{
        int passCount = 0, failCount = 0; //Failed | Passed Student counter 
        int IndexMax = 5; //maximum amount of elements allowed within the arrays 
        Scanner input = new Scanner(System.in);

        //Declarding arrays to save 
        String studentName[] = new String[IndexMax];
        boolean passFail[] = new boolean[IndexMax];
        float qGrade[] = new float[IndexMax];
        float eGrade[] = new float[IndexMax];
        float gradeAve[] = new float[IndexMax];

        for (int i = 0; i < IndexMax; i++) {
            print("\nInsert Student Name: ");
            studentName[i] = input.nextLine();
        do {
            try {
                 print("Input Student's Exam Grade: ");
                 eGrade[i] = Float.parseFloat(input.nextLine());

                  if(eGrade[i] < 50 || eGrade[i] > 100){
                     println("Grades inputted can only be greater-than 50 or less-than 100!");
                  }
            }   
           catch (NumberFormatException e) {
                 println("Something prolly went wrong lmao");
                 println(e + "\n\n");
      
            }
            try {
                 do { 
                  print("Input Student's Quiz Grade: ");
                  qGrade[i] = Float.parseFloat(input.nextLine());

                  if (qGrade[i] < 50 || qGrade[i] > 100 ) 
                    println("Grades inputted can only be greater-than 50 or less-than 100!");

                 } while(qGrade[i] < 50 || qGrade[i] > 100);

            } catch (NumberFormatException e) {
                 println("Something prolly went wrong lmao");
                 println(e + "\n\n");
            }

           }while(eGrade[i] < 50 || eGrade[i] > 100 || qGrade[i] < 50 || qGrade[i] > 100);
            //computes the student's grade average after completing an iteration 
            gradeAve[i] = (qGrade[i] + eGrade[i]) / 2;

            //checks whether or not student is passed or failed 
            if (gradeAve[i] >= 75){
                passCount++;
                passFail[i] = true;
            }
            else {
                failCount++;
                passFail[i] = false;
            }
    
        }

        input.close();
        println("Generating Records... Unsorted Records...\n\n");
        readAppendData(studentName, passFail, qGrade, eGrade, gradeAve, IndexMax); //Print Unsorted Records via calling method 
        
        println("Sorting Records...\n\n");

        //Bubble Sort Algorithm
        sortRecordData(studentName, passFail, qGrade, eGrade, gradeAve, IndexMax);


        readAppendData(studentName, passFail, qGrade, eGrade, gradeAve, IndexMax); //Print Sorted Records 
    }   
}
