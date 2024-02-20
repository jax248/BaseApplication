package com.myapp.cucumber;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.myapp.base.BaseSeleniumTest;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.Pickle;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;

/**
 * Cucumber TestNG runner which execute each scenario and examples as different
 * test case and automatically picks test case name with the combination of
 * Feature name, Scenario name and example values.
 */
@CucumberOptions(strict = true, plugin = { "pretty", "html:cucumber-reports", "json:cucumber-reports/cucumber.json",
		"junit:cucumber-reports/cucumber.xml" }, glue = { "com.adecco.glue", "com.adecco.cucumber" })
public class CucumberRunner extends BaseSeleniumTest {

	private TestNGCucumberRunner testNGCucumberRunner;

	@Parameters({ "feature.file.name", "tag.name.include", "tag.name.exclude" })
	@BeforeSuite(alwaysRun = true)
	public void setUpTest(String featureFileName, @Optional String tagNameInclude, @Optional String tagNameExclude)
			throws Exception {

		Log.debug("Before Suite - CR");

		List<String> tagsList = new ArrayList<>();
		if (null != tagNameInclude) {
			String[] splittedString = tagNameInclude.split(",");
			for (String str : splittedString) {
				tagsList.add("@" + str.trim());
			}
		}

		if (null != tagNameExclude) {
			String[] splittedString = tagNameExclude.split(",");
			for (String str : splittedString) {
				tagsList.add("not @" + str.trim());
			}
		}

		String featureFilePath = CommonUtils.getCanonicalPath("features/" + featureFileName);
		Class<?> testClass = this.getClass();

		if (null != tagsList && !tagsList.isEmpty()) {
			Log.info("Adding tags annotation : " + tagsList.toArray());
			String[] tagsArray = new String[tagsList.size()];
			for (int i = 0; i < tagsList.size(); i++) {
				String str = tagsList.get(i);
				tagsArray[i] = str;
			}
			changeCucumberAnnotation(testClass, "tags", tagsArray);
		}

		Log.info("Adding features annotation : " + featureFilePath);
		changeCucumberAnnotation(testClass, "features", new String[] { featureFilePath });

		testNGCucumberRunner = new TestNGCucumberRunner(testClass);
	}

	@Test(groups = "NA", dataProvider = "get_cucmber_scenarios")
	public void executeCucumberTests(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) throws Throwable {

		Pickle pickle = pickleWrapper.getPickle();
		String testCaseName = pickle.getName();
		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(testCaseName);

		testNGCucumberRunner.runScenario(pickle);
	}

	@DataProvider(name = "get_cucmber_scenarios", parallel = true)
	public Object[][] getCucumberScenarios() {

		return testNGCucumberRunner.provideScenarios();
	}

	@AfterSuite(alwaysRun = true)
	public void afterMethod() {
		Log.debug("After Suite - CR");
		testNGCucumberRunner.finish();
	}

	private static void changeCucumberAnnotation(Class<?> clazz, String key, Object newValue)
			throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {

		/*
		 * get the CucumberOptions annotation
		 */
		Annotation options = clazz.getAnnotation(CucumberOptions.class);
		/*
		 * setup handler so we can update Annotation using reflection. Basically creates
		 * a proxy for the Cucumber Options class
		 */
		InvocationHandler proxyHandler = Proxy.getInvocationHandler(options);

		/* the annotaton key/values are stored in the memberValues field */
		Field f = proxyHandler.getClass().getDeclaredField("memberValues");

		/* suppress any access issues when looking at f */
		f.setAccessible(true);

		/* get the key-value map for the proxy */
		@SuppressWarnings("unchecked")
		Map<String, Object> memberValues = (Map<String, Object>) f.get(proxyHandler);

		/* remove the key entry...don't worry, we'll add it back */
		memberValues.remove(key);

		/* add the new key-value pair. The annotation is now updated */
		memberValues.put(key, newValue);
	}
}