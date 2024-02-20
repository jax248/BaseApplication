package com.myapp.pageobjects.AppName;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import com.myapp.base.BasePage;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public class Login_Page extends BasePage {

	public boolean PageLoadResult = false;

	// Web elements for the Login Page
	@FindBy(how = How.CSS, css = "#username")
	WebElement UserId_TextBox;

	@FindBy(how = How.CSS, css = "#password")
	WebElement Password_TextBox;

	@FindBy(how = How.XPATH, xpath = "//*[contains(text(),'Forgot Password?')]")
	WebElement ForgotPassword_Link;

	@FindBy(how = How.CSS, css = "input[value*='Log in']")
	WebElement Login_Button;

	SoftAssert OSoftAsster = new SoftAssert();

	public void SwitchtoDefaultFrame() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			// To Nothing
		}
	}

	// Constructor
	public boolean LoginToBullhorn(String UserID, String Password) throws Exception {

		if (null == UserID) {
			Log.error("Username not found. Execution environemnt : " + Global.executionEnvironment
					+ " and Application environment : " + Global.applicationEnvironment);
			return false;
		}

		if (null == Password) {
			Log.error("Password not found. Execution environemnt : " + Global.executionEnvironment
					+ " and Application environment : " + Global.applicationEnvironment);
			return false;
		}

		SwitchtoDefaultFrame();

		Log.info("Inside Login to BullHorn Function");

		waitForElement(UserId_TextBox, Global.timeOutInSec, true);
		waitForElement(Password_TextBox, Global.timeOutInSec, true);
		// waitForElement(ForgotPassword_Link, Global.timeOutInSec, true);
		waitForElement(Login_Button, Global.timeOutInSec, true);

		Log.info("Logging in with User ID : " + UserID + " and Password :  " + Password);

		setText(UserId_TextBox, UserID, "TextBox");
		setText(Password_TextBox, Password, "TextBox");

		sendKeysToElement(Login_Button, Keys.ENTER);

		Log.info("Login to Bullhorn Executed Successfully");

		return true;
	}

	public boolean logout() {
		throw (new UnsupportedOperationException(
				"Logout is not implemented, Please call Quit Driver in test teardown"));
	}

	// Login function
	public Login_Page(WebDriver driver) throws Exception {

		super(driver);

		try {
			PageFactory.initElements(driver, this);
			SwitchtoDefaultFrame();
		} catch (Exception ex) {
			Log.error("Error occurred in Login_Page Constructor : " + ex.getMessage());
			throw (new Exception("Login page Initialization failed" + ex.getMessage() + ex.getCause()));
		}

	}

	@Override
	protected void load() {

	}

	@Override
	protected void isLoaded() {
		try {
			SwitchtoDefaultFrame();
			Log.info("Checking if Login Page is loaded");

			Log.info(driver.getTitle());

			// CoreFunctions.waitForPageLoad();

			OSoftAsster.assertTrue(driver.getTitle().contains("Bullhorn"), "Login page Load Failed");

			if (driver.getTitle().contains("Bullhorn"))
				PageLoadResult = true;
			else
				PageLoadResult = false;

			// PageLoadResult = true;

		} catch (Exception ex) {
			Log.error("Error occurred in Login_Page Isloaded function : " + ex.getMessage() + ex.getCause()
					+ ex.getStackTrace());
			// throw (new Exception("Login page is not loaded : " +
			// ex.getMessage()+ex.getCause()));
			PageLoadResult = false;
		}
	}

}