package org.example;

import java.util.List;

public interface SplitStrategy {

    List<Split> calculateSplit(double totalAmount, List<User> users, List<Double> amounts);
}
