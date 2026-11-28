
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {
    static class Expense {
        String category;
        double amount;

        Expense(String category, double amount) {
            this.category = category;
            this.amount = amount;
        }
    }
    public static void main(String[] args) {
        ArrayList<Expense> expenses = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Simple Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Show Total Spent");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clears the enter key

            if (choice == 1) {
                System.out.print("Enter category (e.g., Food, Travel): ");
                String category = scanner.nextLine();

                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();

                expenses.add(new Expense(category, amount));
                System.out.println("Saved!");

            } else if (choice == 2) {
                System.out.println("\nYour Expenses:");
                for (Expense e : expenses) {
                    System.out.println("- " + e.category + ": " + e.amount);
                }
            } else if (choice == 3) {
                double total = 0;
                for (Expense e : expenses) {
                    total += e.amount;
                }
                System.out.println("Total Spent: " + total);

            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}



