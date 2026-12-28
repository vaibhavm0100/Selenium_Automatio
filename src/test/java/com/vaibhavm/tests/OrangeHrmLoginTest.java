package com.vaibhavm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vaibhavm.tests.pages.OrangeHrmLoginPage;

public class OrangeHrmLoginTest extends BaseTest {

    @Test
    public void validAdminCredentialsOpenDashboard() {
        OrangeHrmLoginPage loginPage = new OrangeHrmLoginPage(driver);
        loginPage.open();
        // Public OrangeHRM demo credentials; replace if the demo provider changes them.
        loginPage.login("Admin", "admin123");

        Assert.assertTrue(loginPage.isDashboardVisible(),
            "Dashboard should be visible after a successful demo login");
    }

    @Test
    public void invalidPasswordShowsLoginError() {
        OrangeHrmLoginPage loginPage = new OrangeHrmLoginPage(driver);
        loginPage.open();
        loginPage.login("Admin", "invalid-password");

        Assert.assertTrue(loginPage.getLoginError().toLowerCase().contains("invalid"),
            "An invalid-credentials message should be displayed");
    }
}
