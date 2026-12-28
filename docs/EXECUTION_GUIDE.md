# Selenium Automation — Local Execution Guide

## Prerequisites
- JDK 21
- Maven 3.9+
- Google Chrome installed
- Internet access to the selected public demo site

## Run the current TestNG suite
From the repository root:

```bash
mvn clean test
```

Selenium Manager attempts to resolve a compatible browser driver automatically. If browser/driver setup fails, check the installed Chrome version, network access, and Selenium Manager logs.

## Current implemented tests
The current Java test class is `com.vaibhavm.tests.SauceDemoLoginTest`. It includes:
- Successful standard-user login
- Invalid password error
- Add one product to cart
- Remove the product from cart

## Reports
After a successful Maven run, review the TestNG/Surefire output under `target/surefire-reports/`. Do not publish pass/fail counts until the suite has actually run.

## Troubleshooting
- Confirm Java: `java -version`
- Confirm Maven: `mvn -version`
- Close stale Chrome processes before retrying.
- Check that the public demo site is reachable.
- Do not hard-code personal credentials or tokens.
