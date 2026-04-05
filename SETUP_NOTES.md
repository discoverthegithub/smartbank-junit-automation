# SmartBank - Advanced JUnit 5 Automation Framework Implementation

## Overview
This repository contains a robust, data-driven unit testing framework for the **SmartBank** system. The project was developed as a custom Java system (Task 1) with 6 core classes and a comprehensive test suite of 60+ unit tests across 4 modules (Task 2). It features CSV-driven testing (Task 3), parallel execution (Task 4), and JaCoCo coverage reporting (Task 5).

## Project Structure
- `src/main/java/com/smartbank/model`: Domain models (CreditCard, Employee, InventoryItem).
- `src/main/java/com/smartbank/service`: Business logic (ManagementService).
- `src/main/java/com/smartbank/exception`: Custom exception hierarchy (SmartBankException, InsufficientCreditException).
- `src/test/java/com/smartbank`: Unit tests following the AAA pattern.
- `src/test/resources/data`: CSV and external data sources for parameterized testing.

## Key Features
- **AAA Pattern**: All tests follow the Arrange-Act-Assert structure.
- **Naming Convention**: Tests are named `should_<behavior>_when_<condition>`.
- **Data-Driven**: Integration with CSV files for dynamic test inputs.
- **Test Orchestration**: Grouped into `@Tag("fast")` and `@Tag("slow")` suites.
- **Parallelism**: Configuration enabled in `pom.xml` for concurrent execution.
- **Coverage**: Minimum 70% branch and line coverage target using JaCoCo.

## Setup Instructions
1. **Prerequisites**: JDK 17+ and Maven.
2. **Build**: Run `mvn clean install`.
3. **Execute All Tests**: Run `mvn test`.
4. **Run Suites**: 
   - Fast tests: `mvn test -Dgroups="fast"`
   - Slow tests: `mvn test -Dgroups="slow"`
5. **Coverage Report**: Located at `target/site/jacoco/index.html` after running tests.

## Tools Used
- JUnit 5.10.1
- Apache Maven
- JaCoCo 0.8.11
- OpenCSV 5.8
- Java 17
