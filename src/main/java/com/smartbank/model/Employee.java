package com.smartbank.model;

import com.smartbank.exception.SmartBankException;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    private final String empId;
    private final String name;
    private double yearlySalary;
    private int performanceRating; // 1-5
    private final List<String> feedback;

    public Employee(String empId, String name, double yearlySalary) {
        if (empId == null || empId.isEmpty()) throw new SmartBankException("Employee ID is required");
        if (name == null || name.isEmpty()) throw new SmartBankException("Name is required");
        if (yearlySalary <= 0) throw new SmartBankException("Salary must be positive");

        this.empId = empId;
        this.name = name;
        this.yearlySalary = yearlySalary;
        this.performanceRating = 3; // default
        this.feedback = new ArrayList<>();
        feedback.add("Employee onboarded with salary " + yearlySalary);
    }

    public double calculateMonthlyNet() {
        double tax = (yearlySalary > 50000) ? 0.20 : (yearlySalary > 20000) ? 0.10 : 0.05;
        double netYearly = yearlySalary * (1 - tax);
        return netYearly / 12;
    }

    public void promoteEmployee(double raisePercent) {
        if (raisePercent <= 0 || raisePercent > 50) {
            throw new SmartBankException("Abnormal raise percentage: " + raisePercent);
        }
        double oldSalary = this.yearlySalary;
        this.yearlySalary += (this.yearlySalary * (raisePercent / 100));
        feedback.add("Promoted: Salary increased from " + oldSalary + " to " + yearlySalary);
    }

    public void updateRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new SmartBankException("Rating must be between 1 and 5");
        }
        this.performanceRating = rating;
        feedback.add("Performance rating updated to " + rating);
    }

    public double calculateBonus() {
        double baseBonus = yearlySalary * 0.05;
        return switch (performanceRating) {
            case 5 -> baseBonus * 3;
            case 4 -> baseBonus * 2;
            case 3 -> baseBonus;
            default -> 0;
        };
    }

    // Getters
    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public double getYearlySalary() { return yearlySalary; }
    public int getPerformanceRating() { return performanceRating; }
    public List<String> getFeedback() { return new ArrayList<>(feedback); }
}
