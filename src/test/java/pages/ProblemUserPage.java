package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class ProblemUserPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    private final By usernameField =
            By.id("user-name");

    private final By passwordField =
            By.id("password");

    private final By loginButton =
            By.id("login-button");

    private final By firstImage =
            By.xpath("//img[contains(@src,'sl-404')]");

    private final By firstProductAddButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    public ProblemUserPage(WebDriver driver, WebDriverWait wait, JavascriptExecutor js) {
        this.driver = driver;
        this.wait = wait;
        this.js = js;
    }

    public void loginAsProblemUser() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        driver.findElement(usernameField).sendKeys("problem_user");
        driver.findElement(passwordField).sendKeys("secret_sauce");
        driver.findElement(loginButton).click();
    }

    public boolean verifyBrokenImage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstImage));
        List<WebElement> images = driver.findElements(firstImage);

        if (images.size() >= 1) {
            return true;
        } else {
            return false;
        }
    }

    public void addProblemProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductAddButton));
        driver.findElement(firstProductAddButton).click();
    }

    public String getProblemBehavior() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return driver.findElement(cartBadge).getText();
    }
}
