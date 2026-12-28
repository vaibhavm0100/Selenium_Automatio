# Project 04 — Selenium Demo Web Form Automation

## Objective
Practice reusable UI automation for common form controls using Selenium's public demo web form.

## Implemented automation
- Open the demo web form and wait for the text field.
- Enter a text value.
- Select the visible option "Two".
- Enable the checkbox.
- Submit and assert the "Received!" confirmation.
- Page Object Model class: `SeleniumWebFormPage`.
- TestNG class: `SeleniumWebFormTest`.
- Included in the root `testng.xml` suite.

## Technical approach
- Java 21, Selenium WebDriver, TestNG, and Maven.
- Page Object Model and explicit waits.
- Uses the Selenium project's public practice form.

## Run
```bash
mvn -Dtest=SeleniumWebFormTest test
```

## Status
**Code scaffold committed; browser execution and TestNG results are not yet verified.**
