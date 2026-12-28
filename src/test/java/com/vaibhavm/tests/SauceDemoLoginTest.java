package com.vaibhavm.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoLoginTest extends BaseTest {

    @Test
    public void standardUserCanLogIn() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(
            driver.findElement(By className("inventory_list")).isDisplayed(),
            "Inventory page should be visible after successful login"
        );
    }

    @Test
    public void invalidPasswordShowsError() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(
            driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed(),
            "An error message should be displayed for invalid credentials"
        );
    }
}
