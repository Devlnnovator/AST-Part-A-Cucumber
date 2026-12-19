# Automated Software Testing Lab Project
## Part A - Behaviour Driven Development with Cucumber

### Project Overview
This project demonstrates Behaviour Driven Development
(BDD) using a shopping cart system. It verifies product
quantities, item removal, discounts, shipping charges,
subtotal calculations and exception handling.

### Tools and Technologies
- Java 17
- Apache Maven 3.10.3
- Cucumber 7.18.1
- JUnit 5.10.2
- Visual Studio Code
- Git and GitHub

### Project Structure
- src/main/java/shop/Cart.java
- src/test/java/shop/CartSteps.java
- src/test/java/shop/RunCucumberTest.java
- src/test/resources/features/cart.feature
- src/test/resources/junit-platform.properties
- reports/cucumber-report.html
- reports/cucumber-report.json
- pom.xml
- README.md

### Features Implemented
- Gherkin scenarios
- Parameterized and reusable step definitions
- Shopping cart business logic
- Negative scenarios and exception handling
- Background and Scenario Outline
- Data Tables
- Custom money parameter type
- Before, After and AfterStep hooks
- Tag-based test execution
- HTML and JSON reporting
- Scenario state isolation

### How to Run All Tests

Open a terminal in the Part_A_Cucumber folder and run:

```bash
mvn test
```

### Tag-Based Execution

Smoke tests:

```bash
mvn test "-Dcucumber.filter.tags=@smoke"
```

Regression tests:

```bash
mvn test "-Dcucumber.filter.tags=@regression"
```

Negative tests:

```bash
mvn test "-Dcucumber.filter.tags=@negative"
```

Exclude negative-tagged tests:

```bash
mvn test "-Dcucumber.filter.tags=not @negative"
```

### Final Test Results

| Result | Count |
|---|---:|
| Total tests | 19 |
| Passed | 19 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pass rate | 100% |

### Generated Reports

- HTML: reports/cucumber-report.html
- JSON: reports/cucumber-report.json

Open the HTML report in a web browser to view
the detailed test results.

Run all tests again after tag-based execution
to regenerate the complete reports.

### Conclusion

The shopping cart system was successfully tested
using Cucumber and JUnit. All 19 test cases passed,
demonstrating the tested functionality, reusable
step definitions and expected error handling.

### Shared State and Dependency Injection

- Cucumber PicoContainer 7.18.1
- World.java manages shared scenario state.
- CartSteps.java handles shopping cart operations.
- ErrorSteps.java verifies expected exceptions.
- Constructor injection shares the World object.

All three required error rules are tested successfully.
All 19 test cases pass.