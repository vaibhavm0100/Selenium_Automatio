package com.vaibhavm.tests.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumWebFormPage {
    private static final String FORM_URL = "https://www.selenium.dev/selenium/web/web-form.html";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By textInput = By.id("my-text");
    private final By selectInput = By.id("my-select");
    private final By checkbox = By.id("my-check");
    private final By submitButton = By.cssSelector("button");

    public SeleniumWebFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(FORM_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(textInput));
    }

    public void enterText(String value) {
        driver.findElement(textInput).clear();
        driver.findElement(textInput).sendKeys(value);
    }

    public void selectOption(String visibleText) {
        new Select(driver.findElement(selectInput)).selectByVisibleText(visibleText);
    }

    public void enableCheckbox() {
        if (!driver.findElement(checkbox).isSelected()) {
            driver.findElement(checkbox).click();
        }
    }

    public void submit() {
        driver.findElement(submitButton).click();
    }
}
