package com.smartbank.model;

import com.smartbank.exception.SmartBankException;
import java.util.ArrayList;
import java.util.List;

public class InventoryItem {
    private final String itemId;
    private final String name;
    private int quantity;
    private double unitPrice;
    private final List<String> stockLogs;

    public InventoryItem(String itemId, String name, int initialQuantity, double unitPrice) {
        if (itemId == null || itemId.isEmpty()) throw new SmartBankException("Item ID is required");
        if (name == null || name.isEmpty()) throw new SmartBankException("Name is required");
        if (initialQuantity < 0) throw new SmartBankException("Initial quantity cannot be negative");
        if (unitPrice <= 0) throw new SmartBankException("Price must be positive");

        this.itemId = itemId;
        this.name = name;
        this.quantity = initialQuantity;
        this.unitPrice = unitPrice;
        this.stockLogs = new ArrayList<>();
        stockLogs.add("Initialized " + name + " with quantity " + initialQuantity);
    }

    public void addStock(int count) {
        if (count <= 0) throw new SmartBankException("Add count must be positive");
        this.quantity += count;
        stockLogs.add("Added stock: " + count + ". New Quantity: " + quantity);
    }

    public void removeStock(int count) {
        if (count <= 0) throw new SmartBankException("Remove count must be positive");
        if (count > quantity) {
            throw new SmartBankException("Insufficient stock. Current: " + quantity);
        }
        this.quantity -= count;
        stockLogs.add("Removed stock: " + count + ". New Quantity: " + quantity);
    }

    public void updateUnitPrice(double newPrice) {
        if (newPrice <= 0) throw new SmartBankException("New price must be positive");
        double oldPrice = this.unitPrice;
        this.unitPrice = newPrice;
        stockLogs.add("Price updated from " + oldPrice + " to " + newPrice);
    }

    public double calculateTotalValue() {
        return (double) quantity * unitPrice;
    }

    public boolean isLowStock(int threshold) {
        return quantity <= threshold;
    }

    // Getters
    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
}
