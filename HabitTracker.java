import java.util.ArrayList;
import java.util.Scanner;

// A simple class to represent one habit
class Habit {
    String name;     // name of the habit
    boolean done;    // whether the habit is completed

    // Constructor - runs when we create a new Habit
    Habit(String name) {
        this.name = name;
        this.done = false;  // habits start as "not done"
    }

    // Mark the habit as completed
    void markDone() {
        this.done = true;
    }
}

public class HabitTracker {
    public static void main(String[] args) {

        // Scanner allows us to read text typed by the user
        Scanner sc = new Scanner(System.in);

        // A list that stores all the habits
        ArrayList<Habit> hbtlst = new ArrayList<>();

        // Infinite loop until user chooses to exit
        while (true) {

            // Show menu options
            System.out.println("\n==== Habit Tracker ====");
            System.out.println("\n1. Add a habit");
            System.out.println("2. Mark habit as done");
            System.out.println("3. View habits");
            System.out.println("4. Exit");
            System.out.print("\nChoose an option: ");

            int choice = sc.nextInt();  // read user's number option
            sc.nextLine();              // clear the leftover newline

            if (choice == 1) {
                // ADD A HABIT
                System.out.print("Enter habit name: ");
                String name = sc.nextLine();  // read the habit name
                hbtlst.add(new Habit(name));       // create and store the habit
                System.out.println("\nHabit added!");

            } else if (choice == 2) {
                // MARK A HABIT AS DONE
                System.out.println("Which habit number?");
                
                // Show all habits with their index
                for (int i = 0; i < hbtlst.size(); i++) {
                    System.out.println((i + 1) + ". " + hbtlst.get(i).name);
                }

                int num = sc.nextInt();  
                sc.nextLine();           // clear newline
                
                // Convert 1-based number to 0-based index
                hbtlst.get(num - 1).markDone();
                System.out.println("Marked as done!");

            } else if (choice == 3) {
                // VIEW HABITS AND STATUS
                System.out.println("\nYour Habits:");
                for (Habit h : hbtlst) {
                    // show ✓ or ✗ depending on whether it's done
                    String status = (h.done)? "✓ Completed" : "✗ Not done";
                    System.out.println("• " + h.name + " : " + status);
                }

            } else if (choice == 4) {
                // EXIT PROGRAM
                System.out.println("Goodbye!");
                break;  // leave the loop → end program

            } else {
                // Invalid input handling
                System.out.println("Invalid choice. Try again!");
            }
        }

        sc.close();  // close input scanner
    }
}
