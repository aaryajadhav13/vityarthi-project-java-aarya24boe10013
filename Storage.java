import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Storage {
    private static final String FILE_NAME = "expenses.csv";

    public static void initFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println("date,category,amount,description");
            } catch (IOException e) {
                System.out.println("Error initializing file: " + e.getMessage());
            }
        }
    }

    public static void saveExpense(Expense expense) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            writer.println(expense.toCSV());
        } catch (IOException e) {
            System.out.println("Error saving expense: " + e.getMessage());
        }
    }

    public static List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return expenses;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { isHeader = false; continue; }
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    LocalDate date = LocalDate.parse(parts[0]);
                    String category = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String desc = parts[3];
                    expenses.add(new Expense(date, category, amount, desc));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }
}
