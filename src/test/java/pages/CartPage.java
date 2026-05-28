package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    private final By firstProductAddButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By secondProductAddButton =
            By.id("add-to-cart-sauce-labs-bike-light");

    private final By cartLink =
            By.className("shopping_cart_link");

    private final By removeButton =
            By.id("remove-sauce-labs-backpack");

    private final By cartItem =
            By.className("cart_item");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    private final By continueShoppingButton =
            By.id("continue-shopping");

    public CartPage(WebDriver driver, WebDriverWait wait, JavascriptExecutor js) {
        this.driver = driver;
        this.wait = wait;
        this.js = js;
    }

    public void addFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductAddButton));
        driver.findElement(firstProductAddButton).click();
    }

    public void addSecondProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(secondProductAddButton));
        js.executeScript("arguments[0].click();", driver.findElement(secondProductAddButton));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink));
        js.executeScript("arguments[0].click();", driver.findElement(cartLink));
    }

    public void removeProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton));
        driver.findElement(removeButton).click();
    }

    public boolean isProductDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
        return driver.findElement(cartItem).isDisplayed();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItem).size();
    }

    public int getCartCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        String count = driver.findElement(cartBadge).getText();
        return Integer.parseInt(count);
    }

    public void continueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        driver.findElement(continueShoppingButton).click();
    }
}
