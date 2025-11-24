import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Storage.initFile();
        while (true) {
            printMenu();
            String choice = InputUtils.getString("Select an option (1-4): ");
            switch (choice) {
                case "1": addExpenseFlow(); break;
                case "2": viewExpensesFlow(); break;
                case "3": analyticsFlow(); break;
                case "4": 
                    System.out.println("Exiting SpendWise. Goodbye!");
                    System.exit(0);
                    break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println("   SPENDWISE EXPENSE TRACKER");
        System.out.println("==============================");
        System.out.println("1. Add New Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Analytics/Report");
        System.out.println("4. Exit");
        System.out.println("==============================");
    }

    private static void addExpenseFlow() {
        System.out.println("\n--- Add New Expense ---");
        LocalDate date = LocalDate.now();
        System.out.println("Date recorded: " + date);
        String category = InputUtils.getString("Enter Category (Food/Travel/Bills): ");
        String description = InputUtils.getString("Enter Description: ");
        double amount = InputUtils.getValidDouble("Enter Amount: ");
        Expense newExpense = new Expense(date, category, amount, description);
        Storage.saveExpense(newExpense);
        System.out.println("✅ Expense Saved Successfully!");
    }

    private static void viewExpensesFlow() {
        System.out.println("\n--- All Expenses ---");
        List<Expense> expenses = Storage.loadExpenses();
        if (expenses.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-12s | %-15s | %-10s | %s%n", "Date", "Category", "Amount", "Description");
        System.out.println("------------------------------------------------------------");
        for (Expense exp : expenses) {
            System.out.println(exp);
        }
    }

    private static void analyticsFlow() {
        System.out.println("\n--- Financial Analytics ---");
        List<Expense> expenses = Storage.loadExpenses();
        if (expenses.isEmpty()) {
            System.out.println("Not enough data for analytics.");
            return;
        }
        double total = Analytics.getTotalSpending(expenses);
        System.out.printf("💰 Total Spending: $%.2f%n", total);
        System.out.println("\n📊 Spending by Category:");
        Map<String, Double> breakdown = Analytics.getSpendingByCategory(expenses);
        for (Map.Entry<String, Double> entry : breakdown.entrySet()) {
            System.out.printf("   - %s: $%.2f%n", entry.getKey(), entry.getValue());
        }
        Expense highest = Analytics.getHighestExpense(expenses);
        if (highest != null) {
            System.out.printf("\n🚀 Highest Expense: %s ($%.2f)%n", highest.getDescription(), highest.getAmount());
        }
    }
}
