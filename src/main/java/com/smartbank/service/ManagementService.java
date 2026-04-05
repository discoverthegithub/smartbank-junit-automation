package com.smartbank.service;

import com.smartbank.exception.SmartBankException;
import com.smartbank.model.CreditCard;
import com.smartbank.model.Employee;
import com.smartbank.model.InventoryItem;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ManagementService {
    private final String branchName;
    private int totalOperations;

    public ManagementService(String branchName) {
        if (branchName == null || branchName.trim().isEmpty()) {
            throw new SmartBankException("Branch name is mandatory");
        }
        this.branchName = branchName;
        this.totalOperations = 0;
    }

    public void logOperation(String description) {
        if (description == null || description.isEmpty()) return;
        totalOperations++;
        System.out.println("[" + LocalDateTime.now() + "] OP " + totalOperations + " (Branch " + branchName + "): " + description);
    }

    public double calculateTotalManagerCompensation(Employee boss, int subordinates) {
        if (subordinates < 0) throw new SmartBankException("Net count cannot be negative");
        double baseBonus = boss.calculateBonus();
        double netCompensation = boss.calculateMonthlyNet() + (baseBonus / 12);
        return netCompensation + (subordinates * 50.0);
    }

    public boolean validateItemStockValue(InventoryItem item, double maxAllowedValue) {
        if (maxAllowedValue <= 0) throw new SmartBankException("Max allowed value must be positive");
        return item.calculateTotalValue() <= maxAllowedValue;
    }

    public void auditCreditCard(CreditCard card) {
        if (card.getCurrentBalance() > (card.getCreditLimit() * 0.9)) {
            card.blockCard();
            logOperation("Card " + card.getCardNumber() + " blocked due to high utilization.");
        } else {
            logOperation("Card " + card.getCardNumber() + " audit passed.");
        }
    }

    public String getBranchName() { return branchName; }
    public int getTotalOperations() { return totalOperations; }
}
