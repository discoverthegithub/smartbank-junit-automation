package com.smartbank;

import com.smartbank.exception.SmartBankException;
import com.smartbank.model.CreditCard;
import com.smartbank.model.Employee;
import com.smartbank.model.InventoryItem;
import com.smartbank.service.ManagementService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Management Service Interactions")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ManagementServiceTest {

    private ManagementService service;
    private final String branch = "Central Branch";

    @BeforeEach
    void setup() {
        service = new ManagementService(branch);
    }

    // --- Positive Tests ---
    @Test @Order(1) @Tag("fast")
    void should_Initialize_when_ProvidedValidDetails() {
        assertEquals(branch, service.getBranchName());
        assertEquals(0, service.getTotalOperations());
    }

    @Test @Order(2) @Tag("fast")
    void should_LogOperations_when_Invoked() {
        service.logOperation("Audit started");
        service.logOperation("Audit finished");
        assertEquals(2, service.getTotalOperations());
    }

    @Test @Order(3) @Tag("fast")
    void should_CalculateManagerComp_when_ProvidedValidBoss() {
        Employee boss = new Employee("M1", "Big Boss", 120000.0);
        // Monthly Net (20% tax): 8000. Bonus (Rating 3): 6000. Monthly bonus: 500. Total check: 8500.
        // Subordinates 5 * 50 = 250. Total: 8750.
        double totalComp = service.calculateTotalManagerCompensation(boss, 5);
        assertEquals(8750.0, totalComp, 0.001);
    }

    @Test @Order(4) @Tag("fast")
    void should_ValidateItemValue_when_WithinLimits() {
        InventoryItem item = new InventoryItem("I", "I", 100, 50.0); // 5000 total
        boolean isValid = service.validateItemStockValue(item, 10000);
        assertTrue(isValid);
    }

    @Test @Order(5) @Tag("fast")
    void should_AuditCreditCard_when_UtilizationValid() {
        CreditCard card = new CreditCard("Client", 5000.0);
        card.charge(100.0);
        service.auditCreditCard(card);
        assertFalse(card.isBlocked());
    }

    @Test @Order(6) @Tag("fast")
    void should_BlockCard_when_UtilizationHigh() {
        CreditCard card = new CreditCard("Client", 1000.0);
        card.charge(950.0); // 95% utilization
        service.auditCreditCard(card);
        assertTrue(card.isBlocked());
    }

    @Test @Order(7) @Tag("fast")
    void should_DoNothing_when_LogDescriptionEmpty() {
        service.logOperation("");
        assertEquals(0, service.getTotalOperations());
    }

    // --- Negative Tests ---
    @Test @Order(8) @Tag("fast")
    void should_ThrowException_when_BranchNameIsEmpty() {
        assertThrows(SmartBankException.class, () -> new ManagementService(""));
    }

    @Test @Order(9) @Tag("fast")
    void should_ThrowException_when_StockBoundaryIsNegative() {
        InventoryItem item = new InventoryItem("I", "I", 1, 10);
        assertThrows(SmartBankException.class, () -> service.validateItemStockValue(item, -1));
    }

    @Test @Order(10) @Tag("fast")
    void should_ThrowException_when_SubordinatesCountNegative() {
        Employee e = new Employee("E", "E", 100);
        assertThrows(SmartBankException.class, () -> service.calculateTotalManagerCompensation(e, -5));
    }

    @Test @Order(11) @Tag("fast")
    void should_HandleUnauthorizedCard_whenNullAudit() {
        assertThrows(NullPointerException.class, () -> service.auditCreditCard(null));
    }

    // --- Boundary Tests ---
    @Test @Order(12) @Tag("fast")
    void should_AuditSuccess_when_UtilizationExactly90Perc() {
        CreditCard card = new CreditCard("X", 1000.0);
        card.charge(900.0);
        service.auditCreditCard(card);
        assertFalse(card.isBlocked());
    }

    @Test @Order(13) @Tag("fast")
    void should_ReturnZeroExtra_when_NoSubordinates() {
        Employee boss = new Employee("M", "Boss", 24000); // Net 1800. Bonus 1200 / 12 = 100. Total 1900.
        double totalComp = service.calculateTotalManagerCompensation(boss, 0);
        assertEquals(1900.0, totalComp, 0.001);
    }

    // --- Parameterized Tests ---
    @ParameterizedTest @Tag("fast") @Order(14)
    @CsvSource({"1000, 50, true", "1000, 1000, true", "1000, 1500, false"})
    void should_ValidateItemValues_when_Parametrized(double limit, double totalVal, boolean expected) {
        InventoryItem item = new InventoryItem("I", "I", 1, totalVal);
        assertEquals(expected, service.validateItemStockValue(item, limit));
    }

    @Test @Order(15) @Tag("fast")
    void should_CountOpsCorrectAcrossMultipleCalls() {
        service.logOperation("Op 1");
        service.logOperation("Op 2");
        service.logOperation("Op 3");
        assertEquals(3, service.getTotalOperations());
    }
}
