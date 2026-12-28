# Project 03 — ParaBank UI Automation

## Objective
Automate a safe negative authentication scenario on the public ParaBank demo using synthetic test data only.

## Implemented automation
- Invalid username/password submission.
- Assertion for the demo application's invalid-credentials message.
- Page Object Model class: `ParaBankLoginPage`.
- TestNG class: `ParaBankLoginTest`.
- Included in the root `testng.xml` suite.

## Technical approach
- Java 21, Selenium WebDriver, TestNG, and Maven.
- Explicit wait for the visible login error.
- Synthetic invalid values only; no real banking information is used.

## Run
```bash
mvn -Dtest=ParaBankLoginTest test
```

## Status
**Code scaffold committed; browser execution and TestNG results are not yet verified.**
