package com.myapp.pageobjects.AppName;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.myapp.base.BasePage;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public abstract class ListBase_Page extends BasePage {

	public boolean PageLoadResult = false;

	public abstract boolean SwitchTothisPageFrame();

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HEADER
	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	@FindBy(how = How.CSS, css = "button[class*='search-toggle-btn']")
	protected WebElement Search_Textbox;

	@FindBy(how = How.CSS, css = "div[label='Clear']")
	protected WebElement Clear_Button;

	@FindBy(how = How.CSS, css = "li[value='Clear All']")
	protected WebElement ClearAll_Label;

	@FindBy(how = How.CSS, css = "div.column-list>label")
	protected WebElement ColumnList_Lable;

	@FindBy(how = How.CSS, css = "input[ng-model='search.filter']")
	protected WebElement ColumnSearch_TextBox;

	@FindBy(how = How.CSS, css = "ul.column-list li")
	protected List<WebElement> ColumnListValues_Label;

	@FindBy(how = How.CSS, css = "div[class='column-actions'] span[class='button primary']")
	protected List<WebElement> SaveOfColumn_Button;

	@FindBy(how = How.CSS, css = "div[class='column-actions'] span[class='button']")
	protected List<WebElement> CancelOfColumn_Button;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Filters
	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

	@FindBy(how = How.CSS, css = "table[class='grid-header'] th span[class='menu-label-text ng-binding']")
	protected List<WebElement> TableHeaderValue_Label;

	@FindBy(how = How.CSS, css = "table[class='grid-header'] th")
	protected List<WebElement> TableHeader_Label;

	@FindBy(how = How.CSS, css = "input[ng-model='item.filter']")
	protected List<WebElement> FilterValue_Textbox;

	@FindBy(how = How.CSS, css = "div.filter-container li span")
	protected List<WebElement> DropdownValues_List;

	@FindBy(how = How.CSS, css = "ul[class='menu-dropdown'] li span")
	protected List<WebElement> DropdownValues;

	@FindBy(how = How.CSS, css = "span[class='button primary']")
	protected List<WebElement> Filter_Button;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Other
	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

	@FindBy(how = How.CSS, css = "div.modal-body textarea.modal-input")
	protected WebElement popUpEditText_TextArea;

	@FindBy(how = How.CSS, css = "div[class='picker-single ng-scope']")
	protected WebElement StatusSelect_DropDown;

	@FindBy(how = How.CSS, css = "li[class='menu-item'] div")
	protected List<WebElement> valueFromActionDropdown;

	@FindBy(how = How.CSS, css = "div[class='text placeholder ng-binding ng-scope']")
	protected WebElement statusDropdownValues;

	@FindBy(how = How.CSS, css = "input[class*='picker-filter']")
	protected WebElement StatusSelectTextBox_DropDown;

	@FindBy(how = How.CSS, css = "li[class*='picker-option'] div")
	protected List<WebElement> StatusSelectFirstValue_DropDown_List;

	@FindBy(how = How.CSS, css = "button[class='button primary']")
	protected WebElement Save_Button;

	@FindBy(how = How.XPATH, xpath = "//button[text()='Cancel']")
	protected WebElement Cancel_Button;

	@FindBy(how = How.CSS, css = "#formTriggerStatus")
	protected WebElement FormTriggerStatus_Label;

	@FindBy(how = How.CSS, css = "div[class*='inline-alert']")
	protected WebElement ErrorMessage_Label;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Data Table

	@FindBy(how = How.CSS, css = "div[class='scrollable'] table tbody")
	protected WebElement Data_Table;

	@FindBy(how = How.CSS, css = "div[class='scrollable']>div>div>span")
	protected WebElement NoResult_Label;

	@FindBy(how = How.CSS, css = "div[ng-show='reloading']")
	protected WebElement Reloading_Label;

	@FindBy(how = How.CSS, css = "div[class='bhi-preview ng-scope']")
	protected WebElement FirstBinocular_Icon;

	@FindBy(how = How.CSS, css = "th[ng-show='selectionEnabled'] label")
	protected WebElement SelectionEnabled_CheckBox;

	@FindBy(how = How.CSS, css = "div.load-more-text div.button")
	protected WebElement jumpToTop_Button;

	@FindBy(how = How.CSS, css = "div.load-more-text span>span")
	protected WebElement noMoreRecords_Div;

	@FindBy(how = How.CSS, css = "div[ng-if='selection.master'] a")
	protected WebElement selectAllClearSelection_Link;

	@FindBy(how = How.CSS, css = "div[ng-if='selection.master'] span")
	protected WebElement noOfSelectedRecords_Div;

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Flyout

	@FindBy(how = How.CSS, css = "ul[class='tabs'] li a")
	protected List<WebElement> Flyout_Tabs;

	@FindBy(how = How.CSS, css = "div[class='preview-title'] span a")
	protected WebElement Flyout_Name_Label;

	@FindBy(how = How.CSS, css = "div[class='content']")
	protected WebElement Flyout_Body;

	@FindBy(how = How.CSS, css = "table[class='grid-body'] label")
	protected WebElement FirstRows_CheckBox;

	@FindBy(how = How.CSS, css = "label[class='menu-label button large primary']")
	protected WebElement menuLable_dropDown;

	@FindBy(how = How.CSS, css = "div[label*=' Selected'] li")
	protected List<WebElement> action_label;

	@FindBy(how = How.CSS, css = "div[label='Actions']")
	protected WebElement actionButton;

	// @@@@@@@@@@@@@@@@ Advance Search Bar @@@@@@@@@@@@@

	@FindBy(how = How.CSS, css = "i.remove")
	protected List<WebElement> advanceSearchBar_RemoveFilter_List;

	@FindBy(how = How.CSS, css = "a.add-criteria")
	protected WebElement advanceSearchBar_AddSeachCriteria_Button;

	@FindBy(how = How.CSS, css = "div[value='item.field']")
	protected List<WebElement> advanceSearchBar_FilterField_Div;

	@FindBy(how = How.CSS, css = "div[value='item.operator']")
	protected List<WebElement> adanceSearch_OperatorField_Div;

	@FindBy(how = How.CSS, css = "div[value='item.value']")
	protected List<WebElement> advanceSearch_ValueField_Div;

	@FindBy(how = How.CSS, css = "button[class='primary search large']")
	protected WebElement advanceSearch_Seach_Button;

	// @@@@@@@@@@@@@@@@ Methods @@@@@@@@@@@@@

	@FindBy(how = How.CSS, css = "ul.search-criteria-list")
	protected WebElement searchPopupAdditionalCriteria_UL;

	@FindBy(how = How.CSS, css = "textarea#keywords")
	protected WebElement searchPopupSearch_TextArea;

	@FindBy(how = How.CSS, css = "div.search-functions a")
	protected List<WebElement> searchPopupSearch_BasicAdvance_Link;

	@FindBy(how = How.CSS, css = "a.add-criteria")
	protected WebElement addFilterToSearch_Link;

	// Tear sheet locators
	@FindBy(how = How.CSS, css = "h2[translate='Tearsheet']")
	protected WebElement tearSheetHeader_Div;

	@FindBy(how = How.CSS, css = "div[template*='tearsheetfilter']>ul>input")
	protected WebElement tearSheetFilter_TextBox;

	@FindBy(how = How.CSS, css = "input[ng-model='generated.name']")
	protected WebElement addTearSheetName_TextBox;

	@FindBy(how = How.CSS, css = "div.modal-body label[for='private']")
	protected WebElement createTearSheetPrivate_Label;

	@FindBy(how = How.CSS, css = "div.modal-body label[for='public']")
	protected WebElement createTearSheetPublic_Label;

	@FindBy(how = How.CSS, css = "div[template*='tearsheetfilter'] #filterId label")
	protected List<WebElement> tearSheetTypeFilterOptions_Label;

	@FindBy(how = How.CSS, css = "div[template*='tearsheetfilter'] div.title")
	protected List<WebElement> tearSheetNameOptions_Div;

	@FindBy(how = How.CSS, css = "button[ng-click*='tearsheets']")
	protected WebElement saveTearSheet_Button;

	// @@@@@@@@@@@@@@@@ Methods @@@@@@@@@@@@@

	public int getNoOfSelectedRecords() throws Exception {

		String text = getText(noOfSelectedRecords_Div);
		if (null != text) {
			Log.info("No of selected records text : " + text);
			String[] noOfSelectedRecordsArray = text.split("\\s+");
			Log.info("Getting integer value from : " + noOfSelectedRecordsArray[1]);
			return Integer.parseInt(noOfSelectedRecordsArray[1]);
		}

		Log.error("Not able to get text from no of selected records div");
		return -1;
	}

	public boolean waitForAddToTearSheetPopUpToClose() throws Exception {

		int maxTimer = 60;
		int cTimer = 0;
		boolean isPopupOpen = true;
		do {
			isPopupOpen = isAddToTearSheetPopUpOpen();
			if (isPopupOpen) {
				Log.info("Add to tear sheet pop up still open. Waiting for another 5 sec before re-checking");
				cTimer += 5;
				CommonUtils.manualWait(5);
			}
		} while (isPopupOpen && cTimer < maxTimer);

		return !isPopupOpen;
	}

	public boolean isAddToTearSheetPopUpOpen() {

		if (isElementExists(tearSheetFilter_TextBox, 0) && isElementDisplayed(tearSheetFilter_TextBox, 0)) {
			Log.info("Add to tear sheet pop up opene");
			return true;
		}

		Log.info("Add to tear sheet pop up is not opened");
		return false;
	}

	public boolean selectOrCreateTearSheetFromPoup(String tearSheetName, String searchTearSheetType,
			String createTearSheetType, boolean isTearSheetAlreadyCreated) throws Exception {

		if (!isElementDisplayed(tearSheetFilter_TextBox)) {
			Log.info("Tearsheet popup is not displayed");
			return false;
		}

		if (!click(tearSheetFilter_TextBox)) {
			Log.info("Not able to click on Tearsheet filter Text Box");
			return false;
		}

		CommonUtils.manualWait(2);

		if (null != tearSheetTypeFilterOptions_Label) {
			boolean isSelectTearSheetType = false;
			for (WebElement tearSheetTypeElement : tearSheetTypeFilterOptions_Label) {
				if (isElementDisplayed(tearSheetTypeElement)) {
					String tearSheetTypeText = getText(tearSheetTypeElement);
					if (null != tearSheetTypeText && tearSheetTypeText.equals(searchTearSheetType)) {
						Log.info("Found Tear Sheet type as : " + searchTearSheetType);
						isSelectTearSheetType = click(tearSheetTypeElement);
						break;
					}
				}
			}

			if (!isSelectTearSheetType) {
				Log.error("Not able to select Tear Sheet Type : " + searchTearSheetType);
				return false;
			}

			CommonUtils.manualWait(2);
		}

		String tearSheetNameToSearch = tearSheetName;
		if (tearSheetNameToSearch.contains(",")) {
			tearSheetNameToSearch = tearSheetNameToSearch.split(",")[0];
		}

		setText(tearSheetFilter_TextBox, tearSheetNameToSearch, "TextBox");
		CommonUtils.manualWait(10);

		boolean isTearSheetSelected = false;
		for (WebElement tearSheetNameElement : tearSheetNameOptions_Div) {
			if (isElementExists(tearSheetNameElement, 1) && isElementDisplayed(tearSheetNameElement)) {
				String tearSheetNameText = getText(tearSheetNameElement);
				if (null != tearSheetNameText && tearSheetNameText.equals(tearSheetName)) {
					Log.info("Found Tear Sheet as : " + tearSheetName);
					if (!click(tearSheetNameElement)) {
						Log.error("Not able to click on Tear Sheet name : " + tearSheetName);
						return false;
					}

					CommonUtils.manualWait(2);
					isTearSheetSelected = true;
					break;
				}
			}
		}

		if (!isTearSheetSelected && isTearSheetAlreadyCreated) {
			Log.error("Not able to select Already created Tear Sheet : " + tearSheetName);
			return false;
		}

		if (!isTearSheetSelected) {
			Log.info("Not able to select Tear Sheet. Trying to create one : " + tearSheetName);
			click(tearSheetHeader_Div);
			CommonUtils.manualWait(1);
			setText(addTearSheetName_TextBox, tearSheetName, "TextBox");
			CommonUtils.manualWait(1);

			if (createTearSheetType.equalsIgnoreCase("private")) {
				click(createTearSheetPrivate_Label);
			} else {
				click(createTearSheetPublic_Label);
			}
			CommonUtils.manualWait(1);
		}

		click(tearSheetHeader_Div);
		CommonUtils.manualWait(1);

		waitUntil(5, ExpectedConditions.elementToBeClickable(tearSheetHeader_Div));
		if (!click(saveTearSheet_Button)) {
			Log.error("Not able to click on Save Tear Sheet");
			return false;
		}
		return true;
	}

	public boolean clickSearchTextBoxInHeader() throws Exception {

		if (!click(Search_Textbox)) {
			Log.error("Not able to click on Search text box in Header");
			return false;
		}
		CommonUtils.manualWait(3);
		return true;
	}

	public boolean isAdvanceFilterPopupOpens() throws Exception {

		WebElement visibleElement = getVisibleFirstElement(searchPopupSearch_BasicAdvance_Link);
		String linkText = getText(visibleElement);
		if (null != linkText && linkText.contains("Advanced")) {
			click(visibleElement);
			CommonUtils.manualWait(2);
		}

		return isElementDisplayed(searchPopupSearch_TextArea);
	}

	public void searchFromAdvanceSearchPopup(String textBoxValue, Map<String, String> searchColumnValueMapping)
			throws Exception {

		// Delete all existing filters

		List<WebElement> searchPopupAdditionalCriteria_List = searchPopupAdditionalCriteria_UL
				.findElements(By.cssSelector("li.criterion"));
		for (WebElement element : searchPopupAdditionalCriteria_List) {
			if (isElementDisplayed(element)) {
				WebElement closeFilterCriteria = element.findElement(By.tagName("i"));
				if (isElementDisplayed(closeFilterCriteria)) {
					click(closeFilterCriteria);
					CommonUtils.manualWait(2);
				}
			}
		}

		if (null != textBoxValue && !textBoxValue.isEmpty()) {
			/*
			 * pasteText(searchPopupSearch_TextArea, textBoxValue);
			 * /CommonUtils.manualWait(2); String textPasted =
			 * getText(searchPopupSearch_TextArea); if (null == textPasted ||
			 * !textPasted.equals(textBoxValue)) {
			 * Log.info("Pasted text not matched. Entring text using set text now!");
			 */
			setText(searchPopupSearch_TextArea, textBoxValue, "TextBox");
			/*
			 * CommonUtils.manualWait(1); }
			 */
		} else {
			// Add filter same as input map count

			int filtersSize = searchColumnValueMapping.size();
			for (int i = 0; i < filtersSize; i++) {

				click(addFilterToSearch_Link);
				CommonUtils.manualWait(2);
			}

			// Loop through map and apply filters
			searchPopupAdditionalCriteria_List = searchPopupAdditionalCriteria_UL
					.findElements(By.cssSelector("li.criterion"));
			Set<Entry<String, String>> entrySet = searchColumnValueMapping.entrySet();
			int i = 0;
			for (Entry<String, String> entry : entrySet) {

				String filterKey = entry.getKey();
				String filterValue = entry.getValue();

				WebElement filterRow = searchPopupAdditionalCriteria_List.get(i++);
				WebElement filterElement = filterRow.findElement(By.cssSelector("div[value='item.field']"));

				if (!click(filterElement)) {
					throw new Exception("Not able to click on Filter field for filter : " + filterKey);
				}

				WebElement inputPickerFilter = filterElement.findElement(By.cssSelector("input.picker-filter"));
				if (!setText(inputPickerFilter, filterKey, "TextBox")) {
					throw new Exception("Not able to set value in Filter field text box for filter : " + filterKey);
				}
				CommonUtils.manualWait(4);

				List<WebElement> filterOptions = filterElement.findElements(By.cssSelector("li.picker-option"));
				boolean isFilterSelected = false;
				for (WebElement element : filterOptions) {
					if (isElementDisplayed(element)) {
						String elementText = getText(element);
						if (null != elementText && elementText.contains(filterKey)) {
							if (!click(element)) {
								throw new Exception("Not able to click on Filter option value : " + filterKey);
							}

							isFilterSelected = true;
							break;
						}
					}
				}

				if (!isFilterSelected) {
					throw new Exception("Not able to select filter : " + filterKey);
				}

				WebElement filterValueElement = filterRow.findElement(By.cssSelector("ng-include>div.picker"));
				if (!click(filterValueElement)) {
					throw new Exception("Not able to click on Filter value field for filter : " + filterKey);
				}

				WebElement filterValuePickerElement = filterValueElement.findElement(By.tagName("input"));
				if (!setText(filterValuePickerElement, filterValue, "TextBox")) {
					throw new Exception("Not able to set value '" + filterValue
							+ "' in Filter value field text box for filter : " + filterKey);
				}
				CommonUtils.manualWait(4);

				List<WebElement> filterValueOptions = filterValueElement
						.findElements(By.cssSelector("li.picker-option"));
				boolean isFilterValueSelected = false;
				for (WebElement element : filterValueOptions) {
					if (isElementDisplayed(element)) {
						String elementText = getText(element);
						if (null != elementText && elementText.contains(filterValue)) {
							if (!click(element)) {
								throw new Exception("Not able to click on Filter value option value : " + filterValue);
							}

							isFilterValueSelected = true;
							break;
						}
					}
				}

				if (!isFilterValueSelected) {
					throw new Exception("Not able to select value '" + filterValue + "' for filter : " + filterKey);
				}

				click(searchPopupSearch_TextArea);
				CommonUtils.manualWait(1);
			}
		}
	}

	public boolean clickSearchButtonInAdvanceSearchPopup() throws Exception {

		if (!click(advanceSearch_Seach_Button)) {
			Log.error("Not able to click on Search Button in Search Bar");
			return false;
		}

		CommonUtils.manualWait(2);
		get();
		if (!PageLoadResult) {
			Log.error("List page is not loaded");
			return false;
		}

		return true;
	}

	public boolean addSearchFilterInSearchBar(String columnName, String operatorType, String filterValue)
			throws Exception {

		if (!click(advanceSearchBar_AddSeachCriteria_Button)) {
			Log.error("Not able to click on Add Search Criteria in Search Bar");
			return false;
		}
		CommonUtils.manualWait(2);

		WebElement filterWebElement = advanceSearchBar_FilterField_Div.get(advanceSearchBar_FilterField_Div.size() - 1);

		if (!click(filterWebElement)) {
			Log.error("Not able to click on Filter in Search Bar");
			return false;
		}
		CommonUtils.manualWait(2);

		WebElement filterInput = filterWebElement.findElement(By.tagName("input"));
		setText(filterInput, columnName, "TextBox");
		CommonUtils.manualWait(2);

		List<WebElement> filterOptions = filterWebElement.findElements(By.tagName("li"));
		if (null == filterOptions || filterOptions.size() == 0) {
			Log.error("Not able to add Column in Filters in Search Bar : " + columnName);
			return false;
		}

		if (!click(filterOptions.get(0))) {
			Log.error("Not able to click on Filter option for column in Search Bar : " + columnName);
			return false;
		}
		CommonUtils.manualWait(2);

		WebElement operatorWebElement = adanceSearch_OperatorField_Div.get(adanceSearch_OperatorField_Div.size() - 1);
		if (!click(operatorWebElement)) {
			Log.error("Not able to click on Operator in Search Bar");
			return false;
		}
		CommonUtils.manualWait(2);

		WebElement selectedOperatedElement = operatorWebElement.findElement(By.cssSelector("div>div"));
		String selectedOperation = getText(selectedOperatedElement);

		boolean isOpSelected = false;
		if (null != selectedOperation && selectedOperation.equalsIgnoreCase(operatorType)) {
			Log.debug("Operater already selected : " + operatorType);
			isOpSelected = true;
		} else {
			List<WebElement> operatorOptions = operatorWebElement.findElements(By.tagName("li"));
			for (WebElement element : operatorOptions) {
				if (isElementDisplayed(element)) {
					String text = getText(element);
					if (null != text && text.equalsIgnoreCase(operatorType.toLowerCase())) {
						if (!click(element)) {
							Log.error("Not able to click on Operator Option in Search Bar : " + operatorType);
							return false;
						}
						CommonUtils.manualWait(2);
						isOpSelected = true;
						break;
					}
				}
			}
		}

		if (!isOpSelected) {
			Log.error("Not able to select on Operator Option in Search Bar : " + operatorType);
			return false;
		}

		WebElement filterValueWebElement = advanceSearch_ValueField_Div.get(advanceSearch_ValueField_Div.size() - 1);
		if (!click(filterValueWebElement)) {
			Log.error("Not able to click on Filter Value in Search Bar");
			return false;
		}
		CommonUtils.manualWait(2);

		WebElement filterValueInput = filterValueWebElement.findElement(By.tagName("input"));
		setText(filterValueInput, filterValue, "TextBox");
		CommonUtils.manualWait(2);

		List<WebElement> filterValueOptions = filterValueWebElement.findElements(By.tagName("li"));
		String text = getText(filterValueOptions.get(0));
		if (text.equalsIgnoreCase(filterValue.toLowerCase())) {
			if (!click(filterValueOptions.get(0))) {
				Log.error("Not able to click on Value Option in Search Bar : " + filterValue);
				return false;
			}
			CommonUtils.manualWait(2);
		}

		return true;
	}

	public boolean removeAllSearchBarFilters() throws Exception {

		for (WebElement element : advanceSearchBar_RemoveFilter_List) {

			if (isElementDisplayed(element)) {
				if (!click(element)) {
					Log.error("Not able to click on Clear Filter in Search Bar");
					return false;
				}
			}

			CommonUtils.manualWait(2);
		}

		return true;
	}

	/**
	 * Enter text in Edit Text box
	 * 
	 * @param text
	 * @return
	 * @throws Exception
	 */
	public boolean enterTextInPopUpEditBox(String text) throws Exception {
		return setText(popUpEditText_TextArea, text, "TEXTBOX");
	}

	public boolean clickFirstCheckBox() throws Exception {

		if (!click(FirstRows_CheckBox)) {
			Log.error("Not able to click on First CheckBox from the list");
			return false;
		}

		CommonUtils.manualWait(2);
		return true;
	}

	public boolean clickSelectUnselectAllCheckBox() throws Exception {

		if (click(SelectionEnabled_CheckBox)) {
			CommonUtils.manualWait(2);
			return true;
		}

		Log.info("Not able to Click Selection Enabled Check Box");
		return false;
	}

	public boolean SelectActionViaActionSelectMenuForEmployee(String actionName) throws Exception {

		click(menuLable_dropDown);

		for (int i = 0; i < action_label.size(); i++) {
			WebElement element = action_label.get(i);
			if (isElementDisplayed(element)) {
				String element_velue = getText(element);
				if (element_velue.equals(actionName)) {
					return click(element);

				}
			}

		}
		return false;
	}

	public boolean selectFirstRow() throws Exception {

		if (click(FirstRows_CheckBox)) {

			CommonUtils.manualWait(2);
			return true;
		}

		return false;
	}

	public void selectRows(int startRow, int endRow) throws Exception {

		List<WebElement> rowsCheckBox = driver.findElements(By.cssSelector("table[class='grid-body'] label"));
		for (int i = 0; i < startRow; i++) {
			WebElement element = rowsCheckBox.get(i);
			scrollIntoView(element);
			rowsCheckBox = driver.findElements(By.cssSelector("table[class='grid-body'] label"));
		}

		for (int i = startRow; i <= endRow; i++) {
			WebElement element = rowsCheckBox.get(i);
			scrollIntoView(element);
			CommonUtils.manualWait(1);
			rowsCheckBox = driver.findElements(By.cssSelector("table[class='grid-body'] label"));
			click(element);
		}
	}

	public boolean selectAllRecords() throws Exception {

		if (isElementDisplayed(selectAllClearSelection_Link)) {

			String linkText = getText(selectAllClearSelection_Link);
			if (null != linkText && !linkText.contains("Select All")) {
				if (click(selectAllClearSelection_Link)) {
					CommonUtils.manualWait(2);
					return true;
				}

				Log.error("Not able to click on Select All Records link");
				return false;
			}

			Log.error("Select all link text is not correct : " + linkText);
			return false;
		}

		Log.error("Select All Records option not visible");
		return false;
	}

	public boolean scrollTillLastRow() throws Exception {

		boolean isReachedEnd = false;
		do {
			driver.findElement(By.xpath("//table[@class='grid-body'][1]")).sendKeys(Keys.END);
			try {
				driver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
				isReachedEnd = noMoreRecords_Div.isDisplayed();
			} catch (Exception e) {
				// Do nothing
			} finally {
				driver.manage().timeouts().implicitlyWait(Global.timeOutInSec, TimeUnit.SECONDS);
			}
		} while (!isReachedEnd);

		return isReachedEnd;
	}

	public boolean SelectActionViaActionSelectMenu(String actionName) throws Exception {

		if (!click(menuLable_dropDown)) {
			Log.error("Not able to click on Select drop down menu label");
			return false;
		}

		CommonUtils.manualWait(1);
		for (int i = 0; i < action_label.size(); i++) {
			WebElement element = action_label.get(i);
			if (isElementDisplayed(element)) {
				String element_velue = getText(element);
				if (element_velue.equals(actionName)) {
					return click(element);
				}
			}
		}

		Log.error("Action menu name not found : " + actionName);
		return false;
	}

	public String getErrorMesaage() {

		try {
			if (isElementDisplayed(ErrorMessage_Label))
				return getText(ErrorMessage_Label);
		} catch (Exception e) {
			Log.warn("Error message not Present!!");
		}

		return null;
	}

	public boolean clickSaveButton() throws Exception {

		if (click(Save_Button)) {
			waitForElementAppearAndDisapear(FormTriggerStatus_Label, 5);
			CommonUtils.manualWait(5);
			waitForPageLoad();
			return true;
		}
		return false;
	}

	public boolean clickCancelButton() throws Exception {

		if (click(Cancel_Button)) {
			waitForElementAppearAndDisapear(FormTriggerStatus_Label, 5);
			CommonUtils.manualWait(1);
			waitForPageLoad();
			return true;
		}
		return false;
	}

	public boolean SelectJObViaViewActionMenu(String actionName) throws Exception {

		click(FirstRows_CheckBox);
		CommonUtils.manualWait(2);
		click(menuLable_dropDown);

		for (int i = 0; i < action_label.size(); i++) {
			WebElement element = action_label.get(i);
			if (isElementDisplayed(element)) {
				String element_velue = getText(element);
				if (element_velue.equals(actionName)) {
					return click(element);

				}
			}

		}
		return false;
	}

	/**
	 * Verify passed values are present in tab of Flyout
	 * 
	 * @param flyoutTab
	 * @param contentToVerify
	 * @return null if success, or error message
	 * @throws Exception
	 */
	public String verifyFirstRowFlyoutContent(String flyoutTab, String... contentToVerify) throws Exception {

		ClickFirstBinocular();
		boolean result = clickFlyoutTab(flyoutTab);
		if (!result) {

			Log.error("Flyout TAB \'" + flyoutTab + "\' not opened!!");
			return "Flyout TAB \'" + flyoutTab + "\' not opened!!";
		}

		String flyoutText = getFlyoutText();
		return CommonUtils.verifyStringContains(flyoutText, contentToVerify);
	}

	/**
	 * This method is used to select values from drop down consisting of div
	 * elements only.
	 * 
	 * @param valueToSelect
	 * @return true if selected, false otherwise
	 * @throws Exception
	 */
	private boolean selectOptionFromDropDown(String valueToSelect) throws Exception {

		boolean selectAllExcept = false;
		if (valueToSelect.startsWith("!")) {
			selectAllExcept = true;
			valueToSelect = valueToSelect.substring(1);
		}

		/**
		 * Browse through the 'li' elements in page
		 */
		for (WebElement element : DropdownValues_List) {

			/**
			 * Check if current 'li' element is displayed
			 */
			if (isElementDisplayed(element)) {

				/**
				 * Get text from current 'li' element that is displayed and match it with passed
				 * option value
				 */
				String optionString = getText(element);

				if (selectAllExcept) {
					if (!optionString.equals(valueToSelect)) {

						/**
						 * Click on current 'li' element
						 */
						click(element);
						CommonUtils.manualWait(1);
					}
				} else {
					if (optionString.equals(valueToSelect)) {

						/**
						 * Click on current 'li' element and return true
						 */
						click(element);
						CommonUtils.manualWait(1);
						return true;
					}
				}
			}
		}

		if (selectAllExcept) {

			/**
			 * As this is Select all except condition, return true
			 */
			return true;
		} else {
			/**
			 * As no matching element found, throw exception
			 */
			throw new Exception("Value '" + valueToSelect + "' not found in drop down list!!");
		}
	}

	private boolean selectOptionFromDropDownList(String valueToSelect) throws Exception {

		/**
		 * Browse through the 'li' elements in page
		 */
		for (WebElement element : DropdownValues) {

			/**
			 * Check if current 'li' element is displayed
			 */
			if (isElementDisplayed(element)) {

				/**
				 * Get text from current 'li' element that is displayed and match it with passed
				 * option value
				 */
				String optionString = getText(element);
				Log.info("Got option value as : " + optionString);
				if (optionString.equals(valueToSelect)) {

					/**
					 * Click on current 'li' element and return true
					 */
					click(element);
					CommonUtils.manualWait(1);
					return true;
				}
			}
		}

		/**
		 * As no matching element found, throw exception
		 */
		throw new Exception("Tab '" + valueToSelect + "' not found in drop down list!!");
	}

	/**
	 * This method clicks on Binocular option present for the first row
	 * 
	 * @throws Exception
	 */
	public void ClickFirstBinocular() throws Exception {

		Log.info("Click First Binocular from the Links list");

		click(FirstBinocular_Icon);

		CommonUtils.manualWait(3);
	}

	/**
	 * Get Flyout header value
	 * 
	 * @return String Flyout header value
	 * @throws Exception
	 */
	public String getFlyoutNameValue() throws Exception {

		return getText(Flyout_Name_Label);
	}

	/**
	 * Get Flyout body value
	 * 
	 * @return Flyout body value
	 * @throws Exception
	 */
	public String getFlyoutText() throws Exception {

		return getText(Flyout_Body);
	}

	/**
	 * Click on the Flyout tab
	 * 
	 * @param tabName
	 * @return true if clicked, false otherwise
	 * @throws Exception
	 */
	public boolean clickFlyoutTab(String tabName) throws Exception {

		/**
		 * Iterate through available tab elements
		 */
		for (WebElement element : Flyout_Tabs) {

			/**
			 * Get the name of Flyout tab and match it against the passed value
			 */
			String name = getText(element);
			if (name.equalsIgnoreCase(tabName)) {

				/**
				 * Click and return true
				 */
				click(element);
				CommonUtils.manualWait(3);
				return true;
			}
		}

		/**
		 * As no matching tab found, throw exception
		 */
		throw new Exception("Tab '" + tabName + "' not found in Details Flyout!!");
	}

	/**
	 * Generic method to apply filters in single columns of Search List. This only
	 * works on Columns with Check Box filters
	 * 
	 * @param columnName          on which filter to apply
	 * @param valueToSelect       from passed column
	 * @param isSearch            true if want to search, false to enter data only
	 * @param clearBeforeSearch
	 * @param addColumnIfNotAdded
	 * @return true, if search returns result, false otherwise
	 * @throws Exception
	 */
	public final boolean searchFromColumnCheck(String columnName, String valueToSelect, boolean isSearch,
			boolean clearBeforeSearch, boolean addColumnIfNotAdded) throws Exception {

		/**
		 * Clear all searches and filters in List page
		 */
		if (clearBeforeSearch) {

			Log.info("Clearing all filters and Search.");
			clearAllFiltersAndSearch();
		}

		/**
		 * Add current column to view, if not already added
		 */
		if (addColumnIfNotAdded) {
			Log.info("Adding column '" + columnName + "', if not already present.");
			addColumnIfNotAdded(columnName);
		}

		boolean columnFound = false;

		/**
		 * Iterate over available column header values
		 */
		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			/**
			 * Fetch column name and verify it against passed column name
			 */
			WebElement element = TableHeaderValue_Label.get(i);
			WebElement nextElement = element;
			if (i + 1 < TableHeaderValue_Label.size()) {
				nextElement = TableHeaderValue_Label.get(i + 1);
			}

			scrollIntoView(element);
			String currentColumnName = getText(element);

			if (!isElementDisplayed(nextElement)) {
				scrollIntoView(nextElement);
			}

			if (null != currentColumnName && currentColumnName.equals(columnName)) {

				columnFound = true;

				/**
				 * As column is found, click on it to open dropdown list
				 */

				click(element);

				/**
				 * Select desired option from drop down list
				 */
				selectOptionFromDropDown(valueToSelect);

				/**
				 * If user wants to search, click on Filter button
				 */
				if (isSearch) {

					clickFilterButton();

					CommonUtils.manualWait(1);
					waitForPageLoad();

					get();

					if (!PageLoadResult) {

						Log.error("List page not loaded!!");
						throw new Exception("List page not loaded!!");
					}

					if (!isDataPresentInSearchTable()) {

						Log.info("No value present for Column : " + columnName + " and Value : " + valueToSelect);
						return false;
					}
				}

				return true;
			}
		}

		/**
		 * Throw exception if no column found with matching name
		 */
		if (!columnFound) {

			Log.error("Column '" + columnName + "' not found in search list!!");
			throw new Exception("Column '" + columnName + "' not found in search list!!");
		}

		return false;
	}

	/**
	 * Generic method to apply filters in single columns of Search List. This only
	 * works on Columns with Check Box filters
	 * 
	 * @param columnName          on which filter to apply
	 * @param valueToSelect       from passed column
	 * @param isSearch            true if want to search, false to enter data only
	 * @param addColumnIfNotAdded
	 * @return true, if search returns result, false otherwise
	 * @throws Exception
	 */
	public final boolean searchFromColumnClickOnly(String columnName, String valueToSelect, boolean clearBeforeSearch,
			boolean addColumnIfNotAdded) throws Exception {
		if (searchFromColumnCheck(columnName, valueToSelect, false, clearBeforeSearch, addColumnIfNotAdded)) {
			CommonUtils.manualWait(1);
			waitForPageLoad();

			get();

			if (!PageLoadResult) {

				Log.error("List page not loaded!!");
				throw new Exception("List page not loaded!!");
			}

			if (!isDataPresentInSearchTable()) {

				Log.info("No value present for Column : " + columnName + " and Value : " + valueToSelect);
				return false;
			}
			return true;
		}
		return false;
	}

	public final boolean selectFromColumnDropdown(String columnName, String valueToSelect, boolean clearBeforeSearch,
			boolean addColumnIfNotAdded) throws Exception {

		/**
		 * Clear all searches and filters in List page
		 */
		if (clearBeforeSearch) {

			Log.info("Clearing all filters and Search.");
			clearAllFiltersAndSearch();
		}

		/**
		 * Add current column to view, if not already added
		 */
		if (addColumnIfNotAdded) {
			Log.info("Adding column '" + columnName + "', if not already present.");
			addColumnIfNotAdded(columnName);
		}

		boolean columnFound = false;

		/**
		 * Iterate over available column header values
		 */
		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			/**
			 * Fetch column name and verify it against passed column name
			 */
			WebElement element = TableHeaderValue_Label.get(i);
			scrollIntoView(element);
			String currentColumnName = getText(element);

			if (currentColumnName.equals(columnName)) {

				columnFound = true;

				/**
				 * As column is found, scroll into view and click on it to open dropdown list
				 */
				scrollIntoView(element);
				click(element);

				/**
				 * Select desired option from drop down list
				 */
				selectOptionFromDropDownList(valueToSelect);

				/**
				 * If user wants to search, click on Filter button
				 */
				CommonUtils.manualWait(5);
				get();

				if (!PageLoadResult) {

					Log.error("List page not loaded!!");
					throw new Exception("List page not loaded!!");
				}

				if (!isDataPresentInSearchTable()) {

					Log.info("No value present for Column : " + columnName + " and Value : " + valueToSelect);
					return false;
				}

				return true;
			}
		}

		/**
		 * Throw exception if no column found with matching name
		 */
		if (!columnFound) {

			Log.error("Column '" + columnName + "' not found in search list!!");
			throw new Exception("Column '" + columnName + "' not found in search list!!");
		}

		return false;
	}

	/**
	 * Generic method to apply filters in single columns of Search List. This only
	 * works on Columns with Text filters
	 * 
	 * @param columnName          on which filter to apply
	 * @param valueToSearch       from passed column
	 * @param isSearch            true if want to search, false to enter data only
	 * @param clearBeforeSearch
	 * @param addColumnIfNotAdded
	 * @return true, if search returns result, false otherwise
	 * @throws Exception
	 */
	public final boolean searchFromColumn(String columnName, String valueToSearch, boolean isSearch,
			boolean clearBeforeSearch, boolean addColumnIfNotAdded) throws Exception {

		/**
		 * Clear all searches and filters in List page
		 */
		if (clearBeforeSearch) {

			Log.info("Clearing all filters and Search.");
			clearAllFiltersAndSearch();
		}

		/**
		 * Add current column to view, if not already added
		 */
		if (addColumnIfNotAdded) {
			Log.info("Adding column '" + columnName + "', if not already present.");
			if (!addColumnIfNotAdded(columnName)) {

				Log.error("Not able to add column '" + columnName + "' in List View");
				return false;
			}
		}

		boolean columnFound = false;

		/**
		 * Iterate over available column header values
		 */
		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			/**
			 * Fetch column name and verify it against passed column name
			 */
			WebElement element = TableHeaderValue_Label.get(i);

			scrollIntoView(element);
			String currentColumnName = getText(element);
			// As per discussion with Komal, Handled defect regarding double spaces of
			// Employee Owning office column
			String columnNameToValidate = columnName.replaceAll("\\s+", " ");
			if (currentColumnName.equals(columnNameToValidate)) {

				columnFound = true;

				/**
				 * As column is found click on it to open filter text box
				 */
				click(element);

				/**
				 * Enter value in Filter text box
				 */
				WebElement textElement = getFilterValueVisibleTextbox();
				setText(textElement, valueToSearch, "TextBox");

				/**
				 * If user wants to search, hit Enter key on Filter text box
				 */
				if (isSearch) {

					sendKeysToElement(getFilterValueVisibleTextbox(), Keys.ENTER);

					CommonUtils.manualWait(1);
					waitForPageLoad();

					get();

					if (!PageLoadResult) {

						Log.error("List page not loaded!!");
						throw new Exception("List page not loaded!!");
					}

					if (!isDataPresentInSearchTable()) {

						Log.info("No value present for Column : " + columnName + " and Value : " + valueToSearch);
						return false;
					}
				}

				return true;
			}
		}

		/**
		 * Throw exception if no column found with matching name
		 */
		if (!columnFound) {

			Log.error("Column '" + columnName + "' not found in search list!!");
			throw new Exception("Column '" + columnName + "' not found in search list!!");
		}

		return false;
	}

	/**
	 * Generic method to apply filters in multiple columns of Search List. This only
	 * works on Columns with Text filters
	 * 
	 * @param Key   value pair with Key as Column Name and Value as text to be
	 *              filtered
	 * @param clear Before Search
	 * @param add   Column If Not Added
	 * @return true, if search returns result, false otherwise
	 * @throws Exception
	 */
	public final boolean searchFromColumn(Map<String, String> columnMap, boolean clearBeforeSearch,
			boolean addColumnIfNotAdded) throws Exception {

		/**
		 * Clear all searches and filters in List page
		 */
		if (clearBeforeSearch) {

			Log.info("Clearing all filters and Search.");
			clearAllFiltersAndSearch();
		}

		/**
		 * Iterate over available <column,value> map values
		 */
		WebElement textElement = null;
		Iterator<Entry<String, String>> iterator = columnMap.entrySet().iterator();
		while (iterator.hasNext()) {

			/**
			 * Fetch column name and values to be filtered
			 */
			Entry<String, String> entry = iterator.next();
			String columnName = entry.getKey();
			String columnValue = entry.getValue();

			/**
			 * Add current column to view, if not already added
			 */
			if (addColumnIfNotAdded) {
				Log.info("Adding column '" + columnName + "', if not already present.");
				addColumnIfNotAdded(columnName);
			}

			/**
			 * Iterate over available column header values
			 */
			boolean isColumnFound = false;
			for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

				/**
				 * Fetch column name and verify it against passed column name
				 */
				WebElement element = TableHeaderValue_Label.get(i);
				scrollIntoView(element);
				String currentColumnName = getText(element);

				if (currentColumnName.equals(columnName)) {

					isColumnFound = true;

					/**
					 * As column is found, scroll into view and click on it to open dropdown list
					 */
					scrollIntoView(element);
					click(element);

					/**
					 * Enter value in Filter text box
					 */
					textElement = getFilterValueVisibleTextbox();
					setText(textElement, columnValue, "TextBox");

					break;
				}
			}

			/**
			 * Throw exception if no column found with matching name
			 */
			if (!isColumnFound) {

				Log.error("Column '" + columnName + "' not found in search list!!");
				throw new Exception("Column '" + columnName + "' not found in search list!!");
			}
		}

		/**
		 * Hit Enter key on last visible Filter text box to perform search
		 */
		sendKeysToElement(textElement, Keys.ENTER);

		CommonUtils.manualWait(1);
		waitForPageLoad();

		get();

		if (!PageLoadResult) {

			Log.error("List page not loaded!!");
			throw new Exception("List page not loaded!!");
		}

		/**
		 * Check if data is not present in table, return false
		 */
		if (!isDataPresentInSearchTable()) {

			Log.info("No value present in data table!!");
			return false;
		}

		return true;

	}

	/**
	 * Fetch column wise data with column name as Key and corresponding value for
	 * 1st row
	 * 
	 * @return Map with Column Name as Key and Corresponding first row value
	 * @throws Exception
	 */
	public final HashMap<String, String> getFirstRowValues() throws Exception {

		HashMap<String, String> returnMap = new HashMap<String, String>();

		List<WebElement> tableRows = Data_Table.findElements(By.tagName("tr"));
		if (null == tableRows || tableRows.size() == 0) {
			Log.error("No table row found!!");
			return null;
		}

		WebElement firstRow = tableRows.get(0);
		List<WebElement> columns = firstRow.findElements(By.tagName("td"));

		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			WebElement element = TableHeaderValue_Label.get(i);
			WebElement column = columns.get(i + 1);
			scrollIntoView(element);
			String currentColumnName = getText(element);
			String currentColumnValue = getText(column);

			if (!returnMap.containsKey(currentColumnName))
				returnMap.put(currentColumnName, currentColumnValue);
		}

		return returnMap;

	}

	/**
	 * Fetch column specific data.
	 * 
	 * @param columnName
	 * @return
	 * @throws Exception
	 */
	public final List<String> getColumnValues(String columnName) throws Exception {

		if (!isDataPresentInSearchTable()) {
			Log.error("No table row found!!");
			return null;
		}

		int columnIndex = -1;
		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			WebElement element = TableHeaderValue_Label.get(i);
			scrollIntoView(element);
			String currentColumnName = getText(element);
			if (currentColumnName.equals(columnName)) {
				columnIndex = i;
				break;
			}
		}

		if (columnIndex == -1) {
			Log.error("Column name not found : " + columnName);
			return null;
		}

		List<String> rturnList = new ArrayList<>();

		List<WebElement> tableRows = Data_Table.findElements(By.tagName("tr"));
		for (WebElement rowElement : tableRows) {
			List<WebElement> columns = rowElement.findElements(By.tagName("td"));
			WebElement columnElement = columns.get(columnIndex + 1);
			String currentColumnValue = getText(columnElement);
			if (null != currentColumnValue)
				currentColumnValue = currentColumnValue.trim();
			rturnList.add(currentColumnValue);
		}

		return rturnList;

	}

	/**
	 * Check if any data rows are present in search list
	 * 
	 * @return
	 * @throws Exception
	 */
	public final boolean isDataPresentInSearchTable() throws Exception {

		int rows = getNoOfRowsInTable();
		// Log.info("No of Rows in Search Table : " + rows);
		if (rows > 0) {
			return true;
		}

		Log.info("Data may not be present in search table!!");
		return false;
	}

	/**
	 * Returns no of data rows present in search table
	 * 
	 * @return no of rows or -1 is no rows present
	 * @throws Exception
	 */
	public int getNoOfRowsInTable() throws Exception {

		List<WebElement> tableRows = Data_Table.findElements(By.tagName("tr"));

		if (null != tableRows && !tableRows.isEmpty()) {
			int noOfRows = tableRows.size();
			if (noOfRows > 1) {
				Log.info("List page is loaded. No of records present : " + noOfRows);
				return noOfRows;
			} else if (noOfRows == 1) {
				if (isElementExists(NoResult_Label, 2) && isElementDisplayed(NoResult_Label)) {
					String tableText = getText(NoResult_Label);
					if (tableText.contains("Your search didn't return any results")) {

						Log.info("Data not present in search table!!");
						return 0;
					}
				}

				Log.info("Single row present in search table!!");
				return 1;
			}
		}

		Log.error("Data table not visible");
		return -1;
	}

	/**
	 * Click on Filter button
	 * 
	 * @return
	 * @throws Exception
	 */
	public boolean clickFilterButton() throws Exception {

		WebElement element = getVisibleFirstElement(Filter_Button);
		if (null != element) {
			if (clickByJS(element)) {

				CommonUtils.manualWait(2);
				waitForPageLoad();
				get();
				if (!PageLoadResult) {
					Log.error("List page is not loaded");
					return false;
				}
				return true;
			}

			return false;
		} else
			throw new Exception("Filter button not visible!!");
	}

	/**
	 * Clear all Filters and Searches applied earlier
	 * 
	 * @return
	 * @throws Exception
	 */
	public final boolean clearAllFiltersAndSearch() throws Exception {

		if (isElementExists(Clear_Button, 2) && isElementDisplayed(Clear_Button)) {

			click(Clear_Button);
			click(ClearAll_Label);
			get();
			if (!PageLoadResult) {
				Log.error("List page is not loaded");
				return false;
			}

			return true;
		}

		Log.warn("Not able to clear Filters And Searches as Clear button is not displayed!!");
		return false;
	}

	/**
	 * Add column whose name is passed in the list of not already present
	 * 
	 * @param columnName
	 * @return
	 * @throws Exception
	 */
	public final boolean addColumnIfNotAdded(String columnName) throws Exception {

		scrollIntoView(ColumnList_Lable);
		click(ColumnList_Lable);
		setText(ColumnSearch_TextBox, columnName, "TextBox");
		CommonUtils.manualWait(1);
		for (WebElement element : ColumnListValues_Label) {

			if (isElementDisplayed(element)) {

				String presentColumnName = getText(element.findElement(By.tagName("span")));
				// As per discussion with Komal, Handled defect regarding double spaces of
				// Employee Owning office column
				String columnNameToValidate = columnName.replaceAll("\\s+", " ");
				if (null != presentColumnName && presentColumnName.equals(columnNameToValidate)) {

					String text = element.getAttribute("class");
					if (null == text || text.isEmpty() || !text.trim().equals("selected")) {
						click(element);
						WebElement saveButton = getVisibleFirstElement(SaveOfColumn_Button);
						scrollIntoView(saveButton);
						click(saveButton);
						CommonUtils.manualWait(1);
						get();
						CommonUtils.manualWait(1);
						Log.info("Column Added to view : " + columnName);
						return true;
					} else {

						WebElement cancelButton = getVisibleFirstElement(CancelOfColumn_Button);
						scrollIntoView(cancelButton);
						click(cancelButton);
						CommonUtils.manualWait(1);
						Log.info("Column already Added to view : " + columnName);
						return true;
					}
				}
			}
		}

		WebElement cancelButton = getVisibleFirstElement(CancelOfColumn_Button);
		scrollIntoView(cancelButton);
		click(cancelButton);
		CommonUtils.manualWait(1);
		Log.info("Unable to add Column to view : " + columnName);
		return false;
	}

	/**
	 * Get visible filter textbox
	 * 
	 * @return
	 * @throws Exception
	 */
	public final WebElement getFilterValueVisibleTextbox() throws Exception {

		WebElement element = getVisibleFirstElement(FilterValue_Textbox);
		if (null != element)
			return element;
		else
			throw new Exception("Filter value text box not visible!!");
	}

	public ListBase_Page(WebDriver driver) {

		super(driver);

		try {
			PageFactory.initElements(driver, this);
		} catch (Exception ex) {
			Log.error("Error occurred in List Base Page Constructor : " + ex.getMessage());
			throw (ex);
		}

	}

	/**
	 * This method clicks on Action dropdown button in the side pop up bar
	 * 
	 * @param text
	 * @return
	 * @throws Exception
	 */
	public boolean clickActionButtonInSidePopUpBar() throws Exception {
		return click(actionButton);
	}

	/**
	 * This method clicks on Update option from Action drop down from side bar
	 * 
	 * @return
	 * @throws Exception
	 */
	public boolean clickOptionFromActionSideBar(String text) throws Exception {
		for (WebElement element : valueFromActionDropdown) {
			if (isElementDisplayed(element)) {

				String textValue = getText(element);
				if (textValue.contains(text)) {

					if (click(element)) {
						CommonUtils.manualWait(2);
						return true;
					} else {
						Log.error("Not able to click on desired value from  Action dropdown : " + text);
						return false;
					}
				}
			}
		}

		Log.error("Value not found in Action Drop down: " + text);
		return false;
	}

	public boolean clickStatusDropdown() throws Exception {
		CommonUtils.manualWait(2);
		return click(StatusSelect_DropDown);
	}

	@Override
	protected void load() {

	}

	@Override
	protected void isLoaded() {
		try {

			Log.info("Checking list page loaded or not");
			CommonUtils.manualWait(5);
			waitForPageLoad();

			if (!SwitchTothisPageFrame()) {
				PageLoadResult = false;
			} else {

				boolean elementDisplayed = false;

				waitForElement(Data_Table, Global.timeOutInSec, true);
				elementDisplayed = isElementDisplayed(Data_Table);
				if (elementDisplayed) {
					for (int timer = 0; timer < Global.timeOutInSec; timer += 5) {
						int noOfRows = getNoOfRowsInTable();
						if (noOfRows > 0) {
							Log.info("List page is loaded. Data is present!");
							PageLoadResult = true;
							return;
						}
						CommonUtils.manualWait(5);
					}

					Log.info("List page is loaded. Data may not be present!");
					PageLoadResult = true;
				} else {
					Log.error("List page is not loaded");
					PageLoadResult = false;
				}
			}
		} catch (Exception ex) {
			Log.error("Error occurred in List Page Isloaded function : " + ex.getMessage() + "--" + ex.toString());
		}
	}

	/**
	 * Mouse hover and then click on the edit icon displayed for passed element.
	 * 
	 * @param element
	 * @throws Exception
	 */
	public boolean mouseHoverAndClickEdit(WebElement element) throws Exception {

		Log.debug("Inside mouse hover and click edit method!");
		scrollIntoView(element);
		CommonUtils.manualWait(1);

		Log.debug("Perform Mouse Hover to element");
		mouseHoverAction(element);
		mouseHoverJScript(element);

		List<WebElement> linkElementList = element.findElements(By.tagName("a"));
		if (null == linkElementList || linkElementList.isEmpty()) {

			WebElement spanElement = element.findElement(By.tagName("span"));
			Log.debug("Clicking on Span element!");
			click(spanElement);

		} else {

			WebElement linkElement = linkElementList.get(0);
			Log.debug("Not clicking, only performing Mouse hover to Link element!");
			mouseHoverAction(linkElement);
			mouseHoverJScript(linkElement);
		}

		CommonUtils.manualWait(2);
		WebElement editElement = null;
		try {
			editElement = element.findElement(By.cssSelector("div[class='editcell bhi-edit-o ng-scope']"));
		} catch (NoSuchElementException e) {
			Log.error(e.getMessage(), e);
			return false;
		}

		if (isElementEnabled(editElement) && isElementDisplayed(editElement)) {

			if (click(editElement)) {
				CommonUtils.manualWait(2);
				return true;
			} else {
				Log.error("Not able to click on edit link.");
				return false;
			}
		} else {
			Log.error("Edit Element not displayed.");
			return false;
		}
	}

	/**
	 * To check if element exists.
	 * 
	 * @param element
	 * @return
	 */
	public boolean mousehoverAndCheckElementExists(WebElement element) {

		scrollIntoView(element);

		try {
			WebElement editElement = element.findElement(By.cssSelector("div[class='editcell bhi-edit-o ng-scope']"));
			return isElementExists(editElement, 0);
		} catch (NoSuchElementException e) {
			Log.warn("Edit column element not present!");
			return false;
		}
	}

	/**
	 * Check if field is editable
	 * 
	 * @param String field name
	 * @return
	 * @throws Exception
	 */
	public boolean checkIfFieldIsEditable(String columnName) throws Exception {

		Log.info("Adding column '" + columnName + "', if not already present.");
		addColumnIfNotAdded(columnName);

		int coumnIndex = -1;

		/**
		 * Iterate over available column header values
		 */
		for (int i = 0; i < TableHeaderValue_Label.size(); i++) {

			/**
			 * Fetch column name and verify it against passed column name
			 */
			WebElement element = TableHeaderValue_Label.get(i);
			scrollIntoView(element);
			String currentColumnName = getText(element);

			if (currentColumnName.equals(columnName)) {

				coumnIndex = i;
			}
		}

		/**
		 * Throw exception if no column found with matching name
		 */
		if (coumnIndex == -1) {
			Log.error("Column '" + columnName + "' not found in search list!!");
			throw new Exception("Column '" + columnName + "' not found in search list!!");
		}

		List<WebElement> tableRows = Data_Table.findElements(By.tagName("tr"));
		if (null == tableRows || tableRows.size() == 0) {
			Log.error("No table row found!!");
			return false;
		}

		WebElement firstRow = tableRows.get(0);
		List<WebElement> columns = firstRow.findElements(By.tagName("td"));
		WebElement column = columns.get(coumnIndex + 1);
		Log.info("Column Text : " + getText(column));

		return mousehoverAndCheckElementExists(column);
	}

	/**
	 * Generic method to apply filters in single columns of Search List. This only
	 * works on Columns with Check Box filters
	 * 
	 * @param columnName          on which filter to apply
	 * @param valueToSelect       from passed column
	 * @param isSearch            true if want to search, false to enter data only
	 * @param clearBeforeSearch
	 * @param addColumnIfNotAdded
	 * @return true, if search returns result, false otherwise
	 * @throws Exception
	 */
	public final boolean sortColumn(String columnName, boolean isAscending) throws Exception {

		Log.info("Adding column '" + columnName + "', if not already present.");
		if (!addColumnIfNotAdded(columnName)) {
			return false;
		}

		boolean columnFound = false;

		/**
		 * Iterate over available column header values
		 */
		for (int i = 1; i < TableHeader_Label.size(); i++) {

			/**
			 * Fetch column name and verify it against passed column name
			 */
			WebElement thElement = TableHeader_Label.get(i);
			WebElement element = thElement.findElement(By.cssSelector("span[class='menu-label-text ng-binding']"));
			scrollIntoView(element);
			String currentColumnName = getText(element);

			if (currentColumnName.equals(columnName)) {

				columnFound = true;

				/**
				 * As column is found, scroll into view and click on it to open dropdown list
				 */
				scrollIntoView(element);
				click(element);

				CommonUtils.manualWait(1);

				WebElement sortElement = null;

				if (isAscending)
					sortElement = thElement.findElement(By.cssSelector("i[class='bhi-sort-asc']"));
				else
					sortElement = thElement.findElement(By.cssSelector("i[class='bhi-sort-desc']"));

				click(sortElement);

				CommonUtils.manualWait(1);
				get();
				CommonUtils.manualWait(1);

				return true;
			}
		}

		/**
		 * Throw exception if no column found with matching name
		 */
		if (!columnFound) {

			Log.error("Column '" + columnName + "' not found in search list!!");
			throw new Exception("Column '" + columnName + "' not found in search list!!");
		}

		return false;
	}

	/**
	 * Get value from column name passed. This will wait for specified amount of
	 * seconds for value to be not null and empty.
	 * 
	 * @param columnName
	 * @param noOfSecToWait
	 * @return
	 * @throws Exception
	 */
	public String getValueFromColumn(String columnName, int noOfSecToWait) throws Exception {

		Log.info("Fetching value from Column : " + columnName);

		Map<String, String> firstRowValues = null;
		String columnValueValue = null;

		addColumnIfNotAdded(columnName);

		/**
		 * Removed waiting loop in this method to overcome session sharing issue.
		 */
		Log.info("Getting First row values");
		firstRowValues = getFirstRowValues();

		if (!firstRowValues.containsKey(columnName)) {
			Log.error("Column not present in List page : " + columnName);
			return null;
		}

		columnValueValue = firstRowValues.get(columnName);

		return columnValueValue;
	}

	/**
	 * This method is used to verify values from drop down consisting of div
	 * elements only.
	 * 
	 * @param valueToSelect
	 * @return true if present, false otherwise
	 * @throws Exception
	 */
	public boolean verifyOptionFromDropDown(String valueToSelect) throws Exception {

		/**
		 * Browse through the 'li' elements in page
		 */
		for (WebElement element : DropdownValues_List) {

			/**
			 * Check if current 'li' element is displayed
			 */
			if (isElementDisplayed(element)) {

				/**
				 * Get text from current 'li' element that is displayed and match it with passed
				 * option value
				 */
				String optionString = getText(element);
				Log.info("Got option value as : " + optionString);
				if (optionString.equals(valueToSelect)) {

					CommonUtils.manualWait(1);
					return true;
				}
			}
		}

		/**
		 * As no matching element found, throw exception
		 */
		throw new Exception("Tab '" + valueToSelect + "' not found in drop down list!!");
	}
}