package  GithubCodeRepo.Java_Stuff;
import java.io.*;
import java.util.*;

public class OOP {
    static void print(Object x) {System.out.print(x);}
    static void println(Object y) {System.out.println(y);}

    public static void main(String[] args) throws IOException {
        //General Variables 
        Scanner input = new Scanner(System.in);
        boolean keepRunning; 
        int maxAge = 25, minAge = 18;

        //Object Declaration 
        PersonalDetails studentObj = new PersonalDetails();

        //Object Aliases
        PersonalDetails st = studentObj; 

        do {
            for (int i = 0; i < studentObj.maxIndex; i++){
                studentObj.Id[i] = i; 
                print("Enter Student #" + (i + 1) + " Name:");
                st.Name[i] = input.nextLine();

                do {
                 print("Enter Student #" + (i + 1) + " Age: ");
                 st.Age[i] = Integer.parseInt(input.nextLine());

                     if ( st.Age[i] > maxAge || st.Age[i] < minAge)
                      println("\nMax Age is " + maxAge + "\nMinimum Aage is " + minAge +"\n");
            
                } while(st.Age[i] > maxAge || st.Age[i] < minAge);

                 print("\n");
            }
            

            st.DisplayDetails();
            
            print("Would you like to keep using the program? (Y | N): ");
            char UsrResponse = input.nextLine().charAt(0);
            keepRunning = (Character.toLowerCase(UsrResponse) == 'y') ? true : false;
            
            
        } while(keepRunning);

        println("Program End....");
        
        input.close();
    }
}