package com.smartbank;

import com.smartbank.exception.SmartBankException;
import com.smartbank.model.InventoryItem;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Inventory System Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class InventoryItemTest {

    private InventoryItem item;
    private final String id = "I001";
    private final String name = "Laptop";
    private final int quantity = 10;
    private final double price = 1200.0;

    @BeforeEach
    void setup() {
        item = new InventoryItem(id, name, quantity, price);
    }

    // --- Positive Tests ---
    @Test @Order(1) @Tag("fast")
    void should_Initialize_when_ProvidedValidDetails() {
        assertEquals(id, item.getItemId());
        assertEquals(name, item.getName());
        assertEquals(quantity, item.getQuantity());
        assertEquals(price, item.getUnitPrice());
    }

    @Test @Order(2) @Tag("fast")
    void should_IncreaseStock_when_Added() {
        item.addStock(5);
        assertEquals(15, item.getQuantity());
    }

    @Test @Order(3) @Tag("fast")
    void should_DecreaseStock_when_Removed() {
        item.removeStock(10);
        assertEquals(0, item.getQuantity());
    }

    @Test @Order(4) @Tag("fast")
    void should_UpdatePrice_when_NewValueProvided() {
        item.updateUnitPrice(1300.0);
        assertEquals(1300.0, item.getUnitPrice());
    }

    @Test @Order(5) @Tag("fast")
    void should_CalculateTotalValue_when_Invoked() {
        assertEquals(12000.0, item.calculateTotalValue());
    }

    @Test @Order(6) @Tag("fast")
    void should_ReturnTrue_when_StockIsLow() {
        item.removeStock(8);
        assertTrue(item.isLowStock(3));
    }

    @Test @Order(7) @Tag("fast")
    void should_ReturnFalse_when_StockIsSufficient() {
        assertFalse(item.isLowStock(5));
    }

    // --- Negative Tests ---
    @Test @Order(8) @Tag("fast")
    void should_ThrowException_when_StockIsRemovedInsufficiently() {
        assertThrows(SmartBankException.class, () -> item.removeStock(11));
    }

    @Test @Order(9) @Tag("fast")
    void should_ThrowException_when_StockAddAmountIsNegative() {
        assertThrows(SmartBankException.class, () -> item.addStock(-10));
    }

    @Test @Order(10) @Tag("fast")
    void should_ThrowException_when_StockRemoveAmountIsNegative() {
        assertThrows(SmartBankException.class, () -> item.removeStock(-10));
    }

    @Test @Order(11) @Tag("fast")
    void should_ThrowException_when_ItemPriceIsInvalid() {
        assertThrows(SmartBankException.class, () -> new InventoryItem("X", "X", 0, -100));
    }

    // --- Boundary Tests ---
    @Test @Order(12) @Tag("fast")
    void should_Succeed_when_RemovingEntireStock() {
        item.removeStock(10);
        assertEquals(0, item.getQuantity());
    }

    @Test @Order(13) @Tag("fast")
    void should_ReturnTrue_when_QuantityIsEqualThreshold() {
        assertTrue(item.isLowStock(10));
    }

    // --- Parameterized Tests ---
    @ParameterizedTest @Tag("fast") @Order(14)
    @ValueSource(ints = {1, 5, 100})
    void should_UpdateStock_when_MultipleValues(int count) {
        int initial = item.getQuantity();
        item.addStock(count);
        assertEquals(initial + count, item.getQuantity());
    }

    @ParameterizedTest @Tag("fast") @Order(15)
    @CsvSource({"100,500,50000", "150.5,10,1505", "2,100,200"})
    void should_CalculateTotalValue_when_Parametrized(double unit, int q, double expected) {
        InventoryItem ii = new InventoryItem("ID", "Item", q, unit);
        assertEquals(expected, ii.calculateTotalValue());
    }
}
