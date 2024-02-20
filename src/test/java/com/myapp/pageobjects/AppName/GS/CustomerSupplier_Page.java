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

public class CustomerSupplier_Page extends BasePage {

	public boolean PageLoadResult = false;

	@FindBy(how = How.CSS, css = "tr.DBListRow0")
	public WebElement QS_FirstRow;

	@FindBy(how = How.CSS, css = "table.DBList")
	public WebElement QS_Table;

	// ***********************

	@FindBy(how = How.CSS, css = "a[data-automation-id='Edit']")
	public WebElement Edit_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id*='Contacts']")
	public WebElement Contacts_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id='Work Locations']")
	public WebElement WorkLocations_Link;

	// *********************

	public String getQSFirstRowData() throws Exception {

		return getText(QS_FirstRow);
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
			Log.info("Switched to Customer QS Frame");
			return true;
		} catch (Exception ex) {
			Log.error(ex.getMessage());
			return false;
		}
	}

	public CustomerSupplier_Page(WebDriver driver) {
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

				Boolean LinkDisplayed = QS_Table.isDisplayed();

				waitForElement(QS_Table, Global.timeOutInSec, true);
				CommonUtils.manualWait(4);

				if (driver.getTitle().contains("Bullhorn") && LinkDisplayed) {
					Log.info("customer QS page is loaded");
					PageLoadResult = true;
				} else {
					Log.info("Customer QS page is not loaded");
					PageLoadResult = false;
				}
			}
		} catch (Exception ex) {
			Log.error("Error occurred in Customer edit Page Isloaded function : " + ex.getMessage() + "--"
					+ ex.toString());
		}
	}

}
