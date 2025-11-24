import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Analytics {
    public static double getTotalSpending(List<Expense> expenses) {
        double total = 0;
        for (Expense exp : expenses) {
            total += exp.getAmount();
        }
        return total;
    }

    public static Map<String, Double> getSpendingByCategory(List<Expense> expenses) {
        Map<String, Double> breakdown = new HashMap<>();
        for (Expense exp : expenses) {
            breakdown.put(exp.getCategory(), 
                breakdown.getOrDefault(exp.getCategory(), 0.0) + exp.getAmount());
        }
        return breakdown;
    }

    public static Expense getHighestExpense(List<Expense> expenses) {
        if (expenses.isEmpty()) return null;
        Expense highest = expenses.get(0);
        for (Expense exp : expenses) {
            if (exp.getAmount() > highest.getAmount()) {
                highest = exp;
            }
        }
        return highest;
    }
}
