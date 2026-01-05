package org.example;

import java.util.HashMap;
import java.util.Map;

public class Balance {

    private Map<String, Double> balance = new HashMap<>();

    public void addAmount(User user, double amount) {
        balance.put(user.getId(),
                balance.getOrDefault(user.getId(), 0.0) + amount);
    }

    public void printBalance(Map<String, User> users) {
        for (String userId : balance.keySet()) {
            System.out.println(users.get(userId).getName() + ": " + balance.get(userId));
        }
    }
}
