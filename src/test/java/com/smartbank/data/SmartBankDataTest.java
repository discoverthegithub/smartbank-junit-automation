package com.smartbank.data;

import com.smartbank.exception.SmartBankException;
import com.smartbank.model.CreditCard;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Data-Driven Validation (CSV)")
@Tag("slow")
class SmartBankDataTest {

    private static final String CSV_PATH = "src/test/resources/data/card_test_data.csv";

    @BeforeAll
    static void generateCSV() throws IOException {
        Files.createDirectories(Path.of("src/test/resources/data"));
        try (FileWriter writer = new FileWriter(CSV_PATH)) {
            writer.write("owner,limit,charge,expectedBalance\n");
            writer.write("John,1000,200,200\n");
            writer.write("Alice,5000,1000,1000\n");
            writer.write("Bob,2000,500,500\n");
            writer.write("Charlie,3000,3000,3000\n");
            writer.write("Dave,100,0,0\n");
        }
    }

    @ParameterizedTest @Tag("slow")
    @CsvFileSource(resources = "/data/card_test_data.csv", numLinesToSkip = 1)
    void should_ProcessChargesFromCSV_when_Invoked(String owner, double limit, double charge, double expected) {
        CreditCard card = new CreditCard(owner, limit);
        if (charge > 0) {
            card.charge(charge);
        }
        assertEquals(expected, card.getCurrentBalance(), 0.001);
    }

    @Test @Tag("slow")
    void should_ThrowException_when_CSVInputsAreInvalid() {
        // This is a manual test for invalid CSV logic
        CreditCard card = new CreditCard("Invalid User", 500);
        assertThrows(SmartBankException.class, () -> card.charge(-100));
    }
}
