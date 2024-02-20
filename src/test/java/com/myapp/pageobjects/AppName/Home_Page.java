package com.myapp.pageobjects.AppName;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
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

public class Home_Page extends BasePage {

	public boolean PageLoadResult = false;
	@FindBy(how = How.CSS, css = "ul[class*=buttonmenu] a")
	List<WebElement> addButtonMenuOptions;

	// [START] Common locators
	@FindBy(how = How.XPATH, xpath = "//*[@id='new-menu']/label[text()='Menu']")
	WebElement MainMenu_Label;

	@FindBy(how = How.CSS, css = "#menu-expand")
	WebElement MainMenu_Expanded_area;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.dashboard")
	WebElement MainMenu_Dashboard_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.task")
	WebElement MainMenu_Tasks_Label;

	@FindBy(how = How.CSS, css = "#bhBody > div.faster-find-results.ng-scope > div.results-listing.scrollable > div")
	WebElement NotfoundResult_text;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.clientcontact")
	WebElement MainMenu_Contacts_Label;

	@FindBy(how = How.CSS, css = "label[class='pl-drop']")
	WebElement interface_Label;

	@FindBy(how = How.CSS, css = "li[class='pl-selection'] a")
	List<WebElement> interfaceOptions_List;

	// [END]

	// [START] GS locators
	@FindBy(how = How.CSS, css = ".XPButton.entity-list.candidate")
	WebElement MainMenu_Employee_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.jobsubmission")
	WebElement MainMenu_Shortlists_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.clientcorporation")
	WebElement MainMenu_Customers_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.planner")
	WebElement MainMenu_Calendar_Label;

	// [END]

	// [START] Healthcare locators
	@FindBy(how = How.CSS, css = ".XPButton.entity-list.lead")
	WebElement MainMenu_Leads_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.candidate")
	WebElement MainMenu_Candidate_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.jobsubmission")
	WebElement MainMenu_Links_Label;

	@FindBy(how = How.CSS, css = ".XPButton.entity-list.jobsubmission")
	WebElement MainMenu_Submissions_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Healthcare Client']")
	WebElement AddHealthcareClient_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Education Client']")
	WebElement AddEducationClient_Label;

	@FindBy(how = How.CSS, css = ".clientcorporation")
	WebElement MainMenu_Clients_Label;

	@FindBy(how = How.CSS, css = ".opportunity")
	WebElement MainMenu_Opportunities_Label;

	@FindBy(how = How.CSS, css = ".joborder")
	WebElement MainMenu_JobOrder_Label;

	@FindBy(how = How.CSS, css = ".placement")
	WebElement MainMenu_Placements_Label;

	// [END]

	@FindBy(how = How.CSS, css = ".clientcorporation")
	WebElement MainMenu_Companies_Label;

	// [START] Common locators

	// QuickSeach
	@FindBy(how = How.CSS, css = ".picker-input.ui-autocomplete-input")
	WebElement QuickSearch_TextBox;

	// Add Profile Button
	@FindBy(how = How.CSS, css = "span[data-automation-id='FastAddButton']")
	WebElement Add_Button;

	@FindBy(how = How.CSS, css = "ul.buttonmenu")
	WebElement option_Div;

	// Right Top Corner Buttons
	@FindBy(how = How.CSS, css = ".print.bhi-print")
	WebElement Print_Button;

	@FindBy(how = How.CSS, css = ".reload.bhi-refresh-o")
	WebElement Refresh_Button;

	@FindBy(how = How.CSS, css = ".close.bhi-close-o")
	WebElement Close_Button;

	@FindBy(how = How.CSS, css = "li.logout")
	WebElement User_Label;

	@FindBy(how = How.CSS, css = "div.logout-link a")
	WebElement Logout_Label;

	// Left Navigation bar

	@FindBy(how = How.CSS, css = "#close_all")
	WebElement CloseAllTabs_Button;

	@FindBy(how = How.CSS, css = "#Drop2Parse > div")
	WebElement DropToParse_Button;

	//

	@FindBy(how = How.XPATH, xpath = ".//*[@id='bh_headerBox']//input[@placeholder='Find']")
	WebElement Find_TextBox;

	// Add Profiles labels

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Contact']")
	WebElement AddContact_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Task']")
	WebElement AddTask_Label;

	@FindBy(how = How.CSS, css = "a[data-automation-id='Opportunity'")
	WebElement addOpportunity_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Distribution List']")
	WebElement AddDistributionList_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Note']")
	WebElement AddNote_Label;
	// [END] Common locators

	// [START] GS locators

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Employee']")
	WebElement AddEmployee_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Customer']")
	WebElement AddCustomer_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Order']")
	WebElement AddOrder_Label;

	// [END] GS locators

	// [START] Healthcare locators
	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Lead']")
	WebElement AddLead_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Candidate']")
	WebElement AddCandidate_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Candidat']")
	WebElement AddCandidat_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Client']")
	WebElement AddClient_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Opportunity']")
	WebElement AddOpportunity_Label;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Job']")
	private WebElement AddJob_Label;

	@FindBy(how = How.XPATH, xpath = ".//input[@value='Job Posting']/preceding-sibling::a")
	private WebElement AddJobOrder_GenericLabel;

	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Placement']")
	WebElement AddPlacement_Label;
	// [END]

	// [START] PS - Modis - Wave 2 locators
	@FindBy(how = How.XPATH, xpath = ".//*[@data-automation-id='Company']")
	WebElement AddCompany_Label;
	// [END]

	// Tools menu label
	@FindBy(how = How.CSS, css = "li#sub-tools")
	WebElement Tools_Label;

	@FindBy(how = How.CSS, css = "li#sub-marketplace")
	WebElement marketPlace_Label;

	@FindBy(how = How.PARTIAL_LINK_TEXT, partialLinkText = "Job Boards")
	WebElement JobBoards_Label;

	@FindBy(how = How.XPATH, xpath = "//a[text()='Resume Wizard']")
	WebElement MainMenu_ResumeWizard_Label;

	@FindBy(how = How.CSS, css = ".bbo")
	WebElement MainMenu_BalckOffice_Label;

	@FindBy(how = How.CSS, css = "div#lowermenu ul li a")
	List<WebElement> lowerSubMenu_List;

	// ****************************** Methods

	public void clickAddButton() throws Exception {

		if (!isElementExists(option_Div, 0) || !isElementDisplayed(option_Div)) {

			waitUntil(Global.timeOutInSec, ExpectedConditions.elementToBeClickable(Add_Button));
			if (!click(Add_Button)) {
				throw new Exception("Not able to click Add button!");
			}
			CommonUtils.manualWait(2);

			if (!isElementExists(option_Div, 0) || !isElementDisplayed(option_Div)) {
				Log.warn("Menu options not diaplyed after clicking Add button. Again clicking on Add button!");
				if (!click(Add_Button)) {
					throw new Exception("Not able to click Add button!");
				}
				CommonUtils.manualWait(2);
				if (!isElementExists(option_Div, 0) || !isElementDisplayed(option_Div)) {

					Log.warn("Menu options not diaplyed after clicking Add button twice. Refreshing Home Page!");
					clickRefreshButton();
					CommonUtils.manualWait(2);

					PageLoadResult = false;
					get();
					if (!PageLoadResult) {
						throw new Exception("Not able to load home page after refreshing home page!");
					}

					Log.info("Clicking Add buttong after Refreshing Home Page!");
					waitUntil(Global.timeOutInSec, ExpectedConditions.elementToBeClickable(Add_Button));
					if (!click(Add_Button)) {
						throw new Exception("Not able to click Add button!");
					}
					CommonUtils.manualWait(2);
					if (!isElementExists(option_Div, 0) || !isElementDisplayed(option_Div)) {
						throw new Exception(
								"Menu options not diaplyed after clicking Add button twice and clicking after refreshing home page.");
					}
				}
			}
		}
	}

	public boolean isAddOptionPresent(String option) throws Exception {

		CommonUtils.manualWait(1);
		for (WebElement element : addButtonMenuOptions) {
			if (isElementDisplayed(element)) {
				String elementText = getText(element);
				if (null != elementText & !elementText.isEmpty()) {
					if (elementText.equalsIgnoreCase(option)) {
						return true;
					}

				}
			}
		}
		Log.error("Add Option not present::" + option);
		return false;
	}

	public boolean clickAddOpportunityButton() throws Exception {

		clickAddButton();

		if (!click(AddOpportunity_Label)) {
			Log.error("Not able to click Opportunity button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddLeadButton() throws Exception {
		clickAddButton();

		if (!click(AddLead_Label)) {
			Log.error("Not able to click Lead button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddCustomerButton() throws Exception {
		clickAddButton();

		if (!click(AddCustomer_Label)) {
			Log.error("Not able to click Customer button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddClientCustomerCompanyButton() throws Exception {

		clickAddButton();

		if (isElementExists(AddCustomer_Label, 0)) {
			if (!click(AddCustomer_Label)) {
				Log.error("Not able to click Customer button!");
				return false;
			}
			CommonUtils.manualWait(2);
			return true;
		} else if (isElementExists(AddClient_Label, 0)) {
			if (!click(AddClient_Label)) {
				Log.error("Not able to click Client button!");
				return false;
			}
			CommonUtils.manualWait(2);
			return true;
		} else if (isElementExists(AddCompany_Label, 0)) {
			if (!click(AddCompany_Label)) {
				Log.error("Not able to click Company button!");
				return false;
			}
			CommonUtils.manualWait(2);
			return true;
		}

		Log.error("Client or Customer label is not present!");
		return false;
	}

	public boolean clickAddCompanyButton() throws Exception {
		clickAddButton();

		if (!click(AddCompany_Label)) {
			Log.error("Not able to click Company button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddCandidateEmployeeButton() throws Exception {

		clickAddButton();

		switch (Global.applicationEnvironment) {
		case "GS":
		case "GS_CA":
		case "HLT":
		case "HLT_SOLPH":
		case "HLT_RPH":
			if (!click(AddEmployee_Label)) {
				Log.error("Not able to click Employee label!");
				return false;
			}
			break;
		case "PS_MW2":
		case "PS_FOW4":
		case "PS_LW5":
		case "PS_FOW4_TAD":
		case "PS_LW5_TAD":
			if (!click(AddCandidate_Label)) {
				Log.error("Not able to click Candidate label!");
				return false;
			}
			break;
		case "GS_CA_FPL":
			if (!click(AddCandidat_Label)) {
				Log.error("Not able to click Candidat label!");
				return false;
			}
			break;
		default:
			throw new Exception(
					"Employee/Candidate/Candidat label Switch case implementation not found for Application environment : "
							+ Global.applicationEnvironment);
		}

		CommonUtils.manualWait(5);
		return true;
	}

	public boolean clickAddTaskButton() throws Exception {
		clickAddButton();

		if (!click(AddTask_Label)) {
			Log.error("Not able to click Task button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddNoteButton() throws Exception {
		clickAddButton();

		if (!click(AddNote_Label)) {
			Log.error("Not able to click Note button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddContactButton() throws Exception {
		clickAddButton();

		if (!click(AddContact_Label)) {
			Log.error("Not able to click Contact button!");
			return false;
		}
		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickAddJobOrderButton() throws Exception {

		clickAddButton();
		switch (Global.applicationEnvironment) {
		case "GS":
		case "GS_CA":
		case "HLT":
		case "HLT_SOLPH":
		case "HLT_RPH":
			if (!click(AddOrder_Label)) {
				Log.error("Not able to click Order label!");
				return false;
			}
			break;
		case "PS_MW2":
		case "PS_FOW4":
		case "PS_LW5":
		case "PS_FOW4_TAD":
		case "PS_LW5_TAD":
			if (!click(AddJob_Label)) {
				Log.error("Not able to click Job label!");
				return false;
			}
			break;
		case "GS_CA_FPL":
			if (!click(AddJobOrder_GenericLabel)) {
				Log.error("Not able to click Job/Order label!");
				return false;
			}
			break;
		default:
			throw new Exception(
					"Employee/Candidate/Candidat label Switch case implementation not found for Application environment : "
							+ Global.applicationEnvironment);
		}

		CommonUtils.manualWait(2);
		return true;
	}

	public boolean changeAdminInterfaceToLegal() throws Exception {

		if (click(interface_Label)) {

			CommonUtils.manualWait(2);
			if (click(interfaceOptions_List.get(0))) {
				Log.info("Changed Admin interface option to Legal");
				CommonUtils.manualWait(5);
				return true;
			}
			Log.error("Not able to click on Legal option under Admin interface");
		} else {
			Log.error("Not able to click on Admin interface");
		}

		return false;
	}

	public boolean changeAdminInterfaceToFO() throws Exception {

		if (isElementExists(interface_Label, 5)) {
			if (click(interface_Label)) {

				CommonUtils.manualWait(2);
				if (click(interfaceOptions_List.get(1))) {
					Log.info("Changed Admin interface option to FO");
					CommonUtils.manualWait(5);
					return true;
				}
				Log.error("Not able to click on FO option under Admin interface");
			} else {
				Log.error("Not able to click on Admin interface");
			}
		} else {
			Log.warn("Not changing interface as its not present!");
		}

		return false;
	}

	public boolean changeInterfaceValue(String interfaceOptionToSelect) throws Exception {

		boolean isInterfaceSelected = false;
		boolean isInterfaceFound = false;
		if (click(interface_Label)) {
			for (WebElement element : interfaceOptions_List) {
				if (isElementExists(element, 2) & isElementDisplayed(element)) {
					String elementText = getText(element);
					Log.info("Interface options available:-" + elementText);
					if ((elementText != null) && (elementText.trim().toLowerCase()
							.equalsIgnoreCase(interfaceOptionToSelect.toLowerCase()))) {
						isInterfaceFound = true;
						if (click(element)) {
							isInterfaceSelected = true;
							break;
						} else {
							throw new Exception("Not able to click on Interface : " + interfaceOptionToSelect);
						}
					}
				}
			}
		}

		if (isInterfaceSelected) {
			refreshPage();
			CommonUtils.manualWait(2);
			acceptAlert();
			CommonUtils.manualWait(5);
			return true;
		}

		if (!isInterfaceFound) {
			throw new Exception("Not able to found Interface : " + interfaceOptionToSelect);
		}

		throw new Exception("Not able to found/click on Interface : " + interfaceOptionToSelect);
	}

	public boolean changeAdminInterfaceToModisEnglish() throws Exception {

		if (click(interface_Label)) {

			CommonUtils.manualWait(2);
			if (click(interfaceOptions_List.get(0))) {
				Log.info("Changed Admin interface option to MODIS English");
				CommonUtils.manualWait(5);
				return true;
			}
			Log.error("Not able to click on MODIS English option under Admin interface");
		} else {
			Log.error("Not able to click on Admin interface");
		}

		return false;
	}

	public boolean dropResume(String filePath) {
		try {
			switchtoDefaultFrame();
			dropFileToElement(filePath, DropToParse_Button, 0, 0);
			return true;
		} catch (Exception ex) {
			Log.error("Error occurred while trying to drop the file : " + ex.getMessage());
			return false;
		}
	}

	public void logoutFromApplication() throws Exception {

		switchtoDefaultFrame();
		click(User_Label);
		CommonUtils.manualWait(5);

		click(Logout_Label);

		CommonUtils.manualWait(5);
		if (isAlertPresent()) {
			CommonUtils.manualWait(1);
			acceptAlert();
		}

		waitForPageLoad();
		CommonUtils.manualWait(5);
	}

	public Home_Page(WebDriver driver) throws Exception {

		super(driver);

		try {
			PageFactory.initElements(driver, this);
		} catch (Exception ex) {
			Log.error("Error occurred in Home_Page Constructor : " + ex.getMessage());
			throw (new Exception("Error Occurred in Home_Page Constructor : " + ex.getMessage() + ex.getCause()));
		}
	}

	@Override
	protected void load() {

	}

	public boolean QuickSearchAndOpenProfile(String SearchString, String ResultsNumber) throws Exception {
		switchtoDefaultFrame();
		waitForElement(QuickSearch_TextBox, 20, true);
		setText(QuickSearch_TextBox, SearchString, "TextBox");

		CommonUtils.manualWait(2);

		int ResultsID = 0;

		if (ResultsNumber != "")
			ResultsID = Integer.parseInt(ResultsNumber);

		if (ResultsID > 1)
			click(driver.findElement(By.xpath("(//li[@class='ui-menu-item'])[" + ResultsNumber + "]")));
		else
			click(driver.findElement(By.xpath("(//li[@class='ui-menu-item'])[1]")));

		return true;
	}

	public boolean QuickSearchNoResultFound(String SearchString) throws Exception {
		switchtoDefaultFrame();
		waitForElement(QuickSearch_TextBox, 20, true);
		click(QuickSearch_TextBox);
		setText(QuickSearch_TextBox, SearchString, "TextBox");
		CommonUtils.manualWait(2);
		setText(QuickSearch_TextBox, "KEYS.RETURN", "TextBox");

		CommonUtils.manualWait(2);

		return true;
	}

	public boolean clickRefreshButton() throws Exception {

		switchtoDefaultFrame();
		waitForElement(Refresh_Button, 20, true);
		Log.info("Clicking on Refresh button");

		return click(Refresh_Button);
	}

	public void switchtoDefaultFrame() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception ex) {
			// TO NOTHING
		}
	}

	public boolean clickCloseAllButton() throws Exception {

		switchtoDefaultFrame();
		waitForElement(CloseAllTabs_Button, 20, true);
		click(CloseAllTabs_Button);
		CommonUtils.manualWait(3);

		return true;
	}

	public boolean ClickCloseCurrentTabButton() throws Exception {

		switchtoDefaultFrame();
		waitForElement(Close_Button, 20, true);
		if (click(Close_Button)) {
			CommonUtils.manualWait(3);
			return true;
		}

		Log.error("Not able to clsoe current tab");
		return false;
	}

	/**
	 * To click Main menu label
	 * 
	 * @return
	 * @throws Exception
	 */
	public void clickMainMenuLable() throws Exception {
		switchtoDefaultFrame();
		try {
			if (!isElementDisplayed(MainMenu_Expanded_area)) {
				CommonUtils.manualWait(5);
				click(MainMenu_Label);
				waitForElement(MainMenu_Expanded_area, 2, true);
			}
		} catch (Exception ex) {
			Log.warn("Again trying to click on Menu!!");
			click(MainMenu_Label);
			waitForElement(MainMenu_Expanded_area, 2, true);
		}
	}

	public boolean SelectMenu(String MenuName) throws Exception {

		clickMainMenuLable();

		switch (MenuName.toUpperCase()) {
		case "MY DASHBOARD":
			click(MainMenu_Dashboard_Label);
			break;
		case "TASKS":
			click(MainMenu_Tasks_Label);
			break;
		case "CONTACTS":
		case "CONTACT":
			click(MainMenu_Contacts_Label);
			break;
		case "LEADS":
		case "LEAD":
			click(MainMenu_Leads_Label);
			break;
		case "CANDIDATES":
		case "CANDIDATE":
		case "CANDIDAT":
		case "CANDIDATS":
		case "EMPLOYEES":
		case "EMPLOYEE":
			if (Global.applicationEnvironment.equalsIgnoreCase("ca fpl"))
				click(MainMenu_Candidate_Label);
			else
				click(MainMenu_Employee_Label);
			break;
		case "LINKS":
		case "LINK":
			click(MainMenu_Links_Label);
			break;
		case "SUBMISSIONS":
		case "SUBMISSION":
			click(MainMenu_Submissions_Label);
			break;
		case "CLIENTS":
		case "CLIENT":
			click(MainMenu_Clients_Label);
			break;
		case "OPPORTUNITIES":
		case "OPPORTUNITIE":
			click(MainMenu_Opportunities_Label);
			break;
		case "JOBS":
		case "JOB":
		case "ORDERS":
		case "ORDER":
			click(MainMenu_JobOrder_Label);
			break;
		case "PLACEMENTS":
		case "PLACEMENT":
		case "ASSIGNMENTS":
		case "ASSIGNMENT":
			click(MainMenu_Placements_Label);
			break;
		case "BACK OFFICE":
			click(MainMenu_BalckOffice_Label);
			break;
		case "RESUME_WIZARD":
			click(MainMenu_ResumeWizard_Label);
			break;
		case "COMPANIES":
		case "COMPANY":
			click(MainMenu_Companies_Label);
			break;
		case "SHORTLISTS":
		case "SHORTLIST":
			click(MainMenu_Shortlists_Label);
			break;
		case "CUSTOMERS":
		case "CUSTOMER":
			click(MainMenu_Customers_Label);
			break;
		case "CALENDAR":
			click(MainMenu_Calendar_Label);
			break;
		default:
			throw new Exception("Profile Name not found : " + MenuName);
		}

		Log.info("Clicked on : " + MenuName);
		CommonUtils.manualWait(5);
		return true;
	}

	public boolean selectToolsMenu(String menuName) throws Exception {

		clickMainMenuLable();

		if (!click(Tools_Label)) {
			Log.error("Not able to click Tools menu name");
			return false;
		}
		CommonUtils.manualWait(2);
		return selectLowerSubMenu(menuName);
	}

	public boolean selectMarketPlaceMenu(String menuName) throws Exception {

		clickMainMenuLable();

		if (!click(marketPlace_Label)) {
			Log.error("Not able to click Market Place menu name");
			return false;
		}
		CommonUtils.manualWait(2);
		return selectLowerSubMenu(menuName);
	}

	/**
	 * Select sub Menus of Tools Menu
	 * 
	 * @param subMenu
	 * @return
	 * @throws Exception
	 */
	public boolean selectLowerSubMenu(String subMenu) throws Exception {

		for (WebElement element : lowerSubMenu_List) {
			if (isElementDisplayed(element)) {
				String elementText = getText(element);
				if ((null != subMenu) && (elementText.contains(subMenu))) {
					if (!click(element)) {
						Log.error("Not able to click Lower Sub menu item : " + subMenu);
						return false;
					}

					CommonUtils.manualWait(3);
					return true;
				}
			}
		}

		Log.error("Element not found: " + subMenu);
		return false;
	}

	@Override
	protected void isLoaded() {
		try {
			switchtoDefaultFrame();
			waitForPageLoad();
			Log.info("Checking if Home Page is loaded");
			waitForElement(MainMenu_Label, 40, true);
			if ((driver.getTitle().contains("Bullhorn")) && (MainMenu_Label.isDisplayed())) {
				PageLoadResult = true;
				CommonUtils.manualWait(3);
				clickCloseAllButton();
				CommonUtils.manualWait(2);
			} else
				PageLoadResult = false;

			try {
				// change the timeout to 2 seconds
				driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
				driver.switchTo().activeElement();
				if (driver.findElement(By.cssSelector("#welcome_to_bullhorn_dialog")).isDisplayed()) {
					click(driver.findElement(By.cssSelector(".Button.gotit")));
				}
				// change the timeout back to 20 seconds
				driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
			} catch (Exception ex) {
				// On Error change the timeout back to 20 seconds
				driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			}

			Log.info("Home Page Load Results : " + PageLoadResult);

		} catch (Exception ex) {
			Log.error("Error occurred in Home_Page Isloaded function : " + ex.getMessage() + ex.getCause());
			PageLoadResult = false;
		}
	}
}