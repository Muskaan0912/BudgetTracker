import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BudgetManager manager = new BudgetManager();
        manager.loadFromFile();

        while (true) {
            System.out.println("\n==== Budget Tracker ====");
            System.out.println("1. Add Transaction");
            System.out.println("2. View All Transactions");
            System.out.println("3. View Summary");
            System.out.println("4. Filter by Category");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter type (Income/Expense): ");
                    String type = sc.nextLine();
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    manager.addTransaction(new Transaction(LocalDate.now(), type, category, amount));
                    System.out.println("Transaction added.");
                }
                case 2 -> manager.showAllTransactions();
                case 3 -> manager.showSummary();
                case 4 -> {
                    System.out.print("Enter category to filter: ");
                    String cat = sc.nextLine();
                    manager.filterByCategory(cat);
                }
                case 5 -> {
                    System.out.println("Exiting Budget Tracker. Bye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}

