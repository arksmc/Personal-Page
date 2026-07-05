package gradeTracker;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Subjects> allSubjects = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do{
            System.out.println("========= UPLB GRADE TRACKER =========");
            System.out.println("[1] Add a new Course\n");
            System.out.println("[2] Calculate GWA\n");
            System.out.println("[3] View GWA Progression\n");
            System.out.println("[4] Exit\n");
            System.out.println("Choice: ");
            choice = Integer.parseInt(sc.nextLine());
            

            switch(choice){
                case 1: addCourse(); break;
                case 2: calculateGWA(); break;
                case 3: viewProgression(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        }while(choice != 4);
    }

    private static void addCourse(){
        System.out.println("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.println("Select Grading Style:\n[1] Points-Based\n[2] Weighted");
        int styleChoice = Integer.parseInt(sc.nextLine());

        Subjects.GradingStyle style = (styleChoice == 1) ?
            Subjects.GradingStyle.POINTS : Subjects.GradingStyle.WEIGHTED;

        Subjects newCourse = new Subjects(name, style);

        if (style == Subjects.GradingStyle.WEIGHTED) {
            double totalWeight = 0.0;
            System.out.println("Set your categories (Total must reach 100%/1.00)");

            while (totalWeight < 1.0) {
                System.out.printf("Current total weight: %.2f | Need: %.2f%n", totalWeight, (1.0 - totalWeight));

                System.out.print("Category Name: ");
                String catName = sc.nextLine();

                System.out.print("Category Weight (e.g., 0.20): ");
                double weight = Double.parseDouble(sc.nextLine());

                if (totalWeight + weight > 1.0) {
                    System.out.println("That weight exceeds 100%. Try again.");
                } else {
                    newCourse.addCategory(catName, weight);
                    totalWeight += weight;
                }
            }
        } else {
            System.out.println("Points-based course created. You can now add raw scores.");
        }

        allSubjects.add(newCourse);
        System.out.println("Course '" + name + "' added successfully.");
    }
}
