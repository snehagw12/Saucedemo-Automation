package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import org.testng.Assert;

import pageObjects.HomePage;
import testBase.BaseClass;

public class HomePageTest extends BaseClass{

		@Test(priority=0)
		public void verify_open_homepage()
		{
			try
			{
				HomePage hp = new HomePage(driver);
				//Thread.sleep(3000);			
				Assert.assertEquals(hp.checkTitle(), "Swag Labs");		
			}
			catch(Exception e)
			{
	            Assert.fail("Test failed due to exception: " + e.getMessage()); //In order to get the error occurred
			}		
		}
		
		@Test(priority=2)
		public void verify_login()
		{
			try
			{
				HomePage hp = new HomePage(driver);
				hp.clearfields();
				hp.refreshPage();
				hp.enterUsername("standard_user");
				hp.enterPassword("secret_sauce");
				hp.clickLogin();
				Assert.assertEquals(hp.checkProductsTitle(), "Products");	
			}
			catch(Exception e)
			{
				Assert.fail(e.getMessage());
			}		
		}
//		public void verify_addToCart()
//		{
//			try
//			{
//				HomePage hp = new HomePage(driver);
//				hp.enterUsername("standard_user");
//				hp.enterPassword("secret_sauce");
//				hp.clickLogin();
//				Assert.assertEquals(hp.checkProductsTitle(), "Products");		
//				
//			}
//			catch(Exception e)
//			{
//				Assert.fail();
//			}		
//		}
		@Test(priority=1)
		public void verify_invalidLogin()
		{
			try
			{
				HomePage hp = new HomePage(driver);
				hp.enterUsername("test");
				hp.enterPassword("12345");
				hp.clickLogin();
				Assert.assertEquals(hp.checkErrorMessage(), "Epic sadface: Username and password do not match any user in this service");	
		        System.out.println("Invalid login test passed!");

			}
			catch(Exception e)
			{
				Assert.fail();
			}	
			
		}
		
}
