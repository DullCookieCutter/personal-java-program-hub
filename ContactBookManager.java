/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programhub;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
public class ContactBookManager {
    
    private static boolean menu = true;
    private static Scanner scanner = new Scanner(System.in);
    private static String Separator = "-".repeat(30);

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        start(input);
        input.nextLine();
    }
    
    public static void start(Scanner scanner) {
        ArrayList<ContactBookStorage> contacts = new ArrayList<>();
        
        String ProgramTitle = "Contact Book Manager";
        String Separator = "=".repeat(50);
        
        System.out.println(Separator);
        System.out.printf("%21s%s%n","Welcome to the ", ProgramTitle);
        System.out.println(Separator);
        
        while(menu) {
            displayMenu();
            int choice = getMenuChoice("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    AddContact(contacts);
                    break;
                case 2:
                    ViewAllContacts(contacts);
                    break;
                case 3:
                    FindContact(contacts);
                    break;
                case 4:
                    menu = false;
                    System.out.println("Exiting Contact Book. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 to 4.");
            }
            
        }
     }
    
    public static void displayMenu() {
        System.out.println("\nMain Menu");
        System.out.printf(" %s%n", "1. Add a New Contact");
        System.out.printf(" %s%n", "2. View All Contact");
        System.out.printf(" %s%n", "3. Find a Contact");
        System.out.printf(" %s%n%n", "4. Exit Program");
    }
    
    public static int getMenuChoice(String prompt) {
        int value = -1;
        while(true) {
            System.out.println(prompt);
            try {
                value = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }
        return value;
    }
    
    public static int MiniMenu(boolean AnotherOption) {
        int option;
        System.out.println("\nWhat would you like to do next?");
        if (AnotherOption) {
            System.out.println("1. Add Another Contact");
            System.out.println("2. Go Back to Main Menu");
            System.out.println("3. Exit Program");
            option = getMenuChoice("Enter your choice: ");
            if (option == 3){
                menu = false;
            }
        } else {
            System.out.println("1. Go Back to Main Menu");
            System.out.println("2. Exit Program");
            option = getMenuChoice("Enter your choice: ");
            
            if (option == 2) {
                menu = false;
            }
        }
        return option;
    }
    
    public static void AddContact(ArrayList<ContactBookStorage> contacts) {
        int AddChoice;
        do {
            System.out.println("\n===== Add a New Contact =====\n");
            String contactName;
            String phoneNumber;
            String contactEmail;
        
            while(true) {
                System.out.printf("%-20s: ","Enter contact name");
                contactName = scanner.nextLine();
        
                if (contactName.trim().isEmpty()) {
                    System.out.println("Contact name cannot be empty. Please enter a valid name.");
                } else if (containsDigit(contactName)) {
                   System.out.println("Contact name should not contain numbers. Please enter a valid name.");
                } else {
                   break;
                }
            }
        
           System.out.printf("%-20s: ","Contact number");
           phoneNumber = scanner.nextLine(); 
        
               String areacode = phoneNumber.substring(0, 4);
               String telephoneprefix = phoneNumber.substring(4, 7);
               String linenumber = phoneNumber.substring(7);
               String FullNumber = areacode + "-" + telephoneprefix + "-" + linenumber;
               phoneNumber = FullNumber;
            
           System.out.printf("%-20s: ","Email Address");
           contactEmail = scanner.nextLine();
        
           ContactBookStorage newContact = new ContactBookStorage(contactName, phoneNumber, contactEmail);
           contacts.add(newContact);
           System.out.println("Done! Contact '" + contactName + "' added successfully!\n");
           
           AddChoice = MiniMenu(true);
           if (!menu) {
               break;
           }
        } while (AddChoice == 1);
    }
    
    public static void ViewAllContacts(ArrayList<ContactBookStorage> contacts) {
        System.out.println("\n===== View All Contacts =====\n");
        if (contacts.isEmpty()) {
            System.out.println("Your contact book is empty!");
        } else {
            for (ContactBookStorage contact: contacts){
                System.out.println(contact.toString());
            }
        }
        MiniMenu(false);
    }
    
    public static void FindContact(ArrayList<ContactBookStorage> contacts) {
        System.out.println("\n===== Find A Contact =====\n");
        if (contacts.isEmpty()) {
            System.out.println("Your contact boon is empty! There's nothing to search for.");
            return;
        }
        
        System.out.print("Enter name to search: ");
        String nameSearch = scanner.nextLine();
        
        boolean found = false;
        for (ContactBookStorage contact: contacts) {
            if (contact.getContactName().equalsIgnoreCase(nameSearch)) {
                System.out.printf("%20s%n","Contact found");
                System.out.println(contact.toString());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Contact '" + nameSearch + "' not found.");
        }
        MiniMenu(false);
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
