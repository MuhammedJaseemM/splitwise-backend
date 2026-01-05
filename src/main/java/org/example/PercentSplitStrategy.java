package org.example;

import java.util.ArrayList;
import java.util.List;

public class PercentSplitStrategy implements SplitStrategy{

    public List<Split> calculateSplit(double totalAmount, List<User> users, List<Double> values){
        List<Split> splits = new ArrayList<>();
        for(int i = 0; i < users.size(); i++){
            double splitAmount = (values.get(i) / 100) * totalAmount;
            splits.add(new Split(users.get(i), splitAmount));
        }
        return splits;
    }
}
