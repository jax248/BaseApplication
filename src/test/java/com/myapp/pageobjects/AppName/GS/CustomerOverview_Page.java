package com.myapp.pageobjects.AppName.GS;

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

public class CustomerOverview_Page extends BasePage {

	public boolean PageLoadResult = false;

	private SoftAssert SoftAsserter = new SoftAssert();

	@FindBy(how = How.CSS, css = ".ThemeHeadingText>span[title='Company #']")
	public WebElement customerID_Label;

	@FindBy(how = How.CSS, css = "span[title='Customer Name']")
	public WebElement customerFirstName_Label;

	@FindBy(how = How.CSS, css = ".ThemeHeadingText>span[title='Company #']")
	public WebElement customer_Label;

	// ***********************

	@FindBy(how = How.CSS, css = "a[data-automation-id='Edit']")
	public WebElement Edit_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id*='Contacts']")
	public WebElement Contacts_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id*='Qualified Supplier']")
	public WebElement QualifiedSupplier_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id='Work Locations']")
	public WebElement WorkLocations_Link;

	// *********************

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

	public boolean isEditLinkVisible() {

		return isElementExists(Edit_Link, 4);
	}

	public boolean clickQualifiedSupplierLink() throws Exception {

		waitForElement(QualifiedSupplier_Link, 20, true);
		boolean result = click(QualifiedSupplier_Link);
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
			Log.info("Switched to Customer Frame");
			return true;
		} catch (Exception ex) {
			Log.error(ex.getMessage());
			return false;
		}
	}

	public String GetCustomerName() throws Exception {
		SwitchTothisPageFrame();
		return getText(customerFirstName_Label);
	}

	public String GetCustomerID() throws Exception {
		SwitchTothisPageFrame();
		return getText(customer_Label);
	}

	public CustomerOverview_Page(WebDriver driver) {

		super(driver);
		this.driver = driver;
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

				Boolean LinkDisplayed = customerFirstName_Label.isDisplayed();

				SoftAsserter.assertTrue(driver.getTitle().contains("Bullhorn"),
						"Customer Overview Load Failed. Browser Title is not Bullhorn");
				SoftAsserter.assertTrue(LinkDisplayed, "Customer Overview Link is not found in the page");

				waitForElement(customerFirstName_Label, Global.timeOutInSec, true);
				CommonUtils.manualWait(4);

				if (driver.getTitle().contains("Bullhorn") && LinkDisplayed) {
					Log.info("customer Overview page is loaded");
					PageLoadResult = true;
				} else {
					Log.info("Customer Overiview page is not loaded");
					PageLoadResult = false;
				}
			}
		} catch (Exception ex) {
			Log.error("Error occurred in Customer Overview Page Isloaded function : " + ex.getMessage() + "--"
					+ ex.toString());
		}
	}

}
