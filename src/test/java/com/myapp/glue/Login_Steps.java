package com.myapp.glue;

import com.myapp.cucumber.BaseSteps;
import com.myapp.libraries.CommonUtils;
import com.myapp.pageobjects.AppName.Home_Page;
import com.myapp.reporter.Log;
import com.myapp.workflows.AppName.Login;

import io.cucumber.java.en.Given;

public class Login_Steps extends BaseSteps {

	@Given("^A '([^']*)' user is logged into Bullhorn$")
	public void loginToBullhorn(String userType) throws Exception {

		loginToBullhornWithDepartmentName(userType, null, "Any");
	}

	@Given("^A '([^']*)' user (of department|with name) '([^']*)' is logged into Bullhorn$")
	public void loginToBullhornWithDepartmentName(String userType, String dummy, String department) throws Exception {

		userType = userType.toLowerCase();

		Login OLPage = new Login(driver);
		Home_Page OHPage = null;

		switch (userType) {
		case "standard":
			OHPage = OLPage.LoginToBullhornWithStandardUser(department);
			break;
		case "admin":
			OHPage = OLPage.LoginToBullhornWithAdminUser(department);
			break;
		case "super admin":
			OHPage = OLPage.LoginToBullhornWithSuperAdmin(department);
			break;
		case "sdc admin user":
		case "sdc manager user":
			OHPage = OLPage.LoginToBullhorn("Angie.Castillo.gs.ado.qa", "Adecco2020!");
			break;
		case "sdc standard user":
			OHPage = OLPage.LoginToBullhorn("Jenifer.Robinson.gs.ado.qa", "Adecco2020!");
			break;
		case "corinne perkins":
			OHPage = OLPage.LoginToBullhorn("Corinne.Perkins.gs.ado.qa", "Adecco2020!");
			break;
		default:
			throw new Exception("Invalid user type passed for login : " + userType);
		}

		if (!OHPage.PageLoadResult) {
			cReporter.fail("Cannot find home page for bullhorn application - Failed", true);
		}
		cReporter.pass("Successfully Logged in to Bullhorn - Passed");
	}

	@Given("^A '([^']*)' user (of department|with name) '([^']*)' is logged into Bullhorn and switches to '([^']*)'$")
	public void loginToBullhornWithDepartmentSwitchInterface(String userType, String dummy, String department,
			String switichToView) throws Exception {

		loginToBullhornWithDepartmentName(userType, null, department);

		Home_Page OHPage = new Home_Page(driver);

		if (!switichToView.equalsIgnoreCase("NA")) {
			if (!OHPage.changeInterfaceValue(switichToView)) {
				Log.error("Not able to switch to Interface:-" + switichToView);
				cReporter.fail("Not able to switch to Interface:-" + switichToView, true);
			} else {
				CommonUtils.manualWait(5);
				cReporter.pass("Able to switch to Interface:-" + switichToView);

			}
		}

	}

	@Given("^A '([^']*)' user is logged into Bullhorn and switches to '([^']*)'$")
	public void loginToBullhornSwitchInterface(String userType, String switichToView) throws Exception {

		loginToBullhornWithDepartmentName(userType, null, "Any");

		Home_Page OHPage = new Home_Page(driver);

		if (!switichToView.equalsIgnoreCase("NA")) {
			if (!OHPage.changeInterfaceValue(switichToView)) {
				Log.error("Not able to switch to Interface:-" + switichToView);
				cReporter.fail("Not able to switch to Interface:-" + switichToView, true);
			} else {
				CommonUtils.manualWait(5);
				cReporter.pass("Able to switch to Interface:-" + switichToView);

			}
		}
	}

	@Given("^User logs out from Bullhorn$")
	public void logoutFromBullhorn() throws Exception {
		Home_Page OHPage = new Home_Page(driver);
		OHPage.logoutFromApplication();
	}

	@Given("^User logs out and logs in with '([^']*)' user of department '([^']*)'$")
	public void logoutAndLoginToBullhornWithDepartment(String userType, String department) throws Exception {

		logoutFromBullhorn();

		loginToBullhornWithDepartmentName(userType, null, department);
	}

	@Given("^User logs out and logs in with '([^']*)' user$")
	public void logoutAndLoginToBullhorn(String userType) throws Exception {

		logoutAndLoginToBullhornWithDepartment(userType, "Any");
	}

	@Given("^User logs out and logs in with '([^']*)' user and switches to '([^']*)'$")
	public void logoutAndLoginToBullhornSwitchInterface(String userType, String switichToView) throws Exception {

		logoutFromBullhorn();

		loginToBullhornSwitchInterface(userType, switichToView);
	}
}
