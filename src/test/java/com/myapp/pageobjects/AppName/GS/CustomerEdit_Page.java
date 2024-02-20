package com.myapp.pageobjects.AppName.GS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.myapp.base.BasePage;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public class CustomerEdit_Page extends BasePage {

	public boolean PageLoadResult = false;

	@FindBy(how = How.CSS, css = "select[name='status']")
	public WebElement Select_ComboBox;

	// ***********************

	@FindBy(how = How.CSS, css = "a[data-automation-id='Edit']")
	public WebElement Edit_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id*='Contacts']")
	public WebElement Contacts_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id='Work Locations']")
	public WebElement WorkLocations_Link;

	// *********************

	public String getStatus() {

		return getTextFromDropDown(Select_ComboBox);
	}

	public boolean clickContactsLink() throws Exception {

		waitForElement(Contacts_Link, 20, true);
		boolean result = click(Contacts_Link);
		if (result) {
			CommonUtils.manualWait(3);
			return true;
		}
		return false;
	}

	public boolean clickWorkLocationsLink() throws Exception {

		waitForElement(WorkLocations_Link, 20, true);
		boolean result = click(WorkLocations_Link);
		if (result) {
			CommonUtils.manualWait(3);
			return true;
		}
		return false;
	}

	public boolean clickEditLink() throws Exception {

		waitForElement(Edit_Link, 20, true);
		boolean result = click(Edit_Link);
		if (result) {
			CommonUtils.manualWait(3);
			return true;
		}
		return false;
	}

	public Boolean SwitchTothisPageFrame() {
		try {
			driver.switchTo().defaultContent();
			driver.switchTo().frame("ClientCorporationWnd");
			Log.info("Switched to Customer edit Frame");
			return true;
		} catch (Exception ex) {
			Log.error(ex.getMessage());
			return false;
		}
	}

	public CustomerEdit_Page(WebDriver driver) {

		super(driver);
		PageFactory.initElements(driver, this);
	}

	@Override
	protected void load() {

	}

	@Override
	protected void isLoaded() {
		try {
			waitForPageLoad();

			if (!SwitchTothisPageFrame()) {
				PageLoadResult = false;
			} else {

				Boolean LinkDisplayed = Select_ComboBox.isDisplayed();

				waitForElement(Select_ComboBox, Global.timeOutInSec, true);
				CommonUtils.manualWait(4);

				if (driver.getTitle().contains("Bullhorn") && LinkDisplayed) {
					Log.info("customer edit page is loaded");
					PageLoadResult = true;
				} else {
					Log.info("Customer edit page is not loaded");
					PageLoadResult = false;
				}
			}
		} catch (Exception ex) {
			Log.error("Error occurred in Customer edit Page Isloaded function : " + ex.getMessage() + "--"
					+ ex.toString());
		}
	}

}
