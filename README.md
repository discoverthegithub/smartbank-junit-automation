# Banking System — Advanced JUnit 5 Testing Framework
### CS Software Testing | Assignment #03 | Spring 2026 | FAST CFD

---

## Project Structure

```
banking-system/
├── src/
│   ├── main/java/com/bank/
│   │   ├── model/
│   │   │   ├── BankAccount.java       ← Core account model
│   │   │   ├── Customer.java          ← Customer management
│   │   │   ├── Loan.java              ← Loan & EMI calculations
│   │   │   └── Transaction.java       ← Transaction records
│   │   ├── service/
│   │   │   ├── InterestCalculator.java ← SI/CI calculations
│   │   │   └── TransactionService.java ← Transaction management
│   │   └── exception/
│   │       ├── InsufficientFundsException.java
│   │       └── InvalidAmountException.java
│   └── test/java/com/bank/
│       ├── BankAccountTest.java        ← Task 2: 15 unit tests
│       ├── CustomerTest.java           ← Task 2: 15 unit tests
│       ├── LoanTest.java               ← Task 2: 15 unit tests
│       ├── InterestCalculatorTest.java ← Task 2: 15 unit tests
│       ├── TransactionServiceTest.java ← Task 2: 15 unit tests
│       ├── ExcelDrivenTest.java        ← Task 3: Excel data-driven
│       ├── FastTestSuite.java          ← Task 4: @Tag("fast") suite
│       ├── SlowTestSuite.java          ← Task 4: @Tag("slow") suite
│       └── FullTestSuite.java          ← Task 4: All tests suite
│   └── test/resources/
│       ├── deposit_test_data.csv       ← Task 3: CSV data
│       ├── bank_test_data.xlsx         ← Task 3: Excel data (4 sheets)
│       └── junit-platform.properties  ← Task 4: Parallel config
├── pom.xml                             ← Maven + JUnit5 + JaCoCo + POI
└── README.md
```

---

## Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| JDK  | 17+     | https://adoptium.net |
| Maven | 3.8+  | https://maven.apache.org |
| VS CODE |
| Git  | Any     | https://git-scm.com |

---

## Quick Start (Step by Step)

### 1. Clone / Open in IntelliJ
```bash
# If you pushed to GitHub already:
git clone https://github.com/YOUR_USERNAME/banking-system.git
cd banking-system

# OR just open the folder directly in IntelliJ:
# File → Open → select the banking-system folder
```

### 2. Let Maven Download Dependencies
IntelliJ will auto-import. Or run:
```bash
mvn clean install -DskipTests
```

### 3. Run ALL Tests
```bash
mvn test
```

### 4. Run Only FAST Tests
```bash
mvn test -Dgroups="fast"
```

### 5. Run Only SLOW Tests
```bash
mvn test -Dgroups="slow"
```

### 6. Run Integration Tests
```bash
mvn test -Dgroups="integration"
```

### 7. Generate JaCoCo Coverage Report
```bash
mvn test
# Report will be at: target/site/jacoco/index.html
# Open this file in your browser to see coverage
```

---

## Task Summary

| Task | Description | Files |
|------|-------------|-------|
| Task 1 | Project setup, 6 classes built | All `src/main/` files |
| Task 2 | 75+ unit tests across 5 classes | `*Test.java` files |
| Task 3 | CSV + Excel data-driven tests | `ExcelDrivenTest.java`, `.csv`, `.xlsx` |
| Task 4 | Parallel execution + suites + tags | `*Suite.java`, `junit-platform.properties` |
| Task 5 | JaCoCo code coverage ≥ 70% | `pom.xml` JaCoCo plugin |

---

## Test Categories

Every test follows the **AAA pattern** (Arrange → Act → Assert) and is named:

```
should_<ExpectedBehavior>_when_<Condition>
```

| Tag | Description | Run Command |
|-----|-------------|-------------|
| `@Tag("fast")` | Unit tests, no I/O | `mvn test -Dgroups="fast"` |
| `@Tag("slow")` | Complex/heavy tests | `mvn test -Dgroups="slow"` |
| `@Tag("integration")` | Multi-component tests | `mvn test -Dgroups="integration"` |

---

## Excel Test Data Sheets (`bank_test_data.xlsx`)

| Sheet | Category | Rows | Description |
|-------|----------|------|-------------|
| Valid | Correct inputs | 7 | Normal deposits that should succeed |
| Invalid | Wrong inputs | 7 | Negative/zero amounts that should throw exceptions |
| Edge | Boundary values | 7 | Minimum/maximum boundary cases |
| Stress | Large inputs | 7 | Large amounts testing system limits |

---

## Coverage Target

- **Line Coverage:** ≥ 70%
- **Branch Coverage:** ≥ 70%
- Report location: `target/site/jacoco/index.html`

---

## Tools Used

- **JUnit 5.10.1** — Testing framework
- **Apache POI 5.2.5** — Excel file reading
- **OpenCSV 5.8** — CSV file reading
- **JaCoCo 0.8.11** — Code coverage
- **Maven Surefire 3.2.2** — Parallel test execution
- **IntelliJ IDEA** — IDE
- **Java 17** — Language

---
