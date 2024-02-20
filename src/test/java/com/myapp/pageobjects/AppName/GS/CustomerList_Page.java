package com.myapp.pageobjects.AppName.GS;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.myapp.pageobjects.AppName.ListBase_Page;
import com.myapp.reporter.Log;

public class CustomerList_Page extends ListBase_Page {

	@FindBy(how = How.CSS, css = "div[name='id']")
	public WebElement IDColumn_Header;

	@FindBy(how = How.CSS, css = "div[name='name']")
	public WebElement NameColumn_Header;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Search Records
	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

	@FindBy(how = How.CSS, css = "td[class='name'] a")
	public WebElement FirstCustomerName_Link;

	@FindBy(how = How.CSS, css = "td[class='email']")
	public WebElement FirstEmail_Label;

	@FindBy(how = How.CSS, css = "td[class='address']")
	public WebElement FirstAddress_Label;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Other
	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

	public void editFirstEmail() throws Exception {

		mouseHoverAndClickEdit(FirstEmail_Label);
	}

	public void editFirstAddress() throws Exception {

		mouseHoverAndClickEdit(FirstAddress_Label);
	}

	@Override
	public boolean SwitchTothisPageFrame() {
		try {
			driver.switchTo().defaultContent();
			driver.switchTo().frame("BHSWindow822");
			driver.switchTo().frame("mosaic");
			Log.info("Switched to Customer List Page Frame");
			return true;
		} catch (Exception ex) {
			Log.error(ex.getMessage());
			return false;
		}
	}

	public void clickFirstCustomerName() throws Exception {

		click(FirstCustomerName_Link);
		waitForPageLoad();
	}

	public void ClickFirstAddress() throws Exception {

		click(FirstCustomerName_Link);
		waitForPageLoad();
	}

	public boolean searchCustomer(String name, String id) throws Exception {
		Map<String, String> dataMap = new HashMap<String, String>();
		if (null != name && !name.isEmpty())
			dataMap.put("Customer Name", "\"" + name + "\"");

		if (null != id && !id.isEmpty())
			dataMap.put("Id", id);

		if (dataMap.isEmpty())
			return true;

		return searchFromColumn(dataMap, true, true);
	}

	public CustomerList_Page(WebDriver driver) {

		super(driver);
		PageFactory.initElements(driver, this);
	}
}