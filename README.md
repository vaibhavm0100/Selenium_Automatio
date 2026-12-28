# Selenium Automation Testing Portfolio

A Java-based UI automation portfolio using Selenium WebDriver, TestNG, and Maven.

## Projects

| Project | Focus | Implementation status |
|---|---|---|
| [01 — SauceDemo](./projects/01-saucedemo/README.md) | Login, inventory, cart | TestNG test class added; execution pending |
| [02 — OrangeHRM](./projects/02-orangehrm/README.md) | Valid and invalid login | Page object and TestNG tests added; execution pending |
| [03 — ParaBank](./projects/03-parabank/README.md) | Invalid login validation | Page object and TestNG test added; execution pending |
| [04 — Web Forms](./projects/04-webforms/README.md) | Text, dropdown, checkbox, submit | Page object and TestNG test added; execution pending |

## Technology stack
- Java 21
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Git and GitHub

## Documentation
- [Local execution guide](./docs/EXECUTION_GUIDE.md)
- [Automation test case matrix](./docs/TEST_CASE_MATRIX.md)

## Run the full suite

```bash
mvn test
```

Run an individual test class:

```bash
mvn -Dtest=OrangeHrmLoginTest test
mvn -Dtest=ParaBankLoginTest test
mvn -Dtest=SeleniumWebFormTest test
```

## Engineering practices
- Keep locators and page actions in page objects.
- Prefer explicit waits over fixed sleeps.
- Use meaningful assertions and readable test names.
- Keep credentials and sensitive data out of source control.
- Publish pass/fail reports only after executing tests.

## Project status
Automation code scaffolds and TestNG suite entries have been committed for all four practice projects. Browser execution has not yet been performed or verified. Public demo applications may change their availability, credentials, or page markup.

## Author
**Vaibhav Mane** — [@vaibhavm0100](https://github.com/vaibhavm0100)
