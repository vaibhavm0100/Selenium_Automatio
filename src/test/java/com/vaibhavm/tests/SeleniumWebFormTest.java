package com.vaibhavm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import com.vaibhavm.tests.pages.SeleniumWebFormPage;

public class SeleniumWebFormTest extends BaseTest {

    @Test
    public void userCanSubmitBasicWebForm() {
        SeleniumWebFormPage form = new SeleniumWebFormPage(driver);
        form.open();
        form.enterText("Vaibhav QA practice");
        form.selectOption("Two");
        form.enableCheckbox();
        form.submit();

        String confirmation = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(By.id("message"))).getText();

        Assert.assertEquals(confirmation, "Received!",
            "The demo form should display its submission confirmation");
    }
}
