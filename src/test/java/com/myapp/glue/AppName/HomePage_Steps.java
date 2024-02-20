package com.myapp.glue.AppName;

import org.testng.Assert;

import com.myapp.cucumber.BaseSteps;
import com.myapp.libraries.CommonUtils;
import com.myapp.pageobjects.AppName.Home_Page;

import io.cucumber.java.en.When;

public class HomePage_Steps extends BaseSteps {

	@When("^User openes employee of status '([^']*)'$")
	public void searchAndOpenEmployeeWithStatus(String statusType) throws Exception {

		Home_Page OHPage = new Home_Page(driver);
		OHPage.get();
		if (!OHPage.PageLoadResult) {
			cReporter.fail("Cannot find home page for bullhorn application - Failed");
			Assert.fail("Cannot Find Home Page for Bullhorn Application - Failed");
		}
		cReporter.pass("Successfully Logged in to Bullhorn - Passed");

		OHPage.clickCloseAllButton();
		CommonUtils.manualWait(1);
		OHPage.SelectMenu("Employees");
	}
}
