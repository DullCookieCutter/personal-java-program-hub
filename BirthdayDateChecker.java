/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programhub;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BirthdayDateChecker {

    /**
     * @param args the command line arguments
     */
    private static Scanner scanner = new Scanner(System.in);
    private static String Separator = "-".repeat(40);
    private static String SeparatorOne = "=".repeat(50);
    
    public static void start(Scanner s) {
        
        scanner = s;
        boolean runAgain;
        do {
            runActivity();
            runAgain = askToContinue();
        } while(runAgain);
    }
    public static void runActivity() {
        
        int BirthMonth = 0;
        int BirthDay = 0;
        int YearsAhead = 0;
        
        boolean validInput = false;
        while(!validInput) {
            try {
                System.out.println(SeparatorOne);
                System.out.println("=== Welcome to Birthday Date Checker ===");
                System.out.println(SeparatorOne + "\n");
                System.out.print("Enter your birth month (1-12): ");
                BirthMonth = scanner.nextInt();
                
                System.out.print("Enter your birth day (1-31): ");
                BirthDay = scanner.nextInt();
                
                MonthDay monthday = MonthDay.of(BirthMonth, BirthDay);
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please enter numbers for month and day.");
                scanner.next();
            } catch (DateTimeParseException | IllegalArgumentException e) {
                System.out.println("Invalid birth date: " + e.getMessage() + ". Please try again.");
            }
        }
        
        validInput = false;
        while (!validInput) {
            try {
                System.out.print("How many years ahead do you want to see the birthdays (e.g., 30): ");
                YearsAhead = scanner.nextInt();
                
                if (YearsAhead <= 0) {
                    System.out.println("Please enter a positive number of years.");
                } else {
                    validInput = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number of years ahead.");
                scanner.next();
            }
        }
        
        int currentYear = LocalDate.now().getYear();
        System.out.println("\n=== Upcoming Birthdays ===");
        
        for (int i = 1; i <= YearsAhead ; i++) {
            int targetYear = currentYear + i;
            
            LocalDate Birthday;
            try {
                Birthday = LocalDate.of(targetYear, BirthMonth, BirthDay);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                if (BirthMonth == 2 && BirthDay == 29) {
                    System.out.println(String.format("%d-%02d: No February 29th is %d (not a leap year).", targetYear, BirthMonth, BirthDay, targetYear));
                } else {
                    System.out.println(String.format("Could not determine birthday for %d-%02d: %s", targetYear, BirthMonth, BirthDay, e.getMessage()));
                }
                continue;
            }
            
            String dayOfWeek = Birthday.getDayOfWeek().toString();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
            String formattedDate = Birthday.format(formatter);
            
            System.out.println(formattedDate + " will be a " + dayOfWeek);
        }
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
