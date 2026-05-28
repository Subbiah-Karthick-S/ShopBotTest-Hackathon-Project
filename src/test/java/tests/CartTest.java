package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;

public class CartTest extends BaseTest {

    @DataProvider(name = "cartData")
    public Object[][] cartData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "cartData")
    public void addOneProductTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        Assert.assertEquals(cartPage.getCartCount(), 1);
    }

    @Test(dataProvider = "cartData")
    public void addTwoProductsTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.addSecondProduct();
        Assert.assertEquals(cartPage.getCartCount(), 2);
    }

    @Test(dataProvider = "cartData")
    public void removeProductTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        cartPage.removeProduct();
        Assert.assertEquals(cartPage.getCartItemCount(), 0);
    }

    @Test(dataProvider = "cartData")
    public void verifyCartRetainsProductsTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        CartPage cartPage = new CartPage(driver, wait, js);

        loginPage.login(username, password);
        cartPage.addFirstProduct();
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductDisplayed());
        cartPage.continueShopping();
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductDisplayed());
    }
}
