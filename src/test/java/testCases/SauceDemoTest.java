package testCases;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SauceDemoPage;
import utilities.ExcelUtility;

public class SauceDemoTest {

    @Test
    public void sauceDemoFlowTest() throws IOException {

        // Firefox options
    	FirefoxOptions options = new FirefoxOptions();

    	// Disable notifications
    	options.addPreference("dom.webnotifications.enabled", false);

    	// Disable password save popup
    	options.addPreference("signon.rememberSignons", false);

    	// Launch Firefox
    	WebDriver driver = new FirefoxDriver(options);
    	driver.get("https://www.saucedemo.com/");


        // Excel data
        String file = System.getProperty("user.dir") + "/src/test/resources/TestDataNew.xlsx";
        ExcelUtility ex = new ExcelUtility(file);
        String username = ex.getCellData("Sheet1", 1, 0);
        String password = ex.getCellData("Sheet1", 1, 1);

        // Page object
        SauceDemoPage saucePage = new SauceDemoPage(driver);

        // Login
        saucePage.login(username, password);
        Assert.assertEquals(saucePage.getAppLogoText(), "Swag Labs");
        System.out.println("Login successful");

        // Write header
        ex.setCellData("Sheet2", 0, 0, "Product Name");

        // Add first two products
        for (int i = 0; i < 2; i++) {
            String productName = saucePage.getProductName(i);
            ex.setCellData("Sheet2", 0, i + 1, productName);
            saucePage.addProductToCart(i);
            System.out.println("Added product: " + productName);
        }

        // Cart actions
        saucePage.openCart();
        saucePage.removeProductFromCart();

        int count = saucePage.getCartItemCount();
        Assert.assertEquals(count, 1);
        System.out.println("Cart product count: " + count);

        // Logout
        saucePage.logout();
        driver.quit();

        System.out.println("Test completed successfully!");
    }
}
