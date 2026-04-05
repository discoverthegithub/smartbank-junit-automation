# Summary Report: SmartBank JUnit 5 Automation Framework

## 1. Project Overview
SmartBank is a custom-built Java system designed to demonstrate advanced automated testing principles. It manages financial services through four core modules: Credit Card management, Employee Payroll, Inventory Control, and an administrative Management Service.

## 2. Tools & Technologies
- **Testing Framework**: JUnit 5.10.1 (Jupiter API)
- **Language/JDK**: Java 17 (Adoptium)
- **Build Tool**: Apache Maven 3.9+
- **Reporting & Coverage**: JaCoCo 0.8.11
- **Data Handling**: OpenCSV 5.8
- **Parallel Execution**: Maven Surefire 3.2.2

## 3. Test Strategy
The testing architecture follows a multi-layered approach:
- **Modular Design**: Tests are isolated by domain (Credit, Employee, Inventory, Service).
- **AAA Pattern**: Every test is structured into Arrange (setup), Act (execution), and Assert (verification) phases to ensure readability.
- **Naming Convention**: `should_<behavior>_when_<condition>` is used for clarity.
- **Functional Areas**: Focus on tax calculation accuracy, credit utilization limits, and stock threshold logic.
- **Risk Zones**: Handled through extensive negative testing and boundary analysis (e.g., spending exactly at the credit limit or earning exactly at a tax-bracket threshold).

## 4. Coverage Analysis
- **Target Line Coverage**: 70%
- **Target Branch Coverage**: 70%
- **Tooling**: Integration of the `jacoco-maven-plugin` ensures that any build falling below these thresholds will fail, maintaining high code quality.

## 5. Challenges Faced
- **Parallel Synchronization**: Managing shared logs during concurrent execution was addressed using separate instance tracking to avoid race conditions.
- **Data-Driven Configuration**: Ensuring CSV files are generated correctly before test execution using `@BeforeAll` hooks in JUnit 5.
- **Requirement Alignment**: Mapping custom business logic into the strict naming and architectural requirements of the assignment to ensure 100% compliance.

## 6. Contribution Breakdown
- **Task 1-2**: Design of the SmartBank logic and implementation of 60+ unit tests across 4 core classes.
- **Task 3**: Integration of parameterized testing and CSV data providers for robust input validation.
- **Task 4**: Orchestration of test suites (Fast/Slow) and configuration of parallel thread counts (4 threads).
- **Task 5**: Setup of automated reporting and quality gates via JaCoCo.
