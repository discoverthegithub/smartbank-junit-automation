package com.smartbank.model;

import com.smartbank.exception.SmartBankException;
import com.smartbank.exception.InsufficientCreditException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CreditCard {
    private final String cardNumber;
    private final String ownerName;
    private double creditLimit;
    private double currentBalance;
    private boolean isBlocked;
    private final List<String> logs;

    public CreditCard(String ownerName, double creditLimit) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new SmartBankException("Owner name is required");
        }
        if (creditLimit < 100) {
            throw new SmartBankException("Minimum credit limit is 100");
        }
        this.cardNumber = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.ownerName = ownerName;
        this.creditLimit = creditLimit;
        this.currentBalance = 0;
        this.isBlocked = false;
        this.logs = new ArrayList<>();
        logs.add("Card issued to " + ownerName + " with limit " + creditLimit);
    }

    public void charge(double amount) {
        if (isBlocked) throw new SmartBankException("Card is currently blocked");
        if (amount <= 0) throw new SmartBankException("Charge amount must be positive");
        if (currentBalance + amount > creditLimit) {
            throw new InsufficientCreditException("Transaction exceeds credit limit");
        }
        currentBalance += amount;
        logs.add("Charged: " + amount + ". Current Balance: " + currentBalance);
    }

    public void makePayment(double amount) {
        if (amount <= 0) throw new SmartBankException("Payment amount must be positive");
        if (amount > currentBalance) {
            throw new SmartBankException("Cannot pay more than current balance");
        }
        currentBalance -= amount;
        logs.add("Payment received: " + amount + ". Remaining Balance: " + currentBalance);
    }

    public void blockCard() {
        this.isBlocked = true;
        logs.add("Card has been blocked");
    }

    public void unblockCard() {
        this.isBlocked = false;
        logs.add("Card has been unblocked");
    }

    public void increaseLimit(double extra) {
        if (extra <= 0) throw new SmartBankException("Increment must be positive");
        this.creditLimit += extra;
        logs.add("Limit increased by " + extra + ". New limit: " + creditLimit);
    }

    // Getters
    public String getCardNumber() { return cardNumber; }
    public String getOwnerName() { return ownerName; }
    public double getCreditLimit() { return creditLimit; }
    public double getCurrentBalance() { return currentBalance; }
    public boolean isBlocked() { return isBlocked; }
    public List<String> getLogs() { return new ArrayList<>(logs); }
    public double getAvailableCredit() { return creditLimit - currentBalance; }
}
