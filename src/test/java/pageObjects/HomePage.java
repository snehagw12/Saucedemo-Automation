package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[text()='Swag Labs']")
	WebElement homepageTitle;
	
	@FindBy(xpath = "//input[@id='user-name']")
	WebElement username;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement loginButton;
	
	@FindBy(xpath = "//span[text()='Products']")
	WebElement textProducts;
	
	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement errorMessage;
			
	
	
	public String checkTitle() 
	{
		String title = homepageTitle.getText();
		return title;
	}
	
	public void enterUsername(String uname) 
	{
		username.sendKeys(uname);
	}
	
	public void enterPassword(String pswd) 
	{
		password.sendKeys(pswd);
	}
	
	public void clickLogin() 
	{
		loginButton.click();
	}
	
	public String checkProductsTitle() 
	{
		String title = textProducts.getText();
		return title;
	}
	public String checkErrorMessage() 
	{
		String title = errorMessage.getText();
		return title;
	}
	
	public void clearfields()
	{
		username.clear();
		password.clear();
	}
	
	public void refreshPage()
	{
		driver.navigate().refresh();
	}
	
}





