# Coffee Cart Automation Framework

A comprehensive Selenium automation framework implementing Page Object Model with TestNG for the Coffee Cart application.

## Framework Features

- **Page Object Model**: Improved maintainability and reduced code duplication
- **TestNG Integration**: Parallel execution, parameterization, and detailed reports
- **Data-Driven Testing**: Excel-based test data management for scalability
- **Multi-Browser Support**: Chrome and Firefox support with easy configuration
- **Screenshot Capture**: Automatic screenshot capture on test failures
- **Configuration Management**: Centralized configuration through properties file

## Project Structure

```
coffee-cart-automation/
├── src/
│   ├── main/java/
│   │   └── com/coffeecart/
│   │       ├── pages/          # Page Object classes
│   │       ├── utils/          # Utility classes
│   │       ├── managers/       # Driver management
│   │       └── data/           # Data providers
│   └── test/java/
│       └── com/coffeecart/
│           ├── tests/          # Test classes
│           ├── listeners/      # TestNG listeners
│           └── suites/         # Test suites
├── src/test/resources/
│   ├── config.properties       # Configuration settings
│   ├── testdata.xlsx          # Test data
│   └── testng.xml             # TestNG configuration
└── output/
    ├── screenshots/           # Failure screenshots
    └── logs/                  # Execution logs
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox browser

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/sarath01sarath01/coffee-cart-automation.git
   cd coffee-cart-automation
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Configure test settings**
   - Update `src/test/resources/config.properties` with your preferences
   - Modify browser settings, URLs, and wait times as needed

4. **Prepare test data**
   - Update `src/test/resources/testdata.xlsx` with your test data
   - Follow the existing sheet structure for compatibility

## Running Tests

### Command Line Execution

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=MenuTests -Dbrowser=chrome

# Run with specific browser
mvn test -Dbrowser=firefox

# Run with TestNG XML
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

### IDE Execution

- Right-click on `testng.xml` and select "Run"
- Use TestNGRunner.java for programmatic execution

## Configuration

### Browser Configuration
```properties
# config.properties
browser=chrome          # chrome, firefox
url=https://coffee-cart.app/
```

### Wait Configuration
```properties
implicit.wait=10        # seconds
explicit.wait=10        # seconds
```

### Output Configuration
```properties
screenshot.path=output/screenshots/
log.path=output/logs/
```

## Reporting

- **TestNG Reports**: Generated in `target/surefire-reports/` directory
- **Screenshots**: Captured automatically on test failures
- **Console Logs**: Real-time test execution status
- **Custom Listeners**: Enhanced reporting with TestListener

## Best Practices Implemented

1. **Page Object Model**: Separate page classes for better maintainability
2. **Data-Driven Testing**: External test data management
3. **Configuration Management**: Centralized configuration
4. **Wait Strategies**: Explicit waits for reliable element interactions
5. **Error Handling**: Comprehensive exception handling
6. **Screenshot Capture**: Automatic failure documentation
7. **Parallel Execution**: Faster test execution with TestNG