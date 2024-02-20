package com.myapp.base;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;
import org.testng.ITestContext;
import org.testng.ITestNGMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Protocol;
import com.myapp.constants.Global;
import com.myapp.constants.Grid;
import com.myapp.exceptions.DataSheetException;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;

/**
 * @author TCS
 * 
 */
public abstract class BaseAPITest {

	public static ResourceBundle globalProperties;
	public static ResourceBundle gridProperties;

	// variables for ExtentReport
	public static ExtentReports extentReports;
	public static ExtentSparkReporter sparkReporter;

	private static ThreadLocal<SAFReporter> threadSAFReporter = new ThreadLocal<SAFReporter>();

	public static SAFReporter getSAFReporter() {
		return threadSAFReporter.get();
	}

	public static void setSAFReporter(SAFReporter safReporter) {
		threadSAFReporter.set(safReporter);
	}

	@BeforeSuite(alwaysRun = true)
	public void beforeSuiteAPI(ITestContext context) throws Exception {

		Log.info("In Before suite - API Test");

		Log.info("Loding global properties");
		loadGlobalProperties();

		Log.info("Loding grid properties");
		loadGridProperties();

		Log.info("Initialize extent reporter");
		initializeExtentReporter();

		if (Global.isDebugMode) {
			Log.info("Removing functionality for Retrying failed tests");
			for (ITestNGMethod testNGMethod : context.getAllTestMethods()) {
				testNGMethod.setRetryAnalyzerClass(null);
			}
		}
	}

	/**
	 * This function initiate a web driver client
	 * 
	 * @throws Exception
	 */
	@BeforeMethod(alwaysRun = true)
	public void beforeMethod(ITestContext context, Method method) throws Exception {

		Log.info("In Before Method - API Test");

		Log.info("Initializing extent reports...");
		SAFReporter safReporter = new SAFReporter(extentReports);
		threadSAFReporter.set(safReporter);
	}

	@AfterSuite(alwaysRun = true)
	public void afterTestAPI() throws IOException {

		Log.info("In After Test - API Test");
		extentReports.flush();

		Log.info("Copying Extent Spark report to match our older Extent HTML report file");
		String sparkFilePath = System.getProperty("output.directory") + File.separator + "SparkReport" + File.separator
				+ "index.html";
		String oldExtentFilePath = System.getProperty("output.directory") + "ExtentReport.html";
		File sourceFile = new File(sparkFilePath);
		File destinationFile = new File(oldExtentFilePath);

		if (sourceFile.exists()) {
			FileUtils.copyFile(sourceFile, destinationFile);
		} else {
			Log.warn("Extent Spark file not found at path : " + sparkFilePath);
		}

		Log.info("Deleting empty downlaod folder");
		File downloadDir = new File(Global.DownloadFolderPath);
		if (downloadDir.exists() && downloadDir.isDirectory()) {
			String[] filesDirList = downloadDir.list();
			if (filesDirList.length == 0)
				FileUtils.deleteDirectory(downloadDir);
		}
	}

	/**
	 * This function reads Global properties
	 * 
	 * @throws Exception
	 * 
	 * @throws DataSheetException
	 */
	protected void loadGlobalProperties() {

		if (null == globalProperties) {

			Log.debug("Loading Global properties");
			globalProperties = ResourceBundle.getBundle("global");

			try {
				Global.WorkspaceFolderPath = System.getProperty("workspace.directory");
				Log.debug("Workspace dir : " + Global.WorkspaceFolderPath);
			} catch (Exception e) {
				Log.error(e);
			}

			Global.NetworkFolderLocation = globalProperties.getString("networkFolderLocation");
			Log.debug("Network Folder Location : " + Global.NetworkFolderLocation);

			Global.browserName = System.getProperty("browserName");
			if (null == Global.browserName || Global.browserName.isEmpty()) {
				Global.browserName = globalProperties.getString("browserName");
			}
			Log.debug("Browser set as : " + Global.browserName);

			Global.timeOutInSec = Integer.parseInt(globalProperties.getString("time_out"));

			if (globalProperties.getString("isTakeEveryStepScreenshot").equals("true"))
				Global.isTakeEveryStepScreenshot = true;

			Global.executionEnvironment = System.getProperty("ExecutionEnvironment");
			if (null == Global.executionEnvironment || Global.executionEnvironment.isEmpty()) {
				Global.executionEnvironment = globalProperties.getString("ExecutionEnvironment");
			}
			Log.debug("Execution Environment set as : " + Global.executionEnvironment);

			Global.applicationEnvironment = System.getProperty("ApplicationEnvironment");
			if (null == Global.applicationEnvironment || Global.applicationEnvironment.isEmpty()) {
				Global.applicationEnvironment = globalProperties.getString("ApplicationEnvironment");
			}
			Log.debug("Application Environment set as : " + Global.applicationEnvironment);

			String isUseRestAPI = System.getProperty("isUseRestAPI");
			if (null == isUseRestAPI || isUseRestAPI.isEmpty()) {
				isUseRestAPI = globalProperties.getString("isUseRestAPI");
			}
			if (isUseRestAPI.equalsIgnoreCase("true"))
				Global.isUseRestAPI = true;
			else
				Global.isUseRestAPI = false;
			Log.debug("Use RestAPI ? : " + Global.isUseRestAPI);

			String isCustomBPString = System.getProperty("isCustomBrowserProfile");
			if (null == isCustomBPString || isCustomBPString.isEmpty()) {
				isCustomBPString = globalProperties.getString("isCustomBrowserProfile");
			}

			String isGridExecution = System.getProperty("isGridExecution");
			if (null == isGridExecution || isGridExecution.isEmpty()) {
				isGridExecution = globalProperties.getString("webdriver_remote");
			}
			Global.isRemoteWebDriver = false;
			if (null != isGridExecution && !isGridExecution.isEmpty()) {
				if (isGridExecution.equalsIgnoreCase("true")) {
					Log.debug("Setting Remote driver Mode to true.");
					Global.isRemoteWebDriver = true;
				}
			}

			if (!Global.isRemoteWebDriver && globalProperties.getString("isDebugMode").equals("true")) {
				Log.debug("Setting Debug Mode to true.");
				Global.isDebugMode = true;
			}

			Global.isCustomBrowserProfile = false;
			if (null != isCustomBPString && !isCustomBPString.isEmpty()) {
				if (isCustomBPString.equalsIgnoreCase("true")) {
					Global.isCustomBrowserProfile = true;
					if (Global.isRemoteWebDriver)
						Global.customBrowserProfilePath = globalProperties
								.getString("customBrowserProfilePath_LinuxContainer");
					else
						Global.customBrowserProfilePath = globalProperties
								.getString("customBrowserProfilePath_Windows");
				}
			}
			Log.info("Custom Browser Profiler Flag is set to::" + Global.isCustomBrowserProfile);

			try {
				if (Global.isRemoteWebDriver) {
					Global.DownloadFolderPath = "/home/seluser/Downloads/"
							+ CommonUtils.getDate(0, "dd_MM_yyyy_HH_mm_ss");
				} else {
					Global.DownloadFolderPath = System.getProperty("user.home") + "\\Desktop\\Downloads\\"
							+ CommonUtils.getDate(0, "dd_MM_yyyy_HH_mm_ss");
				}

				CommonUtils.createFolderStructure(Global.DownloadFolderPath);
				Log.debug("Download folder path : " + Global.DownloadFolderPath);
			} catch (Exception e) {
				Log.error("Not able to create download folder path : ", e);
			}

		} else {
			Log.debug("Global Properties are already loaded...");
		}
	}

	/**
	 * This function reads Grid properties
	 */
	protected void loadGridProperties() {

		if (null == gridProperties) {
			Log.info("Loading Grid properties");
			gridProperties = ResourceBundle.getBundle("grid");

			String hubList = gridProperties.getString("webdriver_host_List");
			String[] hubPortArray = hubList.split(",");
			Grid.seleniumHostList = Arrays.asList(hubPortArray);
		} else {
			Log.info("Grid Properties are already loaded...");
		}
	}

	public static void initializeExtentReporter() {
		if (extentReports == null) {

			String sparkFilePath = System.getProperty("output.directory") + File.separator + "SparkReport";

			Log.info("Initialiting SPARK extent reports. Path : " + sparkFilePath);
			extentReports = new ExtentReports();
			sparkReporter = new ExtentSparkReporter(sparkFilePath);

			sparkReporter.config().setDocumentTitle("Test Status Report");
			sparkReporter.config().setReportName("Automation Execution Report");
			sparkReporter.config().setProtocol(Protocol.HTTPS);
			sparkReporter.config().setJs("js-string");
			sparkReporter.config().setEncoding("utf-8");
			sparkReporter.config().setTimelineEnabled(true);
			sparkReporter.config().setCss("css-string");

			extentReports.attachReporter(sparkReporter);
			Log.info("Extent reports initialized successfully");
		} else {
			Log.info("Extent is already initialized");
		}
	}
}