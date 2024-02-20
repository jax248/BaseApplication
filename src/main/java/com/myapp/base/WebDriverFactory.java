
package com.myapp.base;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.myapp.constants.Global;
import com.myapp.reporter.Log;

/**
 * @author TCS
 * 
 */
public class WebDriverFactory {

	private static ChromeDriverService chromeDriverService;

	/**
	 * This function initialize a WebDriver object using on the Browser type and
	 * remoteServerUrl
	 * 
	 * @param browserType
	 * @param remoteServerUrl
	 * @return RemoteWebdriver
	 * @throws Exception
	 */
	public static synchronized WebDriver getWebdriver(String browserType, URL remoteServerUrl) throws Exception {

		Log.info("Browser type is:" + browserType);
		WebDriver webdriver = null;
		DesiredCapabilities driverCapability = null;

		String seleniumDriverBasePath = BaseSeleniumTest.globalProperties.getString("webdriver_path");

		switch (browserType.toLowerCase()) {
		case "internetexplorer":
		case "ie":

			Log.info("Initializing IE driver");

			driverCapability = DesiredCapabilities.internetExplorer();
			driverCapability.setCapability("browserName", "internet explorer");
			driverCapability.setCapability("acceptSslCerts", "true");
			driverCapability.setCapability("javascriptEnabled", "true");
			driverCapability.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS,
					true);
			driverCapability.setCapability("InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION", true);

			if (null != remoteServerUrl) {
				Log.info("Starting remote web driver for IE");
				webdriver = new RemoteWebDriver(remoteServerUrl, driverCapability);
			} else {
				System.setProperty("webdriver.ie.driver",
						seleniumDriverBasePath + File.separator + "IEDriverServer.exe");

				InternetExplorerOptions options = new InternetExplorerOptions(driverCapability);
				webdriver = new InternetExplorerDriver(options);
			}
			break;
		case "firefox":

			Log.info("Initializing Firefox driver");

			FirefoxOptions fOptions = new FirefoxOptions();
			fOptions.addArguments("disable-infobars");
			fOptions.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);

			if (null != remoteServerUrl) {
				Log.info("Starting remote web driver for Firefox");
				webdriver = new RemoteWebDriver(remoteServerUrl, fOptions);
			} else {
				System.setProperty("webdriver.gecko.driver",
						seleniumDriverBasePath + File.separator + "geckodriver.exe");

				webdriver = new FirefoxDriver(fOptions);
			}
			break;
		case "chrome":
		case "headlesschrome":
		case "headless chrome":

			Log.info("Initializing " + browserType + " driver");

			ChromeOptions cOptions = new ChromeOptions();
			cOptions.addArguments("--no-sandbox");
			cOptions.addArguments("--disable-dev-shm-usage");
			cOptions.addArguments("--disable-extensions");
			cOptions.addArguments("--disable-notifications");
			cOptions.addArguments("--enable-automation");
			cOptions.addArguments("--disable-save-password-bubble");
			cOptions.addArguments("--allow-insecure-localhost");
			cOptions.addArguments("--ignore-certificate-errors");

			if (!Global.isRemoteWebDriver) {
				cOptions.addArguments("--disable-gpu");
			}

			cOptions.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			cOptions.setCapability(CapabilityType.SUPPORTS_JAVASCRIPT, true);

			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.default_content_settings.popups", 0);

			if (!Global.isRemoteWebDriver && browserType.equalsIgnoreCase("headlesschrome")) {
				// browserType = "Headless Chrome";
				cOptions.addArguments("--headless");
				cOptions.addArguments("--window-size=1382,754");
			}

			if (Global.isCustomBrowserProfile) {
				Log.debug("Starting custom Chrome at path : " + Global.customBrowserProfilePath);
				cOptions.addArguments("user-data-dir=" + Global.customBrowserProfilePath);
			}

			prefs.put("download.prompt_for_download", false);
			prefs.put("download.download_restrictions", 0);
			prefs.put("download.directory_upgrade", true);
			prefs.put("download.safebrowsing.enabled", false);
			prefs.put("download.safebrowsing.disable_download_protection", true);
			prefs.put("download.default_directory", Global.DownloadFolderPath);

			cOptions.setExperimentalOption("prefs", prefs);

			if (null != remoteServerUrl) {

				Log.info("Starting remote web driver for Chrome");
				webdriver = new RemoteWebDriver(remoteServerUrl, cOptions);
			} else {

				System.setProperty("webdriver.chrome.driver",
						seleniumDriverBasePath + File.separator + "chromedriver.exe");

				webdriver = new ChromeDriver(chromeDriverService, cOptions);
			}
			break;
		case "edge":
			Log.info("Initializing Edge driver");

			EdgeOptions eOptions = new EdgeOptions();
			eOptions.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);

			if (null != remoteServerUrl) {
				Log.info("Starting remote web driver for Edge");
				webdriver = new RemoteWebDriver(remoteServerUrl, eOptions);
			} else {

				System.setProperty("webdriver.edge.driver", seleniumDriverBasePath + File.separator + "EdgeDriver.exe");

				webdriver = new EdgeDriver(eOptions);
			}
			break;
		default:
			throw new Exception("Unable to instantiate new webDriver. Unrecognised browser identifier. " + browserType);
		}

		Log.info("Maximizing browser window");
		webdriver.manage().window().maximize();

		Log.info("Fetching Execution environment details");
		Capabilities cap = ((RemoteWebDriver) webdriver).getCapabilities();
		Global.operatingSystem = cap.getPlatform().toString();
		String webDriverVersion = "NA";

		switch (browserType.toLowerCase()) {
		case "internetexplorer":
		case "ie":
			break;
		case "firefox":
			break;
		case "chrome":
		case "headlesschrome":
		case "headless chrome":
			@SuppressWarnings("unchecked")
			Map<String, String> chromeMap = (Map<String, String>) cap.getCapability("chrome");
			webDriverVersion = chromeMap.get("chromedriverVersion");
			webDriverVersion = webDriverVersion.split("\\s+")[0];
			break;
		case "edge":
			break;
		default:
			throw new Exception("Unable to get web driver version from new webDriver. Unrecognised browser identifier. "
					+ browserType);
		}

		Global.webDriverVersion = webDriverVersion;
		Global.browserVersion = cap.getVersion().toString();
		Global.browserDim = webdriver.manage().window().getSize().toString();

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		double screenH = screenSize.getHeight();
		double screenW = screenSize.getWidth();
		Global.screenDim = "(" + screenW + "," + screenH + ")";

		Log.info("\n******** Execution Environment Info ********" + "\nOS Name : " + Global.operatingSystem
				+ "\nScreen Resolution : " + Global.screenDim + "\nWebDriver Version : " + Global.webDriverVersion
				+ "\nBrowser Name : " + browserType + "\nBrowser Version : " + Global.browserVersion
				+ "\nBrowser dimensions : " + Global.browserDim + "\n******************************************");

		return webdriver;
	}

	public static void startChromeService() throws Exception {

		if (null == chromeDriverService) {
			Log.info("Initializing chrome driver service");
			String chromeDriverPath = BaseSeleniumTest.globalProperties.getString("webdriver_path") + File.separator
					+ "chromedriver.exe";
			Log.info("Chrome driver path : " + chromeDriverPath);
			chromeDriverService = new ChromeDriverService.Builder().usingDriverExecutable(new File(chromeDriverPath))
					.usingAnyFreePort().build();
		}

		Log.info("Starting chrome driver service");
		if (!chromeDriverService.isRunning()) {
			chromeDriverService.start();
			Log.info("Chrome driver service started");
		} else {
			Log.info("Chrome driver service already started");
		}
	}

	public static void stopChromeService() throws IOException {

		if (!Global.isDebugMode && null != chromeDriverService && chromeDriverService.isRunning()) {
			Log.info("Stopping chrome driver service");
			chromeDriverService.stop();
		}
	}
}
