package GithubCodeRepo.Java_Stuff;
import java.io.*;
import java.util.*;

class PersonalDetails {
    final int maxIndex = 3;
    String Name[] = new String[maxIndex];
    int Id[] = new int[maxIndex]; 
    int Age[] = new int[maxIndex];

    
  void DisplayDetails() throws IOException {
        //Basic Outpout to File.txt 
        File folder = new File("Student and User Records");
        folder.mkdir();
        File fileWriter = new File(folder, "StudentRecords.txt");
        PrintWriter fileOutput = new PrintWriter(fileWriter);
        Date date = new Date();
		String datePrinted = String.format("Transaction's Date/Time : %tc", date );

        OOP.println("\nDisplaying... Displaying...\n");

        OOP.println("======================== RECORDED DETAILS ========================\n");
        fileOutput.println(datePrinted);
        fileOutput.println("======================== RECORDED DETAILS ========================\n");

   

        System.out.printf("%-12s %-20s %-12s\n\n", 
                      "ID #", "NAME", "AGE");
 
            for (int e = 0; e < maxIndex; e++){
                System.out.printf("%-12s %-20s %-12s\n", 
                      Id[e], Name[e], Age[e]);

                fileOutput.printf("%-12s %-20s %-12s\n", 
                      Id[e], Name[e], Age[e]);
            }
        OOP.println("\n======================== RECORDED DETAILS ========================\n");

        fileOutput.println("\n======================== RECORDED DETAILS ========================\n");

        fileOutput.close();
    }
}
