package testCases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptAlertExample {

    public static void main(String[] args) throws Exception {

        //  Open Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        //  Define the text to enter
        String expected = "Sneha";

        // Click the JS Prompt button to open the alert
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        // Wait a little to see the alert
        Thread.sleep(2000);

        // Switch to alert
        Alert alert = driver.switchTo().alert();

        // Print the alert message
        System.out.println("Prompt text: " + alert.getText());

        //  Enter text into the prompt
        alert.sendKeys(expected);

        // Wait so you can see what was typed
        Thread.sleep(5000);

        //  Click OK on the prompt
        alert.accept();

        // Wait for page to update
        Thread.sleep(2000);

        //  Get the result text from the webpage
        String actual = driver.findElement(By.id("result")).getText();

        //  Verify if the entered text is correct
        if(actual.contains(expected)) {
            System.out.println("Correct text entered");
        } else {
            System.out.println("Wrong text entered");
        }

        //  Close the browser
        driver.quit();
    }
}
