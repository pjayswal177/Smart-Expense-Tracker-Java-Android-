import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Expense {
    double amount;
    String category;
    String note;

    public Expense(double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
    }

    @Override
    public String toString() {
        return "Category: " + category + " | Amount: INR " + amount + " | Note: " + note;
    }
}

public class Main {
    private static List<Expense> expenses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   SMART EXPENSE TRACKER (Console)   ");
        System.out.println("==========================================");

        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addExpense() {
        System.out.print("Enter Amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.println("Select Category: (1) Food (2) Travel (3) Shopping (4) Bills");
            String category = "Other";
            String catChoice = scanner.nextLine();
            if (catChoice.equals("1")) category = "Food";
            else if (catChoice.equals("2")) category = "Travel";
            else if (catChoice.equals("3")) category = "Shopping";
            else if (catChoice.equals("4")) category = "Bills";

            System.out.print("Enter Note: ");
            String note = scanner.nextLine();

            expenses.add(new Expense(amount, category, note));
            System.out.println("Expense Added Successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Please enter a valid number.");
        }
    }

    private static void viewExpenses() {
        System.out.println("\n--- Expense List ---");
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
        } else {
            double total = 0;
            for (Expense e : expenses) {
                System.out.println(e);
                total += e.amount;
            }
            System.out.println("-----------------------");
            System.out.println("Total Expense: INR " + total);
        }
    }
}
