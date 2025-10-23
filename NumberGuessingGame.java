/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programhub;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class NumberGuessingGame {

    /**
     * @param args the command line arguments
     */
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        start(input);
        input.nextLine();
    }
    public static void start(Scanner scanner) {
        Random number = new Random();
        
        boolean playAgain;
        String Title = "Number Guessing Game!";
        String Separator = "=".repeat(60);
        
        do {
            int randomNumber = number.nextInt(100) + 1;
            int Guess = 0;
            int numberTries = 0;
            boolean guessedCorrectly = false;
            
            System.out.println(Separator);
            System.out.printf("%27s%s%n", "Welcome to the ", Title);
            System.out.println(Separator);
            System.out.println("A Random number is genereated from 1 - 100. Can you guess it?");
            
            while (!guessedCorrectly) {
            
                try {
                    System.out.print("\nEnter your guess: ");
                    Guess = scanner.nextInt();
                    numberTries++;
                    
                    if (Guess < 1 || Guess > 100) {
                        System.out.println("Your guess exceeds the range. Please enter a number between 1 and 100.");
                    } else if (Guess < randomNumber) {
                        System.out.println("Too low! Try a higher number.");
                    } else if (Guess > randomNumber) {
                        System.out.println("Too high! Try a lower number"); 
                    } else {
                        System.out.println("Correct! You guessed the right number!");
                        System.out.println("It took a total of " + numberTries + " tries.");
                        guessedCorrectly = true;
                    }
                } catch (InputMismatchException e){
                    System.out.println("Invalid input. Please type in whole number");
                    scanner.next();
                }
            }
            
            String response;
            boolean validResponse;
            do {
                System.out.print("\nDo you want to play again? (yes/no): ");
                response = scanner.next().toLowerCase();
                
                if (response.equals("yes")) {
                    playAgain = true;
                    validResponse = true;
                } else if (response.equals("no")) {
                    playAgain = false;
                    validResponse = true;
                } else {
                    System.out.println("Invalid response. Please enter 'yes' or 'no'.");
                    playAgain = false;
                    validResponse = false;
                }
            } while (!validResponse);
            scanner.nextLine();
            
        } while (playAgain);
        
        System.out.println("\nThank you for playing the " + Title + ". Goodbye!");
    }
}