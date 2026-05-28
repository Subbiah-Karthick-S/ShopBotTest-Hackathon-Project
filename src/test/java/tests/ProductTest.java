package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @DataProvider(name = "productData")
    public Object[][] productData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "productData")
    public void verifyProductsDisplayedTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        ProductPage productPage = new ProductPage(driver, wait, js);

        loginPage.login(username, password);
        Assert.assertTrue(productPage.getProductCount() > 0);
    }

    @Test(dataProvider = "productData")
    public void sortByNameTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        ProductPage productPage = new ProductPage(driver, wait, js);

        loginPage.login(username, password);
        productPage.sortByName();
        Assert.assertEquals(productPage.getFirstProductName(), "Sauce Labs Backpack");
    }

    @Test(dataProvider = "productData")
    public void sortByPriceTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        ProductPage productPage = new ProductPage(driver, wait, js);

        loginPage.login(username, password);
        productPage.sortByPrice();
        Assert.assertEquals(productPage.getFirstProductPrice(), "$7.99");
    }

    @Test(dataProvider = "productData")
    public void openProductDetailTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        ProductPage productPage = new ProductPage(driver, wait, js);

        loginPage.login(username, password);
        String productName = productPage.getFirstProductName();
        productPage.openFirstProduct();
        Assert.assertEquals(productPage.getDetailProductName(), productName);
    }

    @Test(dataProvider = "productData")
    public void verifyDetailMatchesListingTest(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait, js);
        ProductPage productPage = new ProductPage(driver, wait, js);

        loginPage.login(username, password);
        String productName = productPage.getFirstProductName();
        String productPrice = productPage.getFirstProductPrice();
        productPage.openFirstProduct();

        Assert.assertEquals(productPage.getDetailProductName(), productName);
        Assert.assertEquals(productPage.getDetailProductPrice(), productPrice);
    }
}
