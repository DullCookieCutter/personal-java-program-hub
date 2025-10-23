/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programhub;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProgramHub {

    /**
     * @param args the command line arguments
     */
    private static final Scanner input = new Scanner(System.in);
    private static final String USERNAME_FILE = "username.txt";
    private static final String PASSWORD_FILE = "password.txt";
    private static final String SeparatorOne = "=".repeat(50);
    
    public static void main(String[] args) {
        final String WelcomeGreeting = "===== Welcome to the Program Hub! =====";
        
        if (ValidateAndAuthenticate()) {
            System.out.println("\nAuthentication successful. Welcome to the main menu!");
            
            int choice = 0;
            while (choice != 8) {
                DisplayMainMenu();
                try {
                    System.out.print("Choose an option: ");
                    choice = input.nextInt();
                    input.nextLine();
                    
                    switch (choice) {
                        case 1:
                            ContactBookManager.start(input);
                            break;
                        case 2:
                            StudentGradeAnalyzer.start(input);
                            break;
                        case 3:
                            RecipeCostCalculator.start(input);
                            break;
                        case 4:
                            NumberGuessingGame.start(input);
                            break;
                        case 5:
                            BirthdayDateChecker.start(input);
                            break;
                        case 6:
                            PascalsTriangle.start(input);
                            break;
                        case 7:
                            StudentInformationForm.start(input);
                            break;
                        case 8:
                            System.out.println("Exiting Program Hub. Goodbye!");
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter a number between 1 - 7.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input.Please enter a number.");
                    input.nextLine();
                }
            }
        } else {
            System.out.println("Authentication failed. Exiting program.");
        }
        
        input.close();
    }
    
    private static boolean ValidateAndAuthenticate() {
        String currentUsername = null;
        String currentPassword = null;
        
        File userFile = new File(USERNAME_FILE);
        File passFile = new File(PASSWORD_FILE);
        
        if (userFile.exists() && passFile.exists()) {
            try (BufferedReader userReader = new BufferedReader(new FileReader(USERNAME_FILE));
                 BufferedReader passReader = new BufferedReader(new FileReader(PASSWORD_FILE))) {
                currentUsername = userReader.readLine();
                currentPassword = passReader.readLine();
            } catch (IOException e) {
                System.out.println("An error occurred while reading credentials.");
                return false;
            }
        }
        
        int attempts = 0;
        final int MaxAttempts = 3;
        
        while (true) {
            if (currentUsername != null && currentPassword != null) {
                System.out.print("Enter your username to log in: ");
                String Username = input.nextLine();
                System.out.print("Enter your password to log in: ");
                String Password = input.nextLine();
                
                if (Username.equals(currentUsername) && Password.equals(currentPassword)) {
                    return true;
                } else {
                    attempts++;
                    System.out.printf("Incorrect username or password. You have %d of %d attempts remaining.%n", MaxAttempts - attempts, MaxAttempts);
                    if (attempts >= MaxAttempts) {
                        System.out.println("Maximum login attempts reached.");
                        return false;
                    }
                }
            } else {
                System.out.println(SeparatorOne);
                System.out.println("No credentials found. Let's create a new account!");
                System.out.println(SeparatorOne);
                System.out.print("Enter a username: ");
                String newUsername = input.nextLine();
                
                System.out.println("\nYour password must meet the following criteria:");
                System.out.println("- Must be at least 8 characters long.");
                System.out.println("- Must contain at least one uppercase letter.");
                System.out.println("- Must contain at least one lowercase letter.");
                System.out.println("- Must contain at least one digit(0-9).");
                System.out.println("- Must contain at least one special character (!, @, #, $, etc.)");
                
                System.out.print("\n Enter your password: ");
                String newPassword = input.nextLine();
            
                boolean hasLength = (newPassword.length() >= 8);
                boolean hasUppercase = false;
                boolean hasLowercase = false;
                boolean hasDigit = false;
                boolean hasSpecialChar = false;
                
                for (int i = 0; i < newPassword.length(); i++) {
                    char ch = newPassword.charAt(i);
                    if (Character.isUpperCase(ch)) hasUppercase = true;
                    if (Character.isLowerCase(ch)) hasLowercase = true;
                    if (Character.isDigit(ch)) hasDigit = true;
                    if (!Character.isLetterOrDigit(ch)) hasSpecialChar = true;
                }
                if (hasLength && hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
                    System.out.println("\nAccount created! Access granted.");
                
                    try (BufferedWriter userWriter = new BufferedWriter (new FileWriter(USERNAME_FILE));
                         BufferedWriter passWriter = new BufferedWriter (new FileWriter(PASSWORD_FILE))) {
                        userWriter.write(newUsername);
                        passWriter.write(newPassword);
                        System.out.println("Credentials successfully saved.");
                    } catch (IOException e) {
                        System.out.println("An error occurred while saving the credentials.");
                        e.printStackTrace();
                    }
                    return true;
                } else {
                    System.out.println("\nInvalid password. It's missing the following: ");
                    if (!hasLength) System.out.println("- Password must be at least 8 characters long.");
                    if (!hasUppercase) System.out.println("- Password must contain at least an uppercase letter.");
                    if (!hasLowercase) System.out.println("- Password must contain at least a lowercase letter.");
                    if (!hasDigit) System.out.println("- Password must contain at least a number (0-9).");
                    if (!hasSpecialChar) System.out.println("- Password must contain at least a special character.");
                    System.out.println("Please try again.");
                }
            }
        }
    }
    
    private static void DisplayMainMenu() {
        System.out.println("\n" + SeparatorOne);
        System.out.printf("%34s%n","=== MAIN MENU ===");
        System.out.println(SeparatorOne);
        System.out.println("1. Start Contact Book Manager");
        System.out.println("2. Start Student Grade Analyzer");
        System.out.println("3. Start Recipe Cost Calculator");
        System.out.println("4. Start Number Guessing Game");
        System.out.println("5. Start Birthday Date Checker");
        System.out.println("6. Start Pascal's Triangle");
        System.out.println("7. Start Student Information Form - IT112 PRELIM EXAM");
        System.out.println(SeparatorOne);
        System.out.println("8. Exit Program Hub");
    }
}
