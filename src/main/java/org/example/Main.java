package org.example;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        User u1 = new User("1", "A");
        User u2 = new User("2", "B");

        Map<String, User> users = Map.of(
                u1.getId(), u1,
                u2.getId(), u2
        );


        ExpenseService service = new ExpenseService();

        service.addExpense(u1, 100, List.of(u1, u2), SplitType.EQUAL, List.of());

        service.addExpense(u1, 100, List.of(u1, u2), SplitType.EXACT, List.of(45.0, 55.0));

        service.addExpense(u1, 100, List.of(u1, u2), SplitType.PERCENT, List.of(30.0, 40.0));

        service.getBalance().printBalance(users);
    }
}