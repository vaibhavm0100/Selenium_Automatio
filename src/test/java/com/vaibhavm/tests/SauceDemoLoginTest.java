package com.vaibhavm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SauceDemoLoginTest extends BaseTest {

    private WebDriverWait waitForUi() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    private void loginAsStandardUser() {
        openLoginPage();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        waitForUi().until(ExpectedConditions.visibilityOfElementLocated(
            By.className("inventory_list")
        ));
    }

    @Test
    public void standardUserCanLogIn() {
        loginAsStandardUser();

        Assert.assertTrue(
            driver.findElement(By.className("inventory_list")).isDisplayed(),
            "Inventory page should be visible after successful login"
        );
    }

    @Test
    public void invalidPasswordShowsError() {
        openLoginPage();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        WebElement error = waitForUi().until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")
            )
        );
        Assert.assertTrue(error.isDisplayed(),
            "An error message should be displayed for invalid credentials");
    }

    @Test
    public void standardUserCanAddProductToCart() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        WebElement cartBadge = waitForUi().until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("shopping_cart_badge")
            )
        );
        Assert.assertEquals(cartBadge.getText(), "1",
            "Cart badge should show one item after adding a product");
    }

    @Test
    public void standardUserCanRemoveProductFromCart() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        Assert.assertTrue(
            driver.findElements(By.className("shopping_cart_badge")).isEmpty(),
            "Cart badge should disappear after removing the only product"
        );
    }
}
