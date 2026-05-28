package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "lockedLoginData")
    public Object[][] lockedLoginData() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "blankLoginData")
    public Object[][] blankLoginData() {
        return new Object[][]{
                {"", ""}
        };
    }

    @Test(dataProvider = "validLoginData")
    public void validLoginTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isProductsPageDisplayed());
    }

    @Test(dataProvider = "lockedLoginData")
    public void lockedUserValidationTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    @Test(dataProvider = "blankLoginData")
    public void emptyUsernamePasswordValidationTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.triggerBlankValidation();
        Assert.assertTrue(loginPage.getUsernameValidation().contains("Username is required"));
    }

    @Test(dataProvider = "validLoginData")
    public void logoutVerificationTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        loginPage.login(username, password);
        loginPage.clickMenu();
        loginPage.clickLogout();
        Assert.assertTrue(loginPage.verifyLogout());
    }
}
