package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    private final By productItems =
            By.className("inventory_item");

    private final By sortDropdown =
            By.className("product_sort_container");

    private final By productName =
            By.className("inventory_item_name");

    private final By productPrice =
            By.className("inventory_item_price");

    private final By detailName =
            By.className("inventory_details_name");

    private final By detailPrice =
            By.className("inventory_details_price");

    private final By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    public ProductPage(WebDriver driver, WebDriverWait wait, JavascriptExecutor js) {
        this.driver = driver;
        this.wait = wait;
        this.js = js;
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productItems));
        List<WebElement> products = driver.findElements(productItems);
        return products.size();
    }

    public void sortByName() {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText("Name (A to Z)");
    }

    public void sortByPrice() {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText("Price (low to high)");
    }

    public String getFirstProductName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        List<WebElement> names = driver.findElements(productName);
        return names.get(0).getText();
    }

    public String getFirstProductPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));
        List<WebElement> prices = driver.findElements(productPrice);
        return prices.get(0).getText();
    }

    public void openFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(productName));
        List<WebElement> names = driver.findElements(productName);
        names.get(0).click();
    }

    public String getDetailProductName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(detailName));
        return driver.findElement(detailName).getText();
    }

    public String getDetailProductPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(detailPrice));
        return driver.findElement(detailPrice).getText();
    }

    public void addProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        driver.findElement(addToCartButton).click();
    }

    public String getCartBadgeCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return driver.findElement(cartBadge).getText();
    }
}
