# Project 01 — SauceDemo UI Automation

## Objective
Build a maintainable Java + Selenium + TestNG regression suite for a demo e-commerce application.

## Planned test scenarios
- Login with valid and invalid credentials.
- Verify inventory page, product details, and sorting.
- Add and remove products; validate cart badge and cart contents.
- Validate checkout required fields and invalid inputs.
- Verify order overview, confirmation, and logout.

## Technical approach
- Java 21, Selenium WebDriver, TestNG, and Maven.
- Page Object Model: keep locators/actions separate from test assertions.
- Use explicit waits and stable locators.
- Keep credentials and test data outside source code; never commit secrets.
- Capture screenshots and reports for failed runs.

## Completion checklist
- [ ] Implement page objects and test classes.
- [ ] Execute positive and negative scenarios.
- [ ] Add actual TestNG report and failure evidence.
- [ ] Document browser, driver, and application environment.

**Status:** Practice project scaffold. No pass/fail result is claimed until tests are executed.
