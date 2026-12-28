# Project 02 — OrangeHRM UI Automation

## Objective
Practice maintainable browser automation for authentication in the public OrangeHRM demo environment.

## Implemented automation
- Valid demo admin login and dashboard visibility assertion.
- Invalid-password login and error-message assertion.
- Page Object Model class: `OrangeHrmLoginPage`.
- TestNG class: `OrangeHrmLoginTest`.
- Included in the root `testng.xml` suite.

## Technical approach
- Java 21, Selenium WebDriver, TestNG, and Maven.
- Explicit waits and reusable page object methods.
- Locators target the current public demo login page.

## Run
From the repository root:

```bash
mvn -Dtest=OrangeHrmLoginTest test
```

The public demo may change its credentials, markup, or availability. Confirm the current demo credentials before treating a failure as an application defect.

## Status
**Code scaffold committed; browser execution and TestNG results are not yet verified.**
