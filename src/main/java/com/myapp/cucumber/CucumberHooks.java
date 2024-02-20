package com.myapp.cucumber;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.myapp.base.BaseSeleniumTest;
import com.myapp.reporter.Log;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CucumberHooks {

	@Before
	public void beforeSteps() {
		Log.debug("Cucumber Hooks - Before");
	}

	@After
	public void afterSteps(Scenario scenario) {
		Log.debug("Cucumber Hooks - After");
		if (scenario.isFailed()) {
			final byte[] screenshot = ((TakesScreenshot) BaseSeleniumTest.getDriver())
					.getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", "Failed Screenshot");
		}
	}
}
