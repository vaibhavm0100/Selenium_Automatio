package com.vaibhavm.tests.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ParaBankLoginPage {
    private static final String LOGIN_URL =
        "https://parabank.parasoft.com/parabank/index.htm";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginButton = By.cssSelector("input.button[value='Log In']");
    private final By errorMessage = By.cssSelector("#rightPanel p.error");

    public ParaBankLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(LOGIN_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
    }

    public void submitCredentials(String user, String pass) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
