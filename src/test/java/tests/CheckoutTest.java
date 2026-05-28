package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;

public class CheckoutTest extends BaseTest {

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", "John", "Smith", "12345"}
        };
    }

    @Test(dataProvider = "checkoutData")
    public void checkoutWithValidDetailsTest(String username, String password, String firstName, String lastName, String postalCode) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getSummaryProduct().contains("Sauce Labs Backpack"));
    }

    @Test(dataProvider = "checkoutData")
    public void verifySummaryPageTest(String username, String password, String firstName, String lastName, String postalCode) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getSummaryProduct(), "Sauce Labs Backpack");
    }

    @Test(dataProvider = "checkoutData")
    public void verifyTotalPriceTest(String username, String password, String firstName, String lastName, String postalCode) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getTotalPrice().contains("Total: $32.39"));
    }

    @Test(dataProvider = "checkoutData")
    public void completeOrderTest(String username, String password, String firstName, String lastName, String postalCode) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test(dataProvider = "checkoutData")
    public void verifyConfirmationMessageTest(String username, String password, String firstName, String lastName, String postalCode) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.getConfirmationMessage().contains("Thank you"));
    }
}
