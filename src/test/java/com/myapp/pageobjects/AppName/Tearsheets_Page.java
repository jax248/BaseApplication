package com.myapp.pageobjects.AppName;

import java.util.ArrayList;
import java.util.List;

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

public class Tearsheets_Page extends BasePage {

	public boolean PageLoadResult = false;

	@FindBy(how = How.CSS, css = "td.ThemeHeadingText")
	WebElement pageHeader_Div;

	@FindBy(how = How.CSS, css = "input.BHListFilter")
	WebElement searchBox_TextBox;

	@FindBy(how = How.CSS, css = "select[name='owners']")
	WebElement owners_ComboBox;

	@FindBy(how = How.CSS, css = "input.BHListSubmit")
	WebElement filter_Button;

	@FindBy(how = How.CSS, css = "td.ts-header a.prevPage>div")
	WebElement tsPrevPage_Link;

	@FindBy(how = How.CSS, css = "td.ts-header span.BHPageNumber")
	WebElement tsPagination_Div;

	@FindBy(how = How.CSS, css = "td.ts-header a.nextPage>div")
	WebElement tsNextPage_Link;

	@FindBy(how = How.CSS, css = "table#BHEntityTable_Tearsheet tbody.DBListBody")
	WebElement tearSheetData_TableBody;

	@FindBy(how = How.CSS, css = "table#BHEntityTable_Tearsheet thead td.DBListColumnHeading")
	List<WebElement> tearSheetData_TableHeader_List;

	public boolean searchTearSheetByName(String tearSheetName) throws Exception {

		waitForElement(searchBox_TextBox, 10, true);
		String tearSheetNameToSearch = tearSheetName.split("'")[0];
		if (!setText(searchBox_TextBox, tearSheetNameToSearch, "TextBox", true)) {
			Log.error("Not able to enter tear sheet name in search box : " + tearSheetName);
			return false;
		}

		CommonUtils.manualWait(1);

		if (!click(filter_Button)) {
			Log.error("Not able to click on Filter Button");
			return false;
		}

		CommonUtils.manualWait(5);
		return true;
	}

	public boolean selectOwner(String owner) throws Exception {

		waitForElement(owners_ComboBox, 10, true);
		if (null == owner) {
			owner = "$corporation";
		}
		setText(owners_ComboBox, owner, "ComboBox");
		CommonUtils.manualWait(5);

		return true;
	}

	private int getNoOfTSPages() throws Exception {
		// Get number of pages
		String paginationDivText = getText(tsPagination_Div);
		String[] paginationArray = paginationDivText.split("\\s+");
		String paginationText = paginationArray[3];
		return Integer.parseInt(paginationText);
	}

	public WebElement navigateToNthTSWebElement(int rowNumber, String tearSheetName) throws Exception {

		Log.info("Getting WebElement of TS '" + tearSheetName + "' at row number : " + rowNumber);
		int noOfPages = getNoOfTSPages();
		for (int i = 0; i < noOfPages - 1; i++) {
			CommonUtils.manualWait(1);
			scrollIntoView(pageHeader_Div);
			CommonUtils.manualWait(2);
			click(tsPrevPage_Link);
			CommonUtils.manualWait(5);
		}

		int noOfTeartSheetsFound = 0;
		for (int i = 0; i < noOfPages; i++) {
			Log.info("Checking for page : " + (i + 1) + "/" + noOfPages);
			List<WebElement> tearSheetData_List = tearSheetData_TableBody.findElements(By.tagName("tr"));
			for (WebElement tearSheetRowElement : tearSheetData_List) {
				if (!isElementExists(tearSheetRowElement, 2) || !isElementDisplayed(tearSheetRowElement)) {
					continue;
				}

				WebElement nameElement = tearSheetRowElement.findElement(By.cssSelector("td.DBListCell>div"));
				if (null != nameElement && isElementClickable(nameElement, 2) && isElementDisplayed(nameElement)) {
					String cTearSheetName = getText(nameElement);
					if (null != cTearSheetName && cTearSheetName.equals(tearSheetName)) {
						Log.info("Tear sheet '" + cTearSheetName + "' found at index : " + noOfTeartSheetsFound);
						if (noOfTeartSheetsFound == rowNumber) {
							return tearSheetRowElement;
						}
						noOfTeartSheetsFound++;
					}
				}
			}

			// Click on next page, if present
			if (i != noOfPages - 1) {
				CommonUtils.manualWait(1);
				scrollIntoView(pageHeader_Div);
				CommonUtils.manualWait(2);
				click(tsNextPage_Link);
				CommonUtils.manualWait(5);
			}
		}

		Log.error("WebElement not found for TS '" + tearSheetName + "' at row number : " + rowNumber);
		return null;
	}

	public int getNumberOfTearSheetPresent(String tearSheetName) throws Exception {

		int noOfPages = getNoOfTSPages();

		int noOfTeartSheetsFound = 0;
		for (int i = 0; i < noOfPages; i++) {
			Log.info("Checking for page : " + (i + 1) + "/" + noOfPages);
			List<WebElement> tearSheetData_List = tearSheetData_TableBody.findElements(By.tagName("tr"));
			for (WebElement tearSheetRowElement : tearSheetData_List) {
				if (!isElementExists(tearSheetRowElement, 2) || !isElementDisplayed(tearSheetRowElement)) {
					continue;
				}

				WebElement nameElement = tearSheetRowElement.findElement(By.cssSelector("td.DBListCell>div"));
				if (null != nameElement && isElementClickable(nameElement, 2) && isElementDisplayed(nameElement)) {
					String cTearSheetName = getText(nameElement);
					if (null != cTearSheetName && cTearSheetName.equals(tearSheetName)) {
						noOfTeartSheetsFound++;
					}
				}
			}

			// Click on next page, if present
			if (i != noOfPages - 1) {
				CommonUtils.manualWait(1);
				scrollIntoView(pageHeader_Div);
				CommonUtils.manualWait(2);
				click(tsNextPage_Link);
				CommonUtils.manualWait(5);
			}
		}

		return noOfTeartSheetsFound;
	}

	public List<String> getEntityIDsFromTearSheet(int rowNumber, String entityName, String tearSheetName,
			WebElement tsRowElement) throws Exception {

		if (null != tsRowElement) {
			WebElement expandRowElement = tsRowElement.findElement(By.cssSelector("a[onclick*='onExpandRow']"));
			if (!click(expandRowElement)) {
				Log.error("Not able to click on Expan row element for tear sheet : " + tearSheetName);
				return null;
			}

			CommonUtils.manualWait(5);

			String rowClass = tsRowElement.getAttribute("class");
			String rowSuffix = rowClass.split(" ")[1];
			String rowDetailsCss = "tr.DBExpandedList" + rowSuffix + " table.DBExpandedList";

			// Log.info("Expanded row CSS Selector : " + rowDetailsCss);
			List<WebElement> expandedRowsTableList = tearSheetData_TableBody
					.findElements(By.cssSelector(rowDetailsCss));
			Log.info("Number of Entities in Current tear sheet (Including Hidden) : " + expandedRowsTableList.size());
			for (int loopRowCounter = 0; loopRowCounter < expandedRowsTableList.size(); loopRowCounter++) {

				WebElement expandedRowTableElement = expandedRowsTableList.get(loopRowCounter);
				if (isElementDisplayed(expandedRowTableElement)) {
					WebElement entityHeadingElement = expandedRowTableElement
							.findElement(By.cssSelector("th.BHHeadingTitle"));
					if (isElementDisplayed(entityHeadingElement)) {
						String headingText = getText(entityHeadingElement);
						Log.info("Current heading text : " + headingText);
						if (null != headingText && headingText.contains(entityName)) {

							String recordsCountString = headingText.split("\\(")[1];
							recordsCountString = recordsCountString.substring(0, recordsCountString.length() - 1);
							int recordsCount = Integer.parseInt(recordsCountString);
							Log.debug("Total no of Records : " + recordsCount);

							if (recordsCount > 25) {
								// Set no of pages to Maximum
								WebElement countsPerPageElement = expandedRowTableElement
										.findElement(By.cssSelector("select#countPerPage"));
								setText(countsPerPageElement, "500 per page", "ComboBox");
								CommonUtils.manualWait(5);
							}

							// Get current and possible no of pages
							WebElement pageNumberElement = expandedRowTableElement
									.findElement(By.cssSelector("span.BHPageNumber"));
							String pageNumberText = getText(pageNumberElement);

							if (null == pageNumberText) {
								Log.error("Not able to get Page Number text value");
								return null;
							}

							String pageNumberArray[] = pageNumberText.split("\\s+");
							String cPageNumberString = pageNumberArray[1];
							String tPageNumberString = pageNumberArray[3];

							int cPageNumber = Integer.parseInt(cPageNumberString);
							int tPageNumber = Integer.parseInt(tPageNumberString);

							List<String> returnList = new ArrayList<String>();

							for (; cPageNumber <= tPageNumber; cPageNumber++) {

								List<WebElement> entityIDList = expandedRowTableElement
										.findElements(By.cssSelector("a.specialEntityLink"));
								for (WebElement entityIDElement : entityIDList) {
									if (isElementDisplayed(entityIDElement)) {
										String entityIDText = getText(entityIDElement);
										if (null != entityIDText) {
											returnList.add(entityIDText);
										}
									}
								}

								if (cPageNumber < tPageNumber) {
									// Click on next page
									WebElement nextPageElement = expandedRowTableElement
											.findElement(By.cssSelector("a.nextPage>div"));
									if (!click(nextPageElement)) {
										Log.error("Not able to click on Next Page!");
										return null;
									}

									CommonUtils.manualWait(5);
								}
							}

							Log.info("No of records found for '" + entityName + "' : " + returnList.size());
							return returnList;
						}
					}
				}
			}

			Log.error("Entity '" + entityName + "' not found in Tearsheet name : " + tearSheetName);
			return null;
		}

		Log.error("Tear sheet not found with name : " + tearSheetName);
		return null;
	}

	public String getOwnerNameValue(int rowNumber, String tearSheetName, WebElement tsRowElement) throws Exception {

		Log.info("Fetching Owner of TS '" + tearSheetName + "' at row number : " + rowNumber);
		if (null != tsRowElement) {
			WebElement ownerElement = tsRowElement.findElement(By.cssSelector("td:nth-child(9)>div"));
			if (isElementDisplayed(ownerElement)) {
				String cOwnerName = getText(ownerElement);
				return cOwnerName;
			} else {
				Log.error("Owner name not displayed");
				return null;
			}
		} else {
			Log.error("Tear sheet row element not found");
		}

		Log.error("Tear sheet not found with name : " + tearSheetName);
		return null;
	}

	public String getEntityCountValue(int rowNumber, String entityName, String tearSheetName, WebElement tsRowElement)
			throws Exception {

		Log.info("Fetching Entity count of TS '" + tearSheetName + "' for Entity '" + entityName + "' at row number : "
				+ rowNumber);
		if (null != tsRowElement) {
			int columnCounter = -1;
			for (int i = 0; i < tearSheetData_TableHeader_List.size(); i++) {
				WebElement element = tearSheetData_TableHeader_List.get(i);
				if (isElementDisplayed(element)) {
					String elementText = getText(element);
					if (null != elementText && elementText.equalsIgnoreCase(entityName)) {
						columnCounter = i;
						break;
					}
				}
			}

			if (columnCounter == -1) {
				Log.error("Column not found for Entity : " + entityName);
				return null;
			}

			List<WebElement> entityCountsList = tsRowElement.findElements(By.cssSelector("td"));
			WebElement entityElement = entityCountsList.get(columnCounter);

			if (isElementDisplayed(entityElement)) {
				return getText(entityElement);
			}
		}

		Log.error("Tear sheet not found with name : " + tearSheetName);
		return null;
	}

	public boolean deleteAllDuplicateTearSheets(String tearSheetName, String owner) throws Exception {

		boolean isTearSheetFound = false;
		boolean isTearSheetDeleted = false;
		List<WebElement> tearSheetData_List = tearSheetData_TableBody.findElements(By.tagName("tr"));
		for (WebElement tearSheetRowElement : tearSheetData_List) {
			if (!isElementExists(tearSheetRowElement, 2) || !isElementDisplayed(tearSheetRowElement)) {
				continue;
			}

			WebElement nameElement = tearSheetRowElement.findElement(By.cssSelector("td.DBListCell>div"));
			if (isElementDisplayed(nameElement)) {
				String cTearSheetName = getText(nameElement);
				if (null != cTearSheetName && cTearSheetName.equals(tearSheetName)) {
					Log.info("Tear sheet '" + cTearSheetName + "' found. Now Check for sheets having owner as : "
							+ owner);

					WebElement ownerElement = tearSheetRowElement.findElement(By.cssSelector("td:nth-child(9)>div"));
					if (isElementDisplayed(ownerElement)) {
						String cOwnerName = getText(ownerElement);
						if (null != cOwnerName && cOwnerName.equals(owner)) {
							Log.info("Deleteing Tear Sheet '" + cTearSheetName + "' found having owner as : " + owner);
							isTearSheetFound = true;
							WebElement deleteElement = tearSheetRowElement
									.findElement(By.cssSelector("img.DBRowDelete"));
							if (isElementDisplayed(deleteElement)) {

								if (!click(deleteElement)) {
									Log.warn("Not able to click on Delete button");
								}

								CommonUtils.manualWait(2);

								String alertMessage = getAlertMessage();
								if (alertMessage.contains("delete this record")) {
									if (acceptAlert()) {
										Log.info("Record deleted");
										CommonUtils.manualWait(5);
										isTearSheetDeleted = true;
									} else {
										Log.error("Not able to accept alert");
									}
								} else {
									Log.warn("Alert message text not correct. Found : " + alertMessage);
								}
							} else {
								Log.warn("Delete button not present.");
							}
						}
					}
				}
			}
		}

		if (!isTearSheetFound) {
			Log.error("Tear sheet not found with name as '" + tearSheetName + "' and Owner as '" + owner + "'");
		}

		if (!isTearSheetDeleted) {
			Log.error("Tear sheet found but not deleted with name as '" + tearSheetName + "' and Owner as '" + owner
					+ "'");
		}

		return false;
	}

	// Contructor
	public Tearsheets_Page(WebDriver driver) throws Exception {
		super(driver);
		try {
			PageFactory.initElements(driver, this);
		} catch (Exception ex) {
			Log.error("Error occurred in Home_Page Constructor : " + ex.getMessage());
			throw (new Exception("Error occurred in Home_Page Constructor : " + ex.getMessage() + ex.getCause()));
		}
	}

	@Override
	protected void load() {
	}

	public boolean SwitchTothisPageFrame() {
		try {
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[id*='BHSWindow']")));
			Log.info("Switched to TearSheet Frame");
			return true;
		} catch (Exception ex) {

			Log.error("Unable to switch to TearSheet frame : " + ex.getMessage());
			return false;
		}

	}

	@Override
	protected void isLoaded() {
		try {

			Log.info("Checking if TearSheet Page is loaded");
			waitForPageLoad();

			SwitchTothisPageFrame();

			waitForElement(searchBox_TextBox, Global.timeOutInSec, false);

			if (isElementDisplayed(searchBox_TextBox)) {
				CommonUtils.manualWait(5);
				PageLoadResult = true;
			} else
				PageLoadResult = false;

		} catch (Exception ex) {
			Log.error("Tearsheet Page not loaded : ", ex);
		}
	}
}
