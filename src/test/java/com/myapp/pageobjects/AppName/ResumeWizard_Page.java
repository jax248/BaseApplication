package com.myapp.pageobjects.AppName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.myapp.base.BasePage;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;

public class ResumeWizard_Page extends BasePage {

	public boolean PageLoadResult = false;

	@FindBy(how = How.CSS, css = "#DropForm div")
	WebElement DropToParse_Button;

	// Contructor
	public ResumeWizard_Page(WebDriver driver) throws Exception {
		super(driver);
		try {
			PageFactory.initElements(driver, this);

			driver.switchTo().defaultContent();

		} catch (Exception ex) {
			Log.error("Error occurred in Home_Page Constructor : " + ex.getMessage());
			throw (new Exception("Error occurred in Home_Page Constructor : " + ex.getMessage() + ex.getCause()));
		}

	}

	public boolean DropResume(String FilePath) {
		try {

			dropFileToElement(FilePath, DropToParse_Button, 0, 0);
			return true;
		} catch (Exception ex) {
			Log.error("Error occurred while trying to drop the file : " + ex.getMessage());
			return false;
		}

	}

	@Override
	protected void load() {

	}

	public boolean SwitchtoDefaultFrame() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			Log.error(e.getMessage());
			return false;
		}

		return true;
	}

	public boolean SwitchTothisPageFrame() {
		try {
			SwitchtoDefaultFrame();
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[id*='addBHSWindow']")));
			Log.info("Switched to Resume Wizard Frame");
			return true;
		} catch (Exception ex) {

			Log.error("Unable to switch to Resume Wizard frame : " + ex.getMessage());
			return false;
		}

	}

	@Override
	protected void isLoaded() {
		try {
			SwitchtoDefaultFrame();

			Log.info("Checking if Resume Wizard Page is loaded");
			waitForPageLoad();

			Assert.assertTrue(driver.getTitle().contains("Bullhorn"), "Resume Wizard Page Load Failed");

			SwitchTothisPageFrame();

			waitForElement(DropToParse_Button, Global.timeOutInSec, false);

			if ((driver.getTitle().contains("Bullhorn")) && (DropToParse_Button.isDisplayed()))
				PageLoadResult = true;
			else
				PageLoadResult = false;

		} catch (Exception ex) {
			Log.error("Error occurred in Resume Wizard Page Isloaded function : " + ex.getMessage());
			Assert.fail("Resume Wizard Page is not loaded");
		}
	}
}
