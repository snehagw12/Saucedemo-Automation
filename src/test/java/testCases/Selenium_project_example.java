package testCases;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import utilities.ExcelUtility;

public class Selenium_project_example {
	@Test
    public static void main(String[] args) throws IOException, InterruptedException
    {
        // Create ChromeOptions
        ChromeOptions options = new ChromeOptions();

        // Disable Chrome password popups
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        // Disable other popups
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");

        // Launch Chrome with options
        WebDriver driver = new ChromeDriver(options);
        
        driver.get("https://www.saucedemo.com/");
        String file = "/src/test/resources/TestDataNew.xlsx";
        ExcelUtility ex = new ExcelUtility(file);
        String username = ex.getCellData("Sheet1", 1, 0);
        String password = ex.getCellData("Sheet1", 1, 1);

        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@id='login-button']")).click();
        
        String siteText = driver.findElement(By.xpath("//div[@class='app_logo']")).getText();
        Assert.assertEquals(siteText, "Swag Labs");
        System.out.println("Login Test Passed Successfully!");
        ex.setCellData("Sheet2", 0, 0, "Product Name");
        List<WebElement> productCards = driver.findElements(By.xpath("//div[@class='inventory_item']"));
        for (int i = 0; i < 2; i++) {
            WebElement card = productCards.get(i);
            
            // Get product name
            String productName = card.findElement(By.xpath(".//div[@class='inventory_item_name ']")).getText();
            System.out.println("Product " + (i+1) + ": " + productName);
            ex.setCellData("Sheet2", 0, i+1, productName);
            // Click Add to Cart button
            card.findElement(By.xpath(".//button[contains(@id,'add-to-cart')]")).click();
        }
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
        int countProducts = driver.findElements(By.xpath("//div[@class='cart_item']")).size();
        Assert.assertEquals(countProducts, 1);
        System.out.println("Count of the products in cart: " +countProducts);
        driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
        driver.findElement(By.xpath("//a[text()='Logout']"));
        System.out.println("Test completed successfully!!!");
        driver.close();
    }
}
