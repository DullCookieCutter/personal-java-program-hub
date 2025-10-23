/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programhub;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentInformationForm {

    /**
     * @param args the command line arguments
     */
    private static Scanner scanner = new Scanner(System.in);
    private static final String Separator = "=".repeat(50);
    
    public static void start(Scanner s) {
        
        scanner = s;
        boolean runAgain;
        do {
            runActivity();
            runAgain = askToContinue();
        } while(runAgain);
    }
    public static void runActivity() {
        final String ProgramTitle = "Student Information Form";                     //Indicates final string output and can't be changed once initialized.
        final String WelcomeGreeting = "Welcome to the " + ProgramTitle + "!";
        final String ClosingGreeting = "Thank you for using the " + ProgramTitle + "!";
        
        System.out.println(Separator);
        System.out.printf("%45s%n",WelcomeGreeting);                                //Displays the name of the java program.
        System.out.println(Separator + "\n");
            
        //1. Enter Student's Full Name
        System.out.print("Enter your full name: ");                                 //Prompts display to ask user's details (Name, Age, etc.)
        String FullName = scanner.nextLine();                                         //Reads the entire line of input.
            
        //2. Enter Student Age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        String Age = String.valueOf(age);                                           //Converts the primitive data type 'int' to non-primitive data type 'String'.
        scanner.nextLine();                                                           //This consumes the leftover next line and avoid skipping the following input 
            
        //3. Enter Full Course Name
        System.out.print("Enter your course (e.g., BS Civil Engineering): ");
        String CourseName = scanner.nextLine();
            
        //4. Enter Current Course Year
        System.out.print("Enter your course year level (e.g., 1, 2, 4): ");
        int courseYear = scanner.nextInt();
        String CourseYear = String.valueOf(courseYear);
        scanner.nextLine();
            
        //5. Entering Favorite Quote
        System.out.print("Enter your favorite quote: ");
        String FullQuote = scanner.nextLine();
        
        //=== String Methods ===
        String formattedFullName = FullName.trim().toUpperCase();                   //FullName.trim() cuts the leading spaces and .toUpperCase() capitalizes the entire string
        int quoteLength = FullQuote.length();                                       //.length() counts the number of characters inside the quote
        
        //=== Display the results ===
        System.out.println("\n" + Separator);
        System.out.printf("%37s%n", "Student Information Summary");
        System.out.println(Separator);
            
        System.out.printf("%-20s:  %s%n", "Full Name", formattedFullName);           //"%-15s:" is a format specifier that prints the text "Full Name" then left-justifies it with a field of 15 characters then a colon and a space after it.
        System.out.printf("%-20s:  %s years old%n", "Age", Age);                     //"%d" displays the whole number as a decimal integer, and "%n" displays a line break in the output.
        System.out.printf("%-20s:  %s%n", "Program Name", CourseName);
        System.out.printf("%-20s:  Year %s%n", "Course Year", CourseYear);
        System.out.printf("%-20s:  \"%s\" (Length: %d)%n","Favorite Quote", FullQuote, quoteLength);
            
        System.out.println(Separator);
        System.out.println(ClosingGreeting);
    }
    private static boolean askToContinue() {
        System.out.println(Separator);
        System.out.println("--- Activity Complete ---\n");
        System.out.println("1. Do this activity again");
        System.out.println("2. Return to Main Menu");
        while(true) {
            System.out.print("Enter your choice: ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) {
                    return true;
                } else if (choice == 2) {
                    return false;
                } else {
                    System.out.println("Invalid choice. Please choose either 1 or 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}

    /* ***********SAMPLE OUTPUT**************

         Welcome to the Student Information Form!
    ==================================================
    
    Enter your full name: Kevin Cabasog
    Enter your age:  24
    Enter your course (e.g., BS Civil Engineering): BS Information Technology
    Enter your course year level (e.g., 1, 2, 4): 1
    Enter your favorite quote: Live life to the fullest!

    ==================================================
              Student Information Summary
    ==================================================
    Full Name           :  KEVIN CABASOG
    Age                 :  24 years old
    Program Name        :  BS Information Technology
    Course Year         :  Year 1
    Favorite Quote      :  "Live life to the fullest!" (Length: 25)
    ==================================================
    Thank you for using the Student Information Form!

    *********END OF SAMPLE OUTPUT******** */

