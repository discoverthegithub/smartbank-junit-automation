package com.smartbank;

import com.smartbank.exception.InsufficientCreditException;
import com.smartbank.exception.SmartBankException;
import com.smartbank.model.CreditCard;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CreditCard Lifecycle Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CreditCardTest {

    private CreditCard card;
    private final String owner = "John Doe";
    private final double limit = 1000.0;

    @BeforeEach
    void init() {
        card = new CreditCard(owner, limit);
    }

    // --- Positive Tests ---
    @Test @Order(1) @Tag("fast")
    void should_BeCreated_when_ValidInputProvided() {
        assertNotNull(card.getCardNumber());
        assertEquals(owner, card.getOwnerName());
        assertEquals(limit, card.getCreditLimit());
        assertEquals(0, card.getCurrentBalance());
        assertFalse(card.isBlocked());
    }

    @Test @Order(2) @Tag("fast")
    void should_UpdateBalance_when_ChargeIsMade() {
        card.charge(200.0);
        assertEquals(200.0, card.getCurrentBalance());
        assertEquals(800.0, card.getAvailableCredit());
    }

    @Test @Order(3) @Tag("fast")
    void should_DecreaseBalance_when_PaymentReceived() {
        card.charge(500.0);
        card.makePayment(300.0);
        assertEquals(200.0, card.getCurrentBalance());
    }

    @Test @Order(4) @Tag("fast")
    void should_UpdateLimit_when_IncreaseLimitCalled() {
        card.increaseLimit(500.0);
        assertEquals(1500.0, card.getCreditLimit());
    }

    @Test @Order(5) @Tag("fast")
    void should_EffectivelyBlock_when_BlockCardCalled() {
        card.blockCard();
        assertTrue(card.isBlocked());
    }

    @Test @Order(6) @Tag("fast")
    void should_ResetBlock_when_UnblockCardCalled() {
        card.blockCard();
        card.unblockCard();
        assertFalse(card.isBlocked());
    }

    @Test @Order(7) @Tag("fast")
    void should_AddLogs_when_TransactionsOccur() {
        card.charge(100.0);
        List<String> logs = card.getLogs();
        assertTrue(logs.size() >= 2);
    }

    // --- Negative Tests ---
    @Test @Order(8) @Tag("fast")
    void should_ThrowException_when_ChargingNegativeAmount() {
        assertThrows(SmartBankException.class, () -> card.charge(-50.0));
    }

    @Test @Order(9) @Tag("fast")
    void should_ThrowException_when_PayingMoreThanBalance() {
        card.charge(100.0);
        assertThrows(SmartBankException.class, () -> card.makePayment(150.0));
    }

    @Test @Order(10) @Tag("fast")
    void should_ThrowException_when_ChargingBlockedCard() {
        card.blockCard();
        assertThrows(SmartBankException.class, () -> card.charge(10.0));
    }

    // --- Boundary/Exception Tests ---
    @Test @Order(11) @Tag("fast")
    void should_ThrowInsufficientCredit_when_LimitExceeded() {
        assertThrows(InsufficientCreditException.class, () -> card.charge(1001.0));
    }

    @Test @Order(12) @Tag("fast")
    void should_Success_when_ChargingExactlyLimit() {
        card.charge(1000.0);
        assertEquals(1000.0, card.getCurrentBalance());
        assertEquals(0, card.getAvailableCredit());
    }

    // --- Parameterized Tests ---
    @ParameterizedTest @Tag("fast") @Order(13)
    @ValueSource(doubles = {10.0, 50.0, 999.0})
    void should_ChargeVariousAmounts_when_WithinLimit(double amount) {
        card.charge(amount);
        assertEquals(amount, card.getCurrentBalance());
    }

    @ParameterizedTest @Tag("fast") @Order(14)
    @CsvSource({"100,20,80", "500,500,0", "250.50,150.25,100.25"})
    void should_CalculateBalance_when_ChargeAndPay(double charge, double pay, double expected) {
        card.charge(charge);
        card.makePayment(pay);
        assertEquals(expected, card.getCurrentBalance(), 0.001);
    }

    @Test @Order(15) @Tag("fast")
    void should_ThrowException_when_OwnerNameIsEmpty() {
        assertThrows(SmartBankException.class, () -> new CreditCard("", 1000));
    }
}
