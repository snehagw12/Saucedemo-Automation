package pageObjects;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SauceDemoPage {

    WebDriver driver;

    // Constructor
    public SauceDemoPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton   = By.id("login-button");
    By appLogo       = By.className("app_logo");

    By productCards  = By.className("inventory_item");
    By cartIcon      = By.className("shopping_cart_link");
    By removeButton  = By.xpath("//button[text()='Remove']");
    By cartItems     = By.className("cart_item");

    By menuButton    = By.id("react-burger-menu-btn");
    By logoutLink    = By.linkText("Logout");

    // Actions
    public void login(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getAppLogoText() {
        return driver.findElement(appLogo).getText();
    }

    public List<WebElement> getProductCards() {
        return driver.findElements(productCards);
    }

    public void addProductToCart(int index) {
        WebElement card = getProductCards().get(index);
        card.findElement(By.xpath(".//button[contains(@id,'add-to-cart')]")).click();
    }

    public String getProductName(int index) {
        WebElement card = getProductCards().get(index);
        return card.findElement(By.xpath(".//div[@class='inventory_item_name ']")).getText();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public void removeProductFromCart() {
        driver.findElement(removeButton).click();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void logout() {
        driver.findElement(menuButton).click();
        driver.findElement(logoutLink).click();
    }
}
