package com.myapp.cucumber;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.myapp.base.BaseSeleniumTest;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;

public class BaseSteps {

	public WebDriver driver;
	public SAFReporter cReporter;

	public BaseSteps() {
		driver = BaseSeleniumTest.getDriver();
		cReporter = BaseSeleniumTest.getSAFReporter();
	}

	public void setScenarioContext(String key, Object value) {

		HashMap<String, Object> scenarioContext = BaseSeleniumTest.getScenarioContext();
		if (null == scenarioContext)
			scenarioContext = new HashMap<String, Object>();

		scenarioContext.put(key, value);
		Log.debug("Setting scenario context [Key : " + key + "][Value : " + value + "]");
		BaseSeleniumTest.setScenarioContext(scenarioContext);
	}

	public Object getScenarioContext(String key) throws Exception {

		HashMap<String, Object> scenarioContext = BaseSeleniumTest.getScenarioContext();
		if (null == scenarioContext)
			throw new Exception("Scenario context not found. Please set the value before fetching!");

		if (scenarioContext.containsKey(key)) {
			return scenarioContext.get(key);
		}

		throw new Exception(
				"Key '" + key + "' does not exists in Scenario context. May be you forgot to set it first!");
	}

	public boolean isScenarioContextExists(String key) throws Exception {

		HashMap<String, Object> scenarioContext = BaseSeleniumTest.getScenarioContext();
		if (null == scenarioContext)
			throw new Exception("Scenario context not found. Please set the value before fetching!");

		return scenarioContext.containsKey(key);
	}

	public void setFeatureContext(String key, Object value) {

		HashMap<String, Object> featureContext = BaseSeleniumTest.getFeatureContext();
		if (null == featureContext)
			featureContext = new HashMap<String, Object>();

		featureContext.put(key, value);

		Log.debug("Setting feature context [Key : " + key + "][Value : " + value + "]");
		BaseSeleniumTest.setFeatureContext(featureContext);
	}

	public Object getFeatureContext(String key) throws Exception {

		HashMap<String, Object> featureContext = BaseSeleniumTest.getFeatureContext();
		if (null == featureContext)
			throw new Exception("Feature context not found. Please set the value before fetching!");

		if (featureContext.containsKey(key)) {
			return featureContext.get(key);
		}

		throw new Exception("Key '" + key + "' does not exists in Feature context. May be you forgot to set it first!");
	}

	public boolean isFeatureContextExists(String key) throws Exception {

		HashMap<String, Object> featureContext = BaseSeleniumTest.getFeatureContext();
		if (null == featureContext)
			throw new Exception("Feature context not found. Please set the value before fetching!");

		return featureContext.containsKey(key);
	}

	public void writeFileAndSetContext(Map<String, String> dataMap, String writeFilePath) throws Exception {

		if (null == dataMap || dataMap.isEmpty()) {
			throw new Exception("No data to write. Data Map either null or empty!");
		}

		for (Map.Entry<String, String> entry : dataMap.entrySet()) {
			setScenarioContext(entry.getKey(), entry.getValue());
		}

		if (null != writeFilePath) {
			cReporter.info("Write file path : " + writeFilePath);
			CommonUtils.writeMapToTextFile(dataMap, writeFilePath);
		}
	}

	public void setContext(Map<String, String> dataMap) throws Exception {

		if (null == dataMap || dataMap.isEmpty()) {
			throw new Exception("No data to write. Data Map either null or empty!");
		}

		for (Map.Entry<String, String> entry : dataMap.entrySet()) {
			setScenarioContext(entry.getKey(), entry.getValue());
		}
	}
}
