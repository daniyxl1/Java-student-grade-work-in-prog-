import java.util.Scanner;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        boolean running = true;
        int choice = 0;
        Map<String, Integer> Grades = new HashMap<>();

        while(running) {
            System.out.println("-- Student Grade Manager --");
            System.out.println("1 - Add Student Grade");
            System.out.println("2 - Display Student Grades");
            System.out.println("3 - Exit");
            
            try {
                System.out.print("Please select an option: ");
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Please select a valid option (1-3).");
                continue;
            }
            

            switch(choice) {
                case 1 -> {
                    int numOfGrades = 0;
                    try{
                    System.out.print("How many students grades would you like to add?: ");
                    numOfGrades = sc.nextInt();
                    sc.nextLine();
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println("Please enter a valid number.");
                    break;
                }
                    

                    for(int i = 1; i <= numOfGrades; i++){
                        System.out.print(i + " - Enter the name of the student: ");
                        String name = sc.nextLine();                        
                        System.out.printf("  - Enter %s's grade (0-100): ",name);
                        int grade = sc.nextInt();
                        sc.nextLine();
                        Grades.put(name, grade);                       
                    }                    
                }
                case 2 -> {
                    if (Grades.isEmpty()) {
                        System.out.println("No student grades added yet!");        
                    }
                    else {
                        System.out.println(" \n-- Student Grades --");
                        for (String name : Grades.keySet()) {
                            System.out.println(name + " || " + Grades.get(name));
                            System.out.println("\n");
                        }
                    }         
                }            
                case 3 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice! ");
            }

        }                        
        sc.close();
    }
}
