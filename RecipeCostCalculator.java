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
import java.util.InputMismatchException;

public class RecipeCostCalculator {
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
        int IngredientNumber = 0;
        double TotalIngredientCost = 0.0;
        
        while (true){
            System.out.println(SeparatorOne);
            System.out.println("Welcome to the Simple Recipe Cost Calculator!");
            System.out.println(SeparatorOne);
            System.out.print("\nHow many ingredients do you want to enter? ");
        
            try {
                IngredientNumber = scanner.nextInt();
                if (IngredientNumber <= 0) {
                    System.out.println("Please enter a positive number of ingredients!");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number for the number of ingredients!");
                scanner.next();
                }
        }
        scanner.nextLine();
        System.out.println("\n" + Separator);
        System.out.println("--- Entering Ingredient Details ---");
        System.out.println(Separator);
        
        for (int number = 1; number <= IngredientNumber; number++){
           
            double quantity = 0.0;
            double price = 0.0;
            String IngredientName1;
            
            while(true){
                System.out.print("Enter name of the ingredient " + number + ": " );
                IngredientName1 = scanner.nextLine();
                
                if (containsDigit(IngredientName1)){
                    System.out.println("Invalid input. Ingradient name shouldn't contain numbers.");
                } else if (IngredientName1.trim().isEmpty()) {
                    System.out.println("Ingredient name cannot be empty. Please enter a name.");
                } else {
                    break;
                }
            }
            while(true) {
                System.out.print("Enter quantity for " + IngredientName1 + " : ");
                try {
                    quantity = scanner.nextDouble();
                    if (quantity <= 0) {
                        System.out.println("Quantity must be a positive number!");
                    } else {
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number for quantity!");
                    scanner.next();
                }
            }
            scanner.nextLine();
            while(true) {
                System.out.print("Enter unit price for " + IngredientName1 + ": " );
                try {
                    price = scanner.nextDouble();
                    if (price <= 0) {
                        System.out.println("Price must be a positive number!");
                    } else {
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number for quantity!");
                    scanner.next();
                }
            }
            scanner.nextLine();
            
            double ingredientCost = quantity * price;
            System.out.printf("Cost for %s: $%.2f%n", IngredientName1, ingredientCost);
            TotalIngredientCost += ingredientCost;
            System.out.println(" ");
        }
        
        System.out.println("--- Recipe Cost Summary ---\n");
        System.out.printf("The total estimated cost of your recipe is: $%.2f%n", TotalIngredientCost);
        System.out.println("Thank you for using the Recipe Cost Calculator!");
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
    
    public static boolean containsDigit(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)){
                return true;
            }
        }
        return false;
    }
}
