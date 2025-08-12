import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class BudgetManager {
    private List<Transaction> transactions = new ArrayList<>();
    private final String FILE_NAME = "data.txt";

    public void addTransaction(Transaction t) {
        transactions.add(t);
        saveToFile();
    }

    public void showAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
            return;
        }
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public void showSummary() {
        double income = 0, expense = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("Income"))
                income += t.getAmount();
            else
                expense += t.getAmount();
        }
        System.out.println("Total Income: $" + income);
        System.out.println("Total Expense: $" + expense);
        System.out.println("Balance: $" + (income - expense));
    }

    public void filterByCategory(String category) {
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                System.out.println(t);
            }
        }
    }

    public void loadFromFile() {
        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                LocalDate date = LocalDate.parse(parts[0]);
                String type = parts[1];
                String category = parts[2];
                double amount = Double.parseDouble(parts[3]);
                transactions.add(new Transaction(date, type, category, amount));
            }
        } catch (IOException e) {
            System.out.println("No existing data found.");
        }
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Transaction t : transactions) {
                pw.println(t.getDate() + "," + t.getType() + "," + t.getCategory() + "," + t.getAmount());
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }
}
