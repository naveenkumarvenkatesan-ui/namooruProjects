package test;

import java.io.IOException;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageobjects.AccountPage; 
import pageobjects.LandingPage;
import pageobjects.LoginPage;
import resources.base;

public class LoginTest extends base {
	public WebDriver driver;

	@BeforeMethod
	public void setup() throws IOException {
		
		driver = driverConfiguration();
		driver.get(prop.getProperty("url"));
		
	}

	@Test(dataProvider = "getLoginData")
	public void login(String email, String Password, String expectedStatus) {

		LandingPage landing = new LandingPage(driver);
		landing.myAccount().click();
		landing.Login().click();

		LoginPage login = new LoginPage(driver);
		login.emailField().sendKeys(email);
		login.passwordField().sendKeys(Password);
		login.loginButton().click();

		AccountPage account = new AccountPage(driver);
		String actualStatus = null;
		try {
			if (account.accountInformation().isDisplayed()) {
				actualStatus = "success";
			}
		} catch (Exception e) {
			actualStatus = "failure";
		}
		Assert.assertEquals(expectedStatus, actualStatus);
	}

	@DataProvider
	public Object[][] getLoginData() {
		Object[][] data = { { "naveenkumar260497@gmail.com", "Naveen@123", "success" },
				{ "Dummy@gmail.com", "dummy@123", "failure" } };
		return data;
	}

	@AfterMethod
	public void closure() {
		driver.quit();
	}

}
