package com.myapp.pageobjects.AppName.GS;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.myapp.base.BasePage;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public class CustomerWorkLocations_Page extends BasePage {

	public boolean PageLoadResult = false;

	@FindBy(how = How.CSS, css = "tr[class*='DBListRow']:not(.DBListRowSpacer)")
	List<WebElement> AddressTable_AllRow_List;

	@FindBy(how = How.CSS, css = "tr.DBListRow0")
	WebElement AddressTable_FirstRow;

	// ***********************

	@FindBy(how = How.CSS, css = "a[data-automation-id='Edit']")
	WebElement Edit_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id*='Contacts']")
	WebElement Contacts_Link;

	@FindBy(how = How.CSS, css = "a[data-automation-id='Work Locations']")
	WebElement WorkLocations_Link;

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

	public boolean clickEditLink() throws Exception {

		waitForElement(Edit_Link, 20, true);
		boolean result = click(Edit_Link);
		if (result) {
			CommonUtils.manualWait(3);
			return true;
		}
		return false;
	}

	public Map<String, String> getWLDetails(int wlNumber) throws Exception {

		if (wlNumber < 0 || wlNumber > AddressTable_AllRow_List.size() - 1) {
			throw new Exception("Work Location row number is incorrect. It should be between 0 and "
					+ (AddressTable_AllRow_List.size() - 1));
		}

		Map<String, String> returnMap = new HashMap<>();
		WebElement rowElement = AddressTable_AllRow_List.get(wlNumber);
		if (isElementDisplayed(rowElement)) {
			List<WebElement> cellElements = rowElement.findElements(By.cssSelector("td.DBListCell"));

			WebElement addressElement = cellElements.get(1);
			WebElement cityElement = cellElements.get(3);
			WebElement stateElement = cellElements.get(4);
			WebElement zipElement = cellElements.get(5);
			WebElement countryElement = cellElements.get(7);

			returnMap.put("WLAddress1", getText(addressElement));
			returnMap.put("WLCity", getText(cityElement));
			returnMap.put("WLState", getText(stateElement));
			returnMap.put("WLZip", getText(zipElement));
			returnMap.put("WLCountry", getText(countryElement));
		}
		return returnMap;
	}

	public String getAddressFirstRowData() throws Exception {

		return getText(AddressTable_FirstRow);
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

	public CustomerWorkLocations_Page(WebDriver driver) {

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

				Boolean LinkDisplayed = AddressTable_FirstRow.isDisplayed();

				waitForElement(AddressTable_FirstRow, Global.timeOutInSec, true);
				CommonUtils.manualWait(4);

				if (driver.getTitle().contains("Bullhorn") && LinkDisplayed) {
					Log.info("customer Work Location page is loaded");
					PageLoadResult = true;
				} else {
					Log.info("Customer Work Location page is not loaded");
					PageLoadResult = false;
				}
			}
		} catch (Exception ex) {
			Log.error("Error occurred in Customer Work Location Page Isloaded function : " + ex.getMessage() + "--"
					+ ex.toString());
		}
	}

}
