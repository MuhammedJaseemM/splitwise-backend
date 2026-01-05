package org.example;

import java.util.ArrayList;
import java.util.List;

public class EqualSplitStrategy implements SplitStrategy{

    public List<Split> calculateSplit(double totalAmount, List<User> users, List<Double> amounts){
        List<Split> splits = new ArrayList<>();
        int numUsers = users.size();
        double splitAmount = totalAmount / numUsers;
        for (User user: users) {
            splits.add(new Split(user, splitAmount));
        }
        return splits;
    }
}
