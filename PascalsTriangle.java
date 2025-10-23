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

public class PascalsTriangle {

    /**
     * @param args the command line arguments
     */
    private static Scanner scanner = new Scanner(System.in);
    private static final String Separator = "-".repeat(40);
    private static final String SeparatorOne = "=".repeat(50);
    
    public static void start(Scanner s) {
        
        scanner = s;
        boolean runAgain;
        do {
            runActivity();
            runAgain = askToContinue();
        } while(runAgain);
    }
    public static void runActivity() {
        
        int rows;
        long number = 1;
        
        System.out.println(SeparatorOne);
        System.out.println("=== This is the Pascal's Triangle. Welcome! ===");
        System.out.println(SeparatorOne + "\n");
        System.out.print("Enter the number of rows for Pascal's Triangle: ");
        rows = scanner.nextInt();
        
        for(int term = 0; term < rows; term++) {
            
            for(int loopNumber = 1; loopNumber <= rows - term; loopNumber++) {
                System.out.print("  ");
            }
            
            for(int innerLoop = 0; innerLoop <= term; innerLoop++) {
                if (innerLoop == 0 || rows == 0) {
                    number = 1;
                } else {
                    number = number * (term - innerLoop + 1) / innerLoop;
                }
                System.out.printf("%4d", number);
            }
            System.out.println();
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