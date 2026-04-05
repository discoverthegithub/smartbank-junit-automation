package com.smartbank;

import com.smartbank.exception.SmartBankException;
import com.smartbank.model.Employee;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Employee Management Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeeTest {

    private Employee employee;
    private final String id = "E101";
    private final String name = "Alice";
    private final double salary = 60000.0; // Monthly Net will be 4000 (Tax 20%)

    @BeforeEach
    void setup() {
        employee = new Employee(id, name, salary);
    }

    // --- Positive Tests ---
    @Test @Order(1) @Tag("fast")
    void should_Initialize_when_ProvidedValidDetails() {
        assertEquals(id, employee.getEmpId());
        assertEquals(name, employee.getName());
        assertEquals(salary, employee.getYearlySalary());
        assertEquals(3, employee.getPerformanceRating());
    }

    @Test @Order(2) @Tag("fast")
    void should_CalculateMonthlyNet_when_SalaryIsHigh() {
        // 60000 * 0.8 / 12 = 4000
        assertEquals(4000, employee.calculateMonthlyNet(), 0.001);
    }

    @Test @Order(3) @Tag("fast")
    void should_CalculateLowTaxMonthly_when_SalaryIsLow() {
        Employee lowPay = new Employee("E2", "Bob", 15000.0); // 5% Tax
        // 15000 * 0.95 / 12 = 1187.5
        assertEquals(1187.5, lowPay.calculateMonthlyNet(), 0.001);
    }

    @Test @Order(4) @Tag("fast")
    void should_UpdatePerformanceRating_when_Authorized() {
        employee.updateRating(5);
        assertEquals(5, employee.getPerformanceRating());
    }

    @Test @Order(5) @Tag("fast")
    void should_RewardBonus_when_PerformanceRatingHigh() {
        employee.updateRating(5);
        // Base bonus (5% of 60k) = 3000. Rating 5 = 3x = 9000
        assertEquals(9000, employee.calculateBonus());
    }

    @Test @Order(6) @Tag("fast")
    void should_IncreaseSalary_when_Promoted() {
        employee.promoteEmployee(10.0);
        assertEquals(66000.0, employee.getYearlySalary());
    }

    @Test @Order(7) @Tag("fast")
    void should_TrackHistory_when_SalaryOrRatingChanges() {
        employee.promoteEmployee(5.0);
        employee.updateRating(4);
        List<String> feedback = employee.getFeedback();
        assertTrue(feedback.size() >= 3);
    }

    // --- Negative Tests ---
    @Test @Order(8) @Tag("fast")
    void should_ThrowException_when_SalaryIsInvalid() {
        assertThrows(SmartBankException.class, () -> new Employee("X1", "X", -100));
    }

    @Test @Order(9) @Tag("fast")
    void should_ThrowException_when_RatingIsOutOfBounds() {
        assertThrows(SmartBankException.class, () -> employee.updateRating(0));
        assertThrows(SmartBankException.class, () -> employee.updateRating(6));
    }

    @Test @Order(10) @Tag("fast")
    void should_ThrowException_when_RaiseIsTooLarge() {
        assertThrows(SmartBankException.class, () -> employee.promoteEmployee(51.0));
    }

    @Test @Order(11) @Tag("fast")
    void should_ThrowException_when_NameIsNull() {
        assertThrows(SmartBankException.class, () -> new Employee("X1", null, 50000));
    }

    // --- Boundary Tests ---
    @Test @Order(12) @Tag("fast")
    void should_CalculateMiddleTax_when_SalaryAtLimit() {
        Employee midPay = new Employee("E3", "Charlie", 25000.0); // 10% tax
        // 25000 * 0.9 / 12 = 1875
        assertEquals(1875, midPay.calculateMonthlyNet(), 0.001);
    }

    @Test @Order(13) @Tag("fast")
    void should_AcceptExactLimit_when_PromotionMaxPercent() {
        employee.promoteEmployee(50.0);
        assertEquals(90000, employee.getYearlySalary());
    }

    // --- Parameterized Tests ---
    @ParameterizedTest @Tag("fast") @Order(14)
    @ValueSource(ints = {1, 2, 4})
    void should_UpdateRating_when_AuthorizedBatch(int rate) {
        employee.updateRating(rate);
        assertEquals(rate, employee.getPerformanceRating());
    }

    @ParameterizedTest @Tag("fast") @Order(15)
    @CsvSource({"10000,5,1500", "30000,3,1500", "100000,5,15000"})
    void should_CalculateCorrectBonus_when_InputProvided(double sal, int rating, double expectedBonus) {
        Employee e = new Employee("E_PARAM", "Param", sal);
        e.updateRating(rating);
        assertEquals(expectedBonus, e.calculateBonus());
    }
}
