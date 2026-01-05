package org.example;

import java.util.List;

public class Expense {

    private String id;
    private User paidBy;
    private double totalAmount;
    private List<Split> split;

    public Expense(String id, User paidBy, double totalAmount) {
        this.id = id;
        this.paidBy = paidBy;
        this.totalAmount = totalAmount;
        this.split = split;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public List<Split> getSplit() {
        return split;
    }

    public String getId() {
        return id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
