package com.myapp.base;

import org.openqa.selenium.WebDriver;

import com.myapp.reporter.SAFReporter;

public class BaseWorkflow extends BasePage {

	public SAFReporter cReporter;

	public BaseWorkflow(WebDriver driver) {
		super(driver);
		cReporter = BaseSeleniumTest.getSAFReporter();
	}

	@Override
	protected void load() {
		// Not required
	}

	@Override
	protected void isLoaded() throws Error {
		// Not required
	}

}
