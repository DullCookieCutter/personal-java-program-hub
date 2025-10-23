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
import java.util.ArrayList;
import java.util.InputMismatchException;

public class StudentGradeAnalyzer {
        
        private static Scanner scanner = new Scanner(System.in);
        private static boolean menu = true;
        private static String Separator = "-".repeat(30);
        private static String SeparatorOne = "=".repeat(50);
        
        public static void start(Scanner s) {
        
            scanner = s;
            boolean runAgain;
            do {
               runActivity();
               runAgain = askToContinue();
            } while (runAgain);
        }

        public static void runActivity() {
        int StudentNumber = 0;
        
        while(true) {
            System.out.println("\n" + SeparatorOne);
            System.out.println("---Welcome to Student Grade Analyzer!---");
            System.out.println(SeparatorOne);
            System.out.print("Please enter how many students you want to analyze: ");
            
            try {
                StudentNumber = scanner.nextInt();
                if (StudentNumber <= 0){
                    System.out.println("Invalid Input. Please enter a positive number of students.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please only enter a whole number for the number of students (e.g. 4, 23)");
                scanner.next();
            }
        }
        scanner.nextLine();
        double[] grades = new double[StudentNumber];
        String[] StudentName = new String[StudentNumber];
        
        ArrayList<String> highestNames = new ArrayList<>();
        ArrayList<String> lowestNames = new ArrayList<>();
        
        System.out.println("\n--- Entering Student Details ---");
        
        String highestName = "";
        String lowestName = "";
        double sumofGrades = 0.0;
        double highestGrade = -1.0;
        double lowestGrade = 101.0;
        
        for (int number = 0; number < StudentNumber; number++) {
            
            while(true) {
                System.out.print("Please enter the name of student " + (number + 1) + ": ");
                String inputName = scanner.nextLine();
                
                if (containsDigit(inputName) || inputName.trim().isEmpty()){
                    System.out.println("Invalid input. Name cannot contain numbers or be empty.");
                } else {
                    StudentName[number] = inputName;
                    break;
                }
            }
            while(true) {
                System.out.print("Please enter " + StudentName[number] + "'s grade: ");
                
                try {
                    double inputGrade = scanner.nextDouble();
                    if (inputGrade <= 100.0 && inputGrade >= 0.0) {
                        grades[number] = inputGrade;
                        sumofGrades += grades[number];
                        
                            if (grades[number] > highestGrade) {
                            highestGrade = grades[number];
                            highestNames.clear();
                            highestNames.add(StudentName[number]);
                            } else if (grades[number] == highestGrade) {
                                highestNames.add(StudentName[number]);
                            }
                            
                            if (grades[number] < lowestGrade) {
                            lowestGrade = grades[number];
                            lowestNames.clear();
                            lowestNames.add(StudentName[number]);
                            } else if (grades[number] == lowestGrade) {
                                lowestNames.add(StudentName[number]);
                            }
                             break;
                    } else {
                        System.out.println("Grade must be between 0.0 and 100.0.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number for the grade!");
                    scanner.next();
                }
            }
            scanner.nextLine();
        }
        
        double average = (StudentNumber > 0) ? sumofGrades / grades.length : 0.0;
        
        System.out.println("\n---Output and Statistics---");
        System.out.println("The average grade is: " + average);
        
        if (StudentNumber > 0) {
            System.out.print("Student(s) with the highest grade (" + highestGrade + "): ");
            System.out.println(String.join(", ", highestNames));
            
            System.out.print("Student(s) with the lowest grade (" + lowestGrade + "): ");
            System.out.println(String.join(", ", lowestNames));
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
