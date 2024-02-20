package com.myapp.glue;

import com.myapp.cucumber.BaseSteps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class Steps extends BaseSteps {

	@And("^Verify that alert message is (.*) as (.*) in (.*) page in Bullhorn$")
	public void verifyAlertMessage(String displayedOrNot, String alertMessageExp, String pageName) throws Exception {

		boolean isAlertDisplayed = false;
		if (displayedOrNot.equalsIgnoreCase("displayed"))
			isAlertDisplayed = true;

		String alertMessageFound = null;

		if (isAlertDisplayed) {
			if (alertMessageFound.contains(alertMessageExp)) {
				cReporter.pass("Alert message displayed correctly - Passed");
			} else {
				cReporter.fail("Alert message is not correct - Failed. Found : " + alertMessageFound + ", Expected : "
						+ alertMessageExp, true);
			}
		}
	}

	@When("^User '(.*)' Order of type '(.*)' and status '(.*)'$")
	public void jobOrderCopy(String copyRequired, String orderType, String updatedStatus) throws Exception {

		setScenarioContext("CopyRequired", copyRequired);
		if (copyRequired.equalsIgnoreCase("copy")) {
		} else {
			setScenarioContext("IsScenarioPassed", true);
		}
	}
}
