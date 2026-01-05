package org.example;

import java.util.List;

public class ExpenseService {

    private final Balance balance = new Balance();

    public void addExpense(User paidBy, double totalAmount, List<User> users, SplitType splitType, List<Double> values) {
        SplitStrategy splitStrategy;
        switch(splitType) {
            case EQUAL:
                splitStrategy = new EqualSplitStrategy();
                break;
            case EXACT:
                splitStrategy = new ExactSplitStrategy();
                break;
            case PERCENT:
                splitStrategy = new PercentSplitStrategy();
                break;
            default:
                throw new IllegalArgumentException("Invalid Split Type");
        }
        List<Split> splits = splitStrategy.calculateSplit(totalAmount, users, values);

        for (Split split : splits) {
            balance.addAmount(split.getUser(), split.getAmount());
        }

    }

    public Balance getBalance() {
        return balance;
    }
}
