package com.vaibhavm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vaibhavm.tests.pages.ParaBankLoginPage;

public class ParaBankLoginTest extends BaseTest {

    @Test
    public void invalidCredentialsDisplayLoginError() {
        ParaBankLoginPage loginPage = new ParaBankLoginPage(driver);
        loginPage.open();
        loginPage.submitCredentials("invalid_demo_user", "invalid_demo_password");

        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("could not be verified"),
            "ParaBank should reject invalid demo credentials");
    }
}
