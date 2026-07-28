package testCases;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class ClickElementInMultipleFrames {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // Open the website
        driver.get("https://example.com");
        // Get all frames on the page
        List<WebElement> frames = driver.findElements(By.tagName("iframe"));

        boolean clicked = false;

        // Loop through each frame
        for (WebElement frame : frames) {
            driver.switchTo().frame(frame); // Switch to frame

            try {
                // Try to find and click the element
                WebElement element = driver.findElement(By.id("element_id")); // Replace with your element locator
                element.click();
                System.out.println("Element clicked!");
                clicked = true;
                break; // Exit loop once clicked
            } catch (NoSuchElementException e) {
                System.out.println("Element not found in this frame, trying next...");
            }

            driver.switchTo().defaultContent(); // Go back to main page before next frame
        }

        if (!clicked) {
            System.out.println("Element not found in any frame.");
        }

        // Close the browser
        driver.quit();
    }
}


//Steps to handle multiple frames:
//
//Open the browser and navigate to the page.
//
//Locate all frames (<iframe> elements) on the page.
//
//Loop through each frame:
//
//Switch to the frame.
//
//Try to find the element.
//
//If found, click it and stop the loop.
//
//If not found, catch the exception and move to the next frame.
//
//Switch back to the main page before checking the next frame.
//
//Check if element was clicked; if not, print a message.
//
//Close the browser after completing the task.
