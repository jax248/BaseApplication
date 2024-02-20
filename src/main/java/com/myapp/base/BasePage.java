package com.myapp.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.InvalidCookieDomainException;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.UnsupportedCommandException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.remote.UnreachableBrowserException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.LoadableComponent;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public abstract class BasePage extends LoadableComponent<BasePage> {

	protected enum BY_TYPE {
		BY_XPATH, BY_LINKTEXT, BY_ID, BY_CLASSNAME, BY_NAME, BY_CSSSELECTOR, BY_PARTIALLINKTEXT, BY_TAGNAME
	};

	// Enum defining Click type for the mouse operations
	public enum ClickType {
		LEFT, RIGHT, DOUBLE
	};

	public WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = driver;
	}

	public WebDriver getDriver() {
		return driver;
	}

	protected By getLocator(String locator, BY_TYPE type) {

		switch (type) {
		case BY_XPATH:
			return By.xpath(locator);
		case BY_LINKTEXT:
			return By.linkText(locator);
		case BY_ID:
			return By.id(locator);
		case BY_CSSSELECTOR:
			return By.cssSelector(locator);
		case BY_CLASSNAME:
			return By.className(locator);
		case BY_NAME:
			return By.name(locator);
		case BY_PARTIALLINKTEXT:
			return By.partialLinkText(locator);
		case BY_TAGNAME:
			return By.tagName(locator);

		}
		throw new IllegalArgumentException("Invalid By Type, Please provide correct locator type");

	}

	/**
	 * This function is to navigate the browser to a URL
	 * 
	 * @param URL - URL to which browser has to be navigated
	 */
	public void navigateToURL(String URL) {
		try {
			driver.navigate().to(URL);
		} catch (UnreachableBrowserException e) {
			Log.error("Unable to launch the URL: " + URL);
			throw new UnreachableBrowserException("Unable to launch the URL: " + URL);
		}
	}

	/**
	 * Click on passed element, after checking certain conditions.
	 * 
	 * @param element
	 */
	public boolean clickByJS(WebElement element) {

		String elementDetails = element.toString();
		waitForElement(element, Global.timeOutInSec, true);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				if (!isReadOnly(element)) {
					JavascriptExecutor executor = (JavascriptExecutor) driver;
					executor.executeScript("arguments[0].click();", element);
					Log.info("Clicked on Element : " + elementDetails);
					return true;
				} else {
					Log.error("Element is Read Only : " + elementDetails);
				}
			} else {
				Log.error("Element not Enabled : " + elementDetails);
			}
		} else {
			Log.error("Element not Displyed : " + elementDetails);
		}
		return false;
	}

	/**
	 * Click on passed element, without checking any conditions.
	 * 
	 * @param element
	 */
	public boolean clickByJSWithoutCheck(WebElement element) {

		String elementDetails = element.toString();
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", element);
		Log.info("Clicked on Element : " + elementDetails);
		return true;
	}

	/**
	 * This function returns the Current Window URL
	 * 
	 * @return String - returns the Current Window URL
	 */
	public String getCurrentURL() {
		Log.debug("The current Browser URL is returned");
		return driver.getCurrentUrl();
	}

	/**
	 * This function returns the Current Window Title
	 * 
	 * @return String - returns the Current Window Title
	 */
	public String getPageTitle() {
		Log.debug("The Current Window title is " + driver.getTitle());
		return driver.getTitle();
	}

	/**
	 * This function checks whether the Current Window URL is same as the Expected
	 * 
	 * @param expectedURL - URL expected in the Current Window
	 * @return boolean - returns true if the CurrentWindow URL matches the
	 *         expectedURL, else returns false
	 */
	public boolean isURLAsExpected(String expectedURL) {
		Log.debug("The Current URL:" + getCurrentURL() + "; Expected URL:" + expectedURL);
		return expectedURL.equals(getCurrentURL());
	}

	/**
	 * This function is to load the previous URL in the browser history.
	 * 
	 */
	public void navigateBack() {
		driver.navigate().back();
		Log.debug("The page is navigated backwards");
	}

	/**
	 * This function is to load the previous URL in the browser history.
	 * 
	 * @throws Exception
	 * 
	 */
	public void navigateBack(int noOfSecToWait) throws Exception {
		driver.navigate().back();
		Log.info("The page is navigated backwards");
		CommonUtils.manualWait(noOfSecToWait);
	}

	/**
	 * This function loads the URL which is forward in the browser's history. Does
	 * nothing if we are on the latest page viewed.
	 * 
	 */
	public void navigateForward() {
		driver.navigate().forward();
		Log.debug("The page is navigated forward");
	}

	/**
	 * This function loads the URL which is forward in the browser's history. Does
	 * nothing if we are on the latest page viewed.
	 * 
	 * @throws Exception
	 * 
	 */
	public void navigateForward(int noOfSecToWait) throws Exception {

		driver.navigate().forward();
		Log.info("The page is navigated forward");
		CommonUtils.manualWait(noOfSecToWait);
	}

	/**
	 * This function refresh the current page
	 * 
	 */
	public void refreshPage() {
		driver.navigate().refresh();
		Log.debug("The page is refreshed");
	}

	/**
	 * This function is to make the driver wait explicitly for a condition to be
	 * satisfied
	 * 
	 * @param locator - By object of the element whose
	 *                visibility/presence/clickability has to be checked
	 */
	public void addExplicitWait(By locator, String condition, int inttimeoutinseconds) {

		WebDriverWait webDriverWait = new WebDriverWait(driver, inttimeoutinseconds, 250L);
		try {
			if (condition.equalsIgnoreCase("visibility")) {
				webDriverWait.until(ExpectedConditions.visibilityOf(driver.findElement(locator)));
				Log.debug("Driver waits explicitly until the element with" + locator.toString().replace("By.", " ")
						+ " is visible");
			} else if (condition.equalsIgnoreCase("clickable")) {
				webDriverWait.until(ExpectedConditions.elementToBeClickable(driver.findElement(locator)));
				Log.debug("Driver waits explicitly until the element with" + locator.toString().replace("By.", " ")
						+ " is clickable");
			} else if (condition.equalsIgnoreCase("presence")) {
				webDriverWait.until(ExpectedConditions.presenceOfElementLocated(locator));
				Log.debug("Driver waits explicitly until the element with" + locator.toString().replace("By.", " ")
						+ " is present");
			} else
				Log.error("Condition String should be visibility or clickable or presence");
		} catch (NoSuchElementException e) {
			Log.error("The element with" + locator.toString().replace("By.", " ") + " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		} catch (UnsupportedCommandException e) {
			Log.error("The condition given to check the elemnt with" + locator.toString().replace("By.", " ")
					+ " is invalid", e.fillInStackTrace());
			throw new NoSuchElementException("The condition given to check the elemnt with"
					+ locator.toString().replace("By.", " ") + " is invalid", e.fillInStackTrace());
		}
	}

	/**
	 * This function clicks on the element which can be located by the By Object
	 * 
	 * @param locator - By object to locate the element to be clicked
	 */
	public void click(By locator) {
		try {
			driver.findElement(locator).click();
			Log.debug("The element with" + locator.toString().replace("By.", " ") + " is clicked");
		} catch (NoSuchElementException e) {
			Log.error("The element with" + locator.toString().replace("By.", " ") + " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * Click on passed element, after checking certain conditions.
	 * 
	 * @param element
	 * @return true, if clicked, false otherwise
	 */
	public boolean click(WebElement element) {

		waitForElement(element, Global.timeOutInSec, true);
		String elementInfo = element.toString();
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				if (!isReadOnly(element)) {

					if (!isVisibleInViewport(element)) {
						scrollIntoView(element);
					}

					element.click();
					Log.debug("Clicked on Element : " + elementInfo);
					return true;
				} else {
					Log.error("Element is Read Only : " + elementInfo);
				}
			} else {
				Log.error("Element not Enabled : " + elementInfo);
			}
		} else {
			Log.error("Element not Displyed : " + elementInfo);
		}
		return false;
	}

	/**
	 * This function will mouse click on the objects
	 * 
	 * @param OElement
	 * @param Button
	 * @return
	 * @throws Exception
	 */
	public boolean click(WebElement OElement, ClickType Button) throws Exception {

		Log.debug("Trying to click on Element : " + OElement);

		waitForElement(OElement, Global.timeOutInSec, true);

		if (Button == ClickType.LEFT) {
			try {
				OElement.click();
			} catch (Exception e) {

				Log.warn("Inside Left Click Exception : " + e.getMessage());
				// If error in clicking on element then Try clicking using
				// actions
				Log.debug("Trying to click using Action class");
				Actions action = new Actions(driver).click(OElement);
				action.build().perform();
			}

			Log.debug("Left Clicked on " + OElement);

		} else if (Button == ClickType.RIGHT) {
			Actions action = new Actions(driver).contextClick(OElement);
			action.build().perform();

			Log.debug("Right Clicked on " + OElement);

		} else if (Button == ClickType.DOUBLE) {
			Actions action = new Actions(driver).doubleClick(OElement);
			action.build().perform();

			Log.debug("Double Clicked on " + OElement);
		}

		return true;
	}

	/**
	 * This method will click on provided element at the offsets given as parameter.
	 * 
	 * @author nishad_a
	 * 
	 * @param OElement
	 * @param xOffset, from left of the element
	 * @param yOffset, from top of the element
	 * @return true/false
	 * @throws Exception
	 */
	public boolean click(WebElement OElement, int xOffset, int yOffset) throws Exception {

		Actions builder = new Actions(driver);
		Point point = OElement.getLocation();

		int x = point.getX();
		int y = point.getY();

		Log.debug("Current X,Y : " + x + "," + y);

		x = x + xOffset;
		y = y + yOffset;

		Log.debug("New X,Y : " + x + "," + y);

		builder.moveToElement(OElement, xOffset, yOffset).click().build().perform();

		Log.debug("Left Clicked on " + OElement);

		return true;
	}

	/**
	 * This function is to pass a text into an input field within UI
	 * 
	 * @param locator - By object to locate the input field to which text has to be
	 *                send
	 * @param value   - Text value which is to be send to the input field
	 */
	public void type(By locator, String value) {
		try {
			driver.findElement(locator).clear();
			driver.findElement(locator).sendKeys(value);
			Log.debug("String " + value + " is send to element with" + locator.toString().replace("By.", " "));
		} catch (NoSuchElementException e) {
			Log.error("The element with" + locator.toString().replace("By.", " ") + " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This function is to pass a text into an input field within UI
	 * 
	 * @param element
	 * @param strValue
	 * @param isCompare
	 * @return
	 * @throws Exception
	 */
	public boolean type(WebElement element, String strValue, boolean isCompare) throws Exception {

		if (null == strValue || strValue.isEmpty()) {
			Log.error("Trying to set NULL or Emplty value in field " + element);
			throw new Exception("Trying to set NULL or Emplty value in field " + element);
		}

		waitForElement(element, Global.timeOutInSec, false);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				if (!isReadOnly(element)) {

					element.clear();
					CommonUtils.manualWait(1);
					Log.debug("Element value cleared : " + element + ", current value : " + element.getText());

					element.sendKeys(strValue);
					Log.debug("Send keys to Element : " + element + ", value : " + strValue);

					if (isCompare) {

						String text = getText(element);
						if (null != text && text.equals(strValue)) {
							Log.debug("Entered value matched. Element : " + element + ", Found : " + text
									+ ", Expected : " + strValue);
							return true;
						} else {
							Log.error("Entered value not matched. Element : " + element + ", Found : " + text
									+ ", Expected : " + strValue);
						}
					}
					return true;
				} else {
					Log.error("Element is Read Only : " + element);
				}
			} else {
				Log.error("Element not Enabled : " + element);
			}
		} else {
			Log.error("Element not Displyed : " + element);
		}
		return false;
	}

	/**
	 * This function is to pass a text into an input field within UI
	 * 
	 * @param element
	 * @param strValue
	 * @return
	 * @throws Exception
	 */
	public boolean type(WebElement element, String strValue) throws Exception {

		if (null == strValue || strValue.isEmpty()) {
			Log.error("Trying to set NULL or Emplty value in field " + element);
			throw new Exception("Trying to set NULL or Emplty value in field " + element);
		}

		waitForElement(element, Global.timeOutInSec, false);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				if (!isReadOnly(element)) {

					String text = getText(element);

					if (null != text && !text.isEmpty()) {
						for (int i = 0; i < text.length(); i++) {
							element.sendKeys(Keys.BACK_SPACE);
							element.sendKeys(Keys.DELETE);
							CommonUtils.manualWait(1);
						}
						Log.debug("Element value cleared : " + element + ", current value : " + element.getText());
					}

					element.sendKeys(strValue);
					Log.debug("Send keys to Element : " + element + ", value : " + strValue);

					return true;
				} else {
					Log.error("Element is Read Only : " + element);
				}
			} else {
				Log.error("Element not Enabled : " + element);
			}
		} else {
			Log.error("Element not Displyed : " + element);
		}
		return false;
	}

	/**
	 * This function is to get the visible text of an element within UI
	 * 
	 * @param locator - By object to locate the element from which the text has to
	 *                be taken
	 * @return String - returns the innertext of the specified element
	 */
	public String getText(By locator) {
		String text = null;
		try {
			Log.debug("The value on the field with" + locator.toString().replace("By.", " ") + " is obtained");
			text = driver.findElement(locator).getText();
		} catch (NoSuchElementException e) {
			Log.error(
					"Unable to get the text. The element with" + locator.toString().replace("By.", " ") + " not found",
					e.fillInStackTrace());
			throw new NoSuchElementException(
					"Unable to get the text. The element with" + locator.toString().replace("By.", " ") + " not found");
		}
		return text;
	}

	/**
	 * This function is to select a dropdown option using its index
	 * 
	 * @param locator - By object to locate the dropdown which is to be selected
	 * @param index   - index of the dropdown option to be selected
	 */
	public void selectDropDownByIndex(By locator, int index) {
		try {
			Select dropDown = new Select(driver.findElement(locator));
			dropDown.selectByIndex(index);
			Log.debug("The dropdown option with index " + index + " is selected");
		} catch (NoSuchElementException e) {
			Log.error("Unable to select the dropdown; The element with" + locator.toString().replace("By.", " ")
					+ " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This function is to select a dropdown option using its index
	 * 
	 * @param element
	 * @param index,  -1 to select last option
	 */
	public void selectDropDownByIndex(WebElement element, int index) {

		waitForElement(element, Global.timeOutInSec, false);

		Select dropDown = new Select(element);

		if (index == -1) {
			int optionSize = dropDown.getOptions().size();
			index = optionSize - 1;
		}

		dropDown.selectByIndex(index);
		Log.debug("The dropdown option with index " + index + " is selected");
	}

	/**
	 * This function is to select the dropdown options that have a value matching
	 * the argument
	 * 
	 * @param locator - By object to locate the dropdown which is to be selected
	 * @param value   - value to match against the dropdown option to be selected
	 */
	public void selectDropDownByValue(By locator, String value) {
		try {
			Select dropDown = new Select(driver.findElement(locator));
			dropDown.selectByValue(value);
			Log.debug("The dropdown option with value " + value + " is selected");
		} catch (NoSuchElementException e) {
			Log.error("Unable to select the dropdown; The element with" + locator.toString().replace("By.", " ")
					+ " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This function is to select the dropdown options that displays text matching
	 * the argument
	 * 
	 * @param locator     - By object to locate the dropdown which is to be selected
	 * @param visibleText - visible text to match against the dropdown option to be
	 *                    selected
	 */
	public void selectDropDownByVisibleText(By locator, String visibleText) {
		try {
			Select dropDown = new Select(driver.findElement(locator));
			dropDown.selectByVisibleText(visibleText);
			Log.debug("The dropdown option with text " + visibleText + " is selected");
		} catch (NoSuchElementException e) {
			Log.error("Unable to select the dropdown; The element with" + locator.toString().replace("By.", " ")
					+ " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This function is to select the dropdown options that displays text matching
	 * the argument
	 * 
	 * @param locator  - By object to locate the dropdown which is to be selected
	 * @param strValue - visible text to match against the dropdown option to be
	 *                 selected
	 * @throws Exception
	 */
	public boolean selectDropDownByVisibleText(WebElement element, String strValue, boolean isCompareResult)
			throws Exception {

		waitForElement(element, Global.timeOutInSec, false);

		Select dropdown = new Select(element);
		dropdown.selectByVisibleText(strValue);
		CommonUtils.manualWait(1);
		String text = null;
		if (isCompareResult) {
			text = getTextFromDropDown(element);
			if (null == text || !text.equals(strValue)) {
				Log.error("Selected value not matched. Element : " + element + ", Found : " + text + ", Expected : "
						+ strValue);
				return false;
			}
			Log.debug(
					"Selected value matched. Element : " + element + ", Found : " + text + ", Expected : " + strValue);
		}
		Log.debug("The dropdown option with text " + strValue + " is selected");
		return true;
	}

	/**
	 * This function is to select the dropdown options that value text matching the
	 * argument
	 * 
	 * @param locator  - By object to locate the dropdown which is to be selected
	 * @param strValue - visible text to match against the dropdown option to be
	 *                 selected
	 * @throws Exception
	 */
	public boolean selectDropDownByValueText(WebElement element, String strValue, boolean isCompareResult)
			throws Exception {

		waitForElement(element, Global.timeOutInSec, false);

		Select dropdown = new Select(element);
		dropdown.selectByValue(strValue);
		CommonUtils.manualWait(1);
		String text = null;
		if (isCompareResult) {
			text = getTextFromDropDown(element);
			if (null == text || !text.equals(strValue)) {
				Log.error("Selected value not matched. Element : " + element + ", Found : " + text + ", Expected : "
						+ strValue);
				return false;
			}
			Log.debug(
					"Selected value matched. Element : " + element + ", Found : " + text + ", Expected : " + strValue);
		}
		Log.debug("The dropdown option with text " + strValue + " is selected");
		return true;
	}

	/**
	 * This function is to move the mouse pointer to the specified location
	 * 
	 * @param locator - By object to locate the element to which mouse pointer has
	 *                to be moved
	 */
	public void mouseOver(By locator) {
		try {
			new Actions(driver).moveToElement(driver.findElement(locator)).build().perform();
			Log.debug("Mouse hover is performed on element with" + locator.toString().replace("By.", " "));
		} catch (NoSuchElementException e) {
			Log.error("Unable to perform MouseOver; The element with" + locator.toString().replace("By.", " ")
					+ " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This function performs a click-and-hold at the location of the source
	 * element; moves to the location of the target element, then releases the
	 * mouse.
	 * 
	 * @param initialElementLocator - By object of the initial location of the
	 *                              source webelement
	 * @param finalElementLocator   - By object of the final location where the
	 *                              webelement has to be moved
	 */
	public void dragAndDrop(By initialElementLocator, By finalElementLocator) {
		try {
			Actions builder = new Actions(driver);
			Action dragAndDrop = builder.clickAndHold(driver.findElement(initialElementLocator))
					.moveToElement(driver.findElement(finalElementLocator))
					.release(driver.findElement(finalElementLocator)).build();
			dragAndDrop.perform();
			Log.debug("The element is draged from" + initialElementLocator.toString().replace("By.", " ") + " to"
					+ finalElementLocator.toString().replace("By.", " "));
		} catch (NoSuchElementException e) {
			Log.error("Unable to perform dragAndDrop;The element is not draged from"
					+ initialElementLocator.toString().replace("By.", " ") + " to"
					+ finalElementLocator.toString().replace("By.", " "), e.fillInStackTrace());
			throw new NoSuchElementException("Unable to perform dragAndDrop;The element is not draged from"
					+ initialElementLocator.toString().replace("By.", " ") + " to"
					+ finalElementLocator.toString().replace("By.", " "));
		}
	}

	/**
	 * This function is to perform double click on a webelement
	 * 
	 * @param locator - By object of the webelement on which double click has to be
	 *                performed
	 */
	public void doubleClick(By locator) {
		try {
			Actions builder = new Actions(driver);
			builder.doubleClick(driver.findElement(locator));
			Log.debug("The element with" + locator.toString().replace("By.", " ") + " is right clicked");
		} catch (NoSuchElementException e) {
			Log.error("Unable to perform doubleClick; The element with" + locator.toString().replace("By.", " ")
					+ " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}
	}

	/**
	 * This funtion is to maximize the Current Browser Window
	 * 
	 */
	public void maximizeWindow() {
		try {
			driver.manage().window().maximize();
			Log.debug("Window is maximized");
		} catch (UnreachableBrowserException e) {
			Log.error("Unable to maximize the window: ", e.fillInStackTrace());
			throw new NoSuchElementException("Unable to maximize the window");
		}
	}

	/**
	 * This function is to get the current window handle
	 * 
	 * @return windowHandle - returns the handle of current browser window
	 */
	public String getWindowHandle() {
		String windowHandle = driver.getWindowHandle();
		Log.debug("The current window handle " + windowHandle + " is returned");
		try {
			windowHandle = driver.getWindowHandle();
			Log.debug("The current window handle " + windowHandle + " is returned");
		} catch (WebDriverException e) {
			Log.error("Unable to returm the window handle: ", e.fillInStackTrace());
			throw new WebDriverException("Unable to returm the window handle");
		}
		return windowHandle;
	}

	/**
	 * This function is to switch the driver from Current Window to newly opened
	 * Window
	 */
	public void switchToWindow() {
		try {
			for (String windowHandle : driver.getWindowHandles()) {
				driver.switchTo().window(windowHandle);
			}
			Log.debug("The window is switched");
		} catch (NoSuchWindowException e) {
			Log.error("Unable to switch the window: ", e.fillInStackTrace());
			throw new NoSuchWindowException("Unable to switch the window");
		}
	}

	/**
	 * This function is to switch into a frame using frame index
	 * 
	 * @param index - index of the frame to which driver has to be switched into
	 */
	public void switchToFrameByIndex(int index) {
		try {
			driver.switchTo().frame(index);
			Log.debug("The driver is switched into frame");
		} catch (NoSuchFrameException e) {
			Log.error("Unable to switch into frame: ", e.fillInStackTrace());
			throw new NoSuchFrameException("Unable to switch into frame");
		}
	}

	/**
	 * This function is to switch into a frame using the frame name
	 * 
	 * @param frameName - name of the frame to which driver has to be switched into
	 */
	public void switchToFrameByName(String frameName) {
		if (!frameName.equalsIgnoreCase(null)) {
			try {
				driver.switchTo().frame(frameName);
				Log.debug("The driver is switched to frame: " + frameName);
			} catch (NoSuchFrameException e) {
				Log.error("Unable to switch into frame:", e.fillInStackTrace());
				throw new NoSuchFrameException("Unable to switch into frame");
			}
		}
		Log.debug("Unable to switch into frame as framename is null");
	}

	/**
	 * This function is to switch into a frame; frame is located as a webelemet
	 * 
	 * @param locator - By object of the webelemet using which frame can be located
	 */
	public void switchToFrameByWebElement(By locator) {
		try {
			driver.switchTo().frame(driver.findElement(locator));
			Log.debug("The driver is switched to frame with" + locator.toString().replace("By.", " "));
		} catch (NoSuchFrameException e) {
			Log.error("Unable to switch into frame: ", e.fillInStackTrace());
			throw new NoSuchFrameException("Unable to switch into frame");
		}
	}

	/**
	 * This function is to click on a webelemet using JavascriptExecutor
	 * 
	 * @param locator - By object of the webelement which is to be clicked
	 */
	public void clickUsingJavascriptExecutor(By locator) {
		try {
			JavascriptExecutor javaScriptExecutor = (JavascriptExecutor) driver;
			;
			WebElement webElement = driver.findElement(locator);
			javaScriptExecutor.executeScript("arguments[0].click();", webElement);
			Log.debug("The element with" + locator.toString().replace("By.", " ") + " is clicked");
		} catch (NoSuchElementException e) {
			Log.error("The element with" + locator.toString().replace("By.", " ") + " not found", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}

	}

	/**
	 * This function is to scroll the browser window to a webelement using
	 * JavascriptExecutor
	 * 
	 * @param locator - By object of the webelement to which the window has to be
	 *                scrolled
	 */
	public void scrollToElementUsingJavascriptExecutor(By locator) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement webElement = driver.findElement(locator);
			js.executeScript("arguments[0].scrollIntoView(true);", webElement);
			Log.debug("Browser window is scrolled to element with" + locator.toString().replace("By.", " "));
		} catch (NoSuchElementException e) {
			Log.error("Unable to scroll: ", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		} catch (MoveTargetOutOfBoundsException e) {
			Log.error("Unable to scroll: ", e.fillInStackTrace());
			throw new MoveTargetOutOfBoundsException(
					"Target element provided with" + locator.toString().replace("By.", " ") + "is invalid");
		}

	}

	/**
	 * This function is to check whether a webelement is visible or not
	 * 
	 * @param locator - By object of the webelement which is to be checked
	 * @return boolean - returns true if the specified webelement is visible, else
	 *         it will return false
	 */
	public boolean isElementVisible(By locator) {
		Log.debug("The element with " + locator.toString().replace("By.", " ") + " is visible");
		return driver.findElement(locator).isDisplayed();
	}

	/**
	 * This function is to check whether a webelement is enabled or not
	 * 
	 * @param locator - By object of the webelement which is to be checked
	 * @return boolean - returns true if the specified webelement is enabled, else
	 *         it will return false
	 */
	public boolean isElementEnabled(By locator) {
		Log.debug("The element with" + locator.toString().replace("By.", " ") + " is enabled");
		return driver.findElement(locator).isEnabled();
	}

	/**
	 * This function is to check whether the Current Window Title is as expected
	 * 
	 * @param expectedTitle - Title expected in the Current Window
	 * @return boolean - returns true if the CurrentTitle matches the expectedTitle,
	 *         else it will return false
	 */
	public boolean isTitleAsExpected(String expectedTitle) {
		Log.debug("The current window title is " + getPageTitle() + " whereas the expected is " + expectedTitle);
		return expectedTitle.equals(getPageTitle());
	}

	/**
	 * This function is to check whether there is any alert present.
	 * 
	 * 
	 * @return boolean - returns true if alert is present, else it will return false
	 */
	public boolean isAlertPresent() {
		try {
			driver.switchTo().alert();
			Log.debug("An alert box is present");
			return true;
		} catch (NoAlertPresentException e) {
			Log.debug("There is no alert present");
			return false;
		}
	}

	public boolean isChekBoxChecked(WebElement element) {
		return element.isSelected();
	}

	/**
	 * This function is to get a cookie with a specific name
	 * 
	 * @param cookieName - Name of the cookie which is to be returned
	 * @return Cookie - Returns the cookie value for the name specified, or null if
	 *         no cookie found with the given name
	 */
	public Cookie getCookie(String cookieName) {
		Log.debug("The cookie:" + cookieName + " is obtained");
		return driver.manage().getCookieNamed(cookieName);
	}

	/**
	 * This function is to delete a cookie from the browser's "cookie jar" The
	 * domain of the cookie will be ignored.
	 * 
	 * @param cookieName - name of the cookie which is to be deleted.
	 */
	public void deleteCookieNamed(String cookieName) {
		if (!cookieName.equalsIgnoreCase(null)) {
			try {
				Log.debug("The cookie:" + cookieName + " is deleted");
				driver.manage().deleteCookieNamed(cookieName);
			} catch (InvalidCookieDomainException e) {
				Log.error("Unable to delete the cookie: ", e.fillInStackTrace());
				throw new InvalidCookieDomainException("The cookie with name " + cookieName + " cannot be deleted");
			}
		} else
			Log.debug("Cookie Name is null; Unable to delete");
	}

	/**
	 * This function is to delete all the cookies for the current domain
	 * 
	 */
	public void deleteAllCookie() {
		try {
			driver.manage().deleteAllCookies();
			Log.debug("All cookies are deleted");
		} catch (InvalidCookieDomainException e) {
			Log.error("Unable to delete cookies: ", e.fillInStackTrace());
			throw new InvalidCookieDomainException("Unable to delete cookies");
		}
	}

	/**
	 * This function is to perform a right click on a particular webelement
	 * 
	 * @param locator - By object of the Webelement on which right click operation
	 *                has to be performed
	 */
	public void rightClick(By locator) {
		try {
			WebElement webElement = driver.findElement(locator);
			Actions action = new Actions(driver);
			action.contextClick(webElement).build().perform();
			Log.debug("The element with " + locator.toString().replace("By.", " ") + " is right clicked");
		} catch (NoSuchElementException e) {
			Log.error("Unable to scroll: ", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		} catch (UnsupportedCommandException e) {
			Log.error("Unable to scroll: ", e.fillInStackTrace());
			throw new UnsupportedCommandException("Command used by the webdriver is unsupported");
		}
	}

	/**
	 * This function is to move the Webelement to an offset from the top-left corner
	 * of the Webelement
	 * 
	 * @param locator - By object to locate the Webelement which is to be moved
	 * @param xOffset - xOffset by which the Webelement will be moved from the
	 *                current position towards x-axis
	 * @param yOffset - yOffset by which the Webelement will be moved from the
	 *                current position towards y-axis
	 */
	public void moveToElement(By locator, int xOffset, int yOffset) {
		try {
			Actions builder = new Actions(driver);
			builder.moveToElement(driver.findElement(locator), xOffset, yOffset);
			Log.debug("Element with " + locator.toString().replace("By.", " ") + " " + "is moved " + xOffset
					+ " along x-axis and" + yOffset + " along y-axis");
		} catch (MoveTargetOutOfBoundsException e) {
			Log.error("Unable to move the element from current position", e.fillInStackTrace());
			throw new MoveTargetOutOfBoundsException(
					"Target provided x:" + xOffset + "and y:" + yOffset + "is invalid");
		} catch (NoSuchElementException e) {
			Log.error("Unable to move the element from current position", e.fillInStackTrace());
			throw new NoSuchElementException(
					"The element with" + locator.toString().replace("By.", " ") + " not found");
		}

	}

	/**
	 * This function is to handle the alert; Will Click on OK button First get a
	 * handle to the open alert, prompt or confirmation and then accept the alert.
	 * 
	 */
	public boolean acceptAlert() {
		try {
			Alert alertBox = driver.switchTo().alert();
			alertBox.accept();
			Log.debug("The alert is accepted");
			return true;
		} catch (NoAlertPresentException e) {
			Log.error("Unable to access the alert: ", e.fillInStackTrace());
			throw new NoAlertPresentException("Alert not present");
		}
	}

	/**
	 * This function is to handle the alert; Will Click on OK button First get a
	 * handle to the open alert, prompt or confirmation and then accept the alert.
	 * 
	 */
	public String acceptAlertAndGetText() {
		String alertMessage = null;
		try {
			Alert alertBox = driver.switchTo().alert();
			alertMessage = alertBox.getText();
			Log.debug("Alert message : " + alertMessage);
			alertBox.accept();
			Log.debug("The alert is accepted");
		} catch (NoAlertPresentException e) {
			Log.error("Unable to access the alert: ", e.fillInStackTrace());
			throw new NoAlertPresentException("Alert not present");
		}

		return alertMessage;
	}

	/**
	 * This function is to handle the alert; Will Click on Cancel button First get a
	 * handle to the open alert, prompt or confirmation and then dismiss the alert.
	 * 
	 */
	public void dismissAlert() {
		try {
			Alert alertBox = driver.switchTo().alert();
			alertBox.dismiss();
			Log.debug("The alert is dismissed");
		}

		catch (NoAlertPresentException e) {
			Log.error("Unable to access the alert: ", e.fillInStackTrace());
			throw new NoAlertPresentException("Alert not present");
		}
	}

	/**
	 * This function is to get the text which is present on the Alert.
	 * 
	 * @return String - returns the text message which is present on the Alert.
	 */
	public String getAlertMessage() {
		String alertMessage = null;
		try {
			Alert alertBox = driver.switchTo().alert();
			alertMessage = alertBox.getText();
			Log.debug("Alert message : " + alertMessage);
		} catch (NoAlertPresentException e) {
			Log.error("Unable to access the alert:", e);
			throw new NoAlertPresentException("Alert not present");
		}
		return alertMessage;
	}

	/**
	 * This function will searach for given text in entire page
	 */
	public boolean verifyTextPresent(String value) {
		try {
			driver.getPageSource().contains(value);
			Log.debug("The text " + value + " is present on the page");
			return true;
		} catch (Exception e) {
			Log.error("The text " + value + " is NOT present on the page");
			return false;
		}
	}

	/**
	 * This function will upload the file to the application by using robot class
	 * 
	 * @throws Exception
	 */
	public void fileUpload(By browsebtn, String filePath) throws Exception {
		click(browsebtn);
		CommonUtils.manualWait(1);
		StringSelection ss = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		// native key strokes for CTRL V & ENTER keys
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Log.debug(filePath + " file is uploaded.");

	}

	public void pasteText(WebElement elment, String text) throws Exception {

		click(elment);
		CommonUtils.manualWait(1);
		StringSelection ss = new StringSelection(text);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

		Log.debug("Selecting full text by Ctrl+a");
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		CommonUtils.manualWait(1);

		Log.debug("Pasting content in field by Ctrl+v");
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		CommonUtils.manualWait(2);

		ss = new StringSelection("");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

		Log.debug("Text pasted in field : " + text);
	}

	/**
	 * This function closes the Current Browser Window
	 * 
	 */
	public void closeCurrentWindow() {
		driver.close();
		Log.debug("Driver window is closed");
	}

	/**
	 * Implementation of fluent wait with Expected conditions
	 * 
	 * @param driver
	 * @param timeOutInSeconds
	 * @param expCondition
	 * @return
	 */
	public <T> T waitUntil(long timeOutInSeconds, ExpectedCondition<T> expCondition) {

		T returnElement = null;

		try {
			driver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
			Wait<WebDriver> wait = fluentWait(driver, timeOutInSeconds);
			returnElement = wait.until(new Function<WebDriver, T>() {

				@Override
				public T apply(WebDriver driver) {

					try {

						return expCondition.apply(driver);

					} catch (NotFoundException | StaleElementReferenceException | InvalidElementStateException e) {

						// Log.warn("Error while waiting for expected condition : " + e.getMessage(),
						// e);
						return null;
					}
				}
			});
		} finally {
			driver.manage().timeouts().implicitlyWait(Global.timeOutInSec, TimeUnit.SECONDS);
		}

		return returnElement;
	}

	/**
	 * This Method loads the wait function with the given time
	 * 
	 * @param driver
	 * @return wait
	 */
	public Wait<WebDriver> fluentWait(WebDriver driver, long waiting) {

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(waiting))
				.pollingEvery(Duration.ofMillis(500)).ignoring(TimeoutException.class);

		return wait;
	}

	/**
	 * This will be used to drop file to elements which accept drop file to upload
	 * feature
	 * 
	 * @param filePath, Canonical path of file to be dropped
	 * @param target,   target element where file needs to be dropped
	 * @param offsetX,  Optional - For default pass 0
	 * @param offsetY,  Optional - For default pass 0
	 */
	public void dropFileToElement(String filePath, WebElement target, int offsetX, int offsetY) {

		File file = new File(filePath);
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		String javaScript = "var target = arguments[0]," + "    offsetX = arguments[1]," + "    offsetY = arguments[2],"
				+ "    document = target.ownerDocument || document," + "    window = document.defaultView || window;"
				+ "" + "var input = document.createElement('INPUT');" + "input.type = 'file';"
				+ "input.style.display = 'none';" + "input.onchange = function () {"
				+ "  var rect = target.getBoundingClientRect(),"
				+ "      x = rect.left + (offsetX || (rect.width >> 1)),"
				+ "      y = rect.top + (offsetY || (rect.height >> 1)),"
				+ "      dataTransfer = { files: this.files };" + ""
				+ "  ['dragenter', 'dragover', 'drop'].forEach(function (name) {"
				+ "    var evt = document.createEvent('MouseEvent');"
				+ "    evt.initMouseEvent(name, !0, !0, window, 0, 0, 0, x, y, !1, !1, !1, !1, 0, null);"
				+ "    evt.dataTransfer = dataTransfer;" + "    target.dispatchEvent(evt);" + "  });" + ""
				+ "  setTimeout(function () { document.body.removeChild(input); }, 25);" + "};"
				+ "document.body.appendChild(input);return input;";

		WebElement input = (WebElement) jse.executeScript(javaScript, target, offsetX, offsetY);
		input.sendKeys(file.getAbsolutePath());

		waitUntil(Global.timeOutInSec, ExpectedConditions.stalenessOf(input));
	}

	/**
	 * Waiting for Document ready state to be as Completed.
	 */
	public void waitForPageLoad() {
		WebDriverWait wait = new WebDriverWait(driver, Global.timeOutInSec);
		wait.until(new ExpectedCondition<Boolean>() {
			public Boolean apply(WebDriver driver) {
				return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
			}
		});
	}

	/**
	 * Wait for element to be visible on screen and clickable (optional)
	 * 
	 * @param element
	 * @param timeOutInSec
	 * @param checkClickable
	 */
	public void waitForElement(WebElement element, int timeOutInSec, boolean checkClickable) {

		if (null == waitUntil(timeOutInSec, ExpectedConditions.visibilityOf(element))) {
			throw new NoSuchElementException("Element is not displayed : " + element);
		}

		if (checkClickable && null == waitUntil(timeOutInSec, ExpectedConditions.elementToBeClickable(element))) {
			throw new NoSuchElementException("Element is not clickable : " + element);
		}
	}

	/**
	 * This Method is used to check for Element is ReadOnly.
	 * 
	 * @param strLogicalName
	 * @param element
	 * @return boolean
	 * @throws ElementException
	 */
	public boolean isReadOnly(WebElement element) {
		boolean blResult = false;
		try {
			if (element != null) {
				if (null != element.getAttribute("readonly")
						&& (element.getAttribute("readonly").equalsIgnoreCase("readonly")
								|| element.getAttribute("readonly").equalsIgnoreCase("true"))) {
					blResult = true;
				} else if (null != element.getAttribute("disabled")
						&& element.getAttribute("disabled").equalsIgnoreCase("true")) {
					blResult = true;
				} else {
					blResult = false;
					Log.debug("Element is not readonly : " + element);
				}
			} else {
				blResult = false;
				Log.error("Element is NULL");
			}
		} catch (Exception e) {
			Log.error("WebElement not found : " + element);
			throw new NoSuchElementException("WebElement not found : " + element);
		}
		return blResult;
	}

	/**
	 * This Method is used to get text of element.
	 * 
	 * @param element
	 * @return String
	 * @throws Exception
	 * @throws TextBoxElementException
	 */
	public String getText(WebElement element) throws Exception {

		waitForElement(element, 5, false);

		String returnText = null;
		if (element.isDisplayed()) {
			if (isElementEnabled(element)) {
				CommonUtils.manualWait(1);
				if (null != element.getText() && !element.getText().isEmpty()) {
					returnText = element.getText();
				} else if (null != element.getAttribute("value") && !element.getAttribute("value").isEmpty()) {
					returnText = element.getAttribute("value");
				}

				Log.debug("\"" + element.toString() + "\"" + "Text Field : Available data \"" + returnText + "\"");
			} else {
				Log.error("\"" + element.toString() + "\"" + " textField is not enabled");
			}
		} else {
			Log.error("\"" + element.toString() + "\"" + " textField not displayed");
		}

		if (null != returnText) {
			Log.debug("Element : " + element.toString() + ", Text : " + returnText);
		}

		return returnText;
	}

	/**
	 * This Method is used to get text of element even if field is not enabled.
	 * 
	 * @param element
	 * @return String
	 * @throws Exception
	 * @throws TextBoxElementException
	 */
	public String getTextFromDisabledField(WebElement element) throws Exception {

		waitForElement(element, 5, false);

		String returnText = null;
		if (element.isDisplayed()) {
			CommonUtils.manualWait(1);
			if (null != element.getText() && !element.getText().isEmpty()) {
				returnText = element.getText();
			} else if (null != element.getAttribute("value") && !element.getAttribute("value").isEmpty()) {
				returnText = element.getAttribute("value");
			}

			Log.debug("\"" + element.toString() + "\"" + "Text Field : Available data \"" + returnText + "\"");

		} else {
			Log.error("\"" + element.toString() + "\"" + " textField not displayed");
		}

		if (null != returnText) {
			Log.debug("Element : " + element.toString() + ", Text : " + returnText);
		}

		return returnText;
	}

	/**
	 * Get selected option from Drop Down
	 * 
	 * @param element
	 * @return text of web element
	 */
	public String getTextFromDropDown(WebElement element) {

		waitForElement(element, Global.timeOutInSec, false);

		Select dropdown = new Select(element);
		WebElement option = dropdown.getFirstSelectedOption();

		String text = null;

		text = option.getText();
		if (null != text && !text.isEmpty())
			text = text.trim();

		return text;
	}

	/**
	 * Get number of options present in DropDown
	 * 
	 * @param element
	 * @return text of web element
	 */
	public int getNoOfOptionsInDropDown(WebElement element) {

		waitForElement(element, Global.timeOutInSec, false);

		Select dropdown = new Select(element);
		return dropdown.getOptions().size();
	}

	/**
	 * SetText This function will set text on the objects Arguments
	 * 
	 * @param element
	 * @param newText
	 * @param objectType
	 * @return
	 * @throws Exception
	 */
	public boolean setText(WebElement element, String newText, String objectType) throws Exception {
		return setText(element, newText, objectType, false);
	}

	/**
	 * SetText This function will set text on the objects Arguments
	 * 
	 * @param element
	 * @param newText
	 * @param objectType
	 * @param isCompare
	 * 
	 * @return
	 * @throws Exception
	 */
	public boolean setText(WebElement element, String newText, String objectType, boolean isCompare) throws Exception {

		if (null == newText || newText.isEmpty()) {
			Log.error("Trying to set NULL or Emplty value in field " + element.toString());
			throw new Exception("Trying to set NULL or Emplty value in field " + element.toString());
		}

		waitForElement(element, Global.timeOutInSec, false);

		switch (objectType.toLowerCase()) {
		case "textbox":
		case "textarea":
			if (newText.toUpperCase().contains("KEYS.")) {

				Log.debug("Input contain 'KEYS' text. Fetching appropriate value for " + newText);
				switch (newText.toUpperCase()) {
				case "KEYS.RETURN":
					sendKeysToElement(element, Keys.RETURN);
					break;
				case "KEYS.TAB":
					sendKeysToElement(element, Keys.TAB);
					break;
				case "KEYS.ENTER":
					sendKeysToElement(element, Keys.ENTER);
					break;
				case "KEYS.SPACE":
					sendKeysToElement(element, Keys.SPACE);
					break;
				// Add new Keys Below
				default:
					Log.debug("No Implementation found for the keys");
					return false;
				}
				return true;
			} else {

				Log.debug("Clearing field content of element " + element.toString());
				element.clear();

				// if (newText.toUpperCase() != "BLANK") {
				if (!newText.equalsIgnoreCase("BLANK")) {
					return type(element, newText, isCompare);
				} else {
					Log.debug("Not entering any value as input value is passed as BLANK");
					return true;
				}
			}

		case "combobox":
		case "dropdown":

			/**
			 * Commenting as this is causing too much time to wait when list is long
			 * 
			 * List<String> options = getAllOptionsFromDropdown(element);
			 * Log.info("Available options : " + Arrays.toString(options.toArray()));
			 */

			if (newText.equalsIgnoreCase("BLANK")) {
				selectDropDownByIndex(element, 0);
				return true;
			} else if (newText.startsWith("#")) {
				selectDropDownByIndex(element, Integer.parseInt(newText.substring(1)));
				return true;
			} else if (newText.startsWith("$")) {
				return selectDropDownByValueText(element, newText.substring(1), isCompare);
			} else if (!newText.startsWith("#")) {
				return selectDropDownByVisibleText(element, newText, isCompare);
			}

			Log.error("Not able to select value from from drop down element : " + newText);
			return false;

		default:
			Log.error("Invalid object type. Value should be : {TextBox, TextArea, ComboBox}");
			return false;
		}
	}

	/**
	 * 
	 * @param element
	 * @param key
	 * @return
	 */
	public boolean sendKeysToElement(WebElement element, Keys key) {
		waitForElement(element, Global.timeOutInSec, true);
		element.sendKeys(key);

		return true;
	}

	/**
	 * 
	 * @param stringToType
	 */
	public void sendKeysToPage(String stringToType) {
		Actions action = new Actions(driver);
		action.sendKeys(stringToType).perform();
	}

	/**
	 * 
	 * @param stringToType
	 */
	public void sendKeysToPage(Keys keys) {
		Actions action = new Actions(driver);
		action.sendKeys(keys).perform();
	}

	/**
	 * Check if passed element is displayed or not
	 * 
	 * @param element
	 * @return true/false
	 */
	public boolean isElementDisplayed(WebElement element) {

		if (element.isDisplayed()) {
			if (element.getAttribute("hidden") == null)
				return true;
			else
				return false;
		}
		return false;
	}

	/**
	 * Check if passed element is displayed or not
	 * 
	 * @param element
	 * @return true/false
	 */
	public boolean isElementDisplayed(WebElement element, int noOfSecondsToWait) {

		boolean isDisplayed = false;
		try {
			driver.manage().timeouts().implicitlyWait(noOfSecondsToWait, TimeUnit.SECONDS);
			isDisplayed = element.isDisplayed();
		} catch (Exception e) {
			Log.error(e);
		} finally {
			driver.manage().timeouts().implicitlyWait(Global.timeOutInSec, TimeUnit.SECONDS);
		}

		return isDisplayed;
	}

	/**
	 * Check if passed element is enabled or not
	 * 
	 * @param element
	 * @return
	 */
	public boolean isElementEnabled(WebElement element) {

		if (element.isEnabled()) {

			String isReadonly = element.getAttribute("readonly");
			if (null != isReadonly && isReadonly.equalsIgnoreCase("true")) {
				Log.debug("Element is readonly : " + element);
				return false;
			}

			String isDisabled = element.getAttribute("disabled");
			if (null != isDisabled && isDisabled.equalsIgnoreCase("true")) {
				Log.debug("Element is disabled : " + element);
				return false;
			}

			String elementClass = element.getAttribute("class");
			if (null != elementClass && elementClass.contains("disabled")) {
				Log.debug("Element is disabled : " + element);
				return false;
			}

			Log.debug("Element enabled : " + element);
			return true;
		}

		Log.debug("Element not enabled : " + element);
		return false;
	}

	/**
	 * Iterate over the input web element list and returns the first visible element
	 * 
	 * @param elementList
	 * @return visible element
	 */
	public WebElement getVisibleFirstElement(List<WebElement> elementList) {

		for (WebElement element : elementList) {
			if (isElementDisplayed(element) && isElementExists(element, 1))
				return element;
		}

		Log.error("No visible element foud for : " + elementList);
		return null;
	}

	/**
	 * Iterate over the input web element list and returns the last visible element
	 * 
	 * @param elementList
	 * @return visible element
	 */
	public WebElement getVisibleLastElement(List<WebElement> elementList) {

		for (int i = elementList.size() - 1; i > 0; i--) {
			WebElement element = elementList.get(i);
			if (element.isDisplayed())
				return element;
		}

		return null;
	}

	/**
	 * 
	 * @param OElement
	 * @return
	 */
	public boolean scrollIntoView(WebElement OElement) {
		// create the JSE object
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Scroll the element into view
		js.executeScript("arguments[0].scrollIntoView()", OElement);

		return true;
	}

	/**
	 * 
	 * @param OElement
	 * @return
	 */
	public boolean scrollIntoViewVerticalMiddle(WebElement OElement) {
		// create the JSE object
		JavascriptExecutor js = (JavascriptExecutor) driver;

		String scrollElementIntoMiddle = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
				+ "var elementTop = arguments[0].getBoundingClientRect().top;"
				+ "window.scrollBy(0, elementTop-(viewPortHeight/2));";

		// Scroll the element into view
		// js.executeScript("arguments[0].scrollIntoView()", OElement);
		js.executeScript(scrollElementIntoMiddle, OElement);

		return true;
	}

	public void scrollToBottomOfPage() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}

	public void scrollToTopOfPage() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
	}

	/**
	 * waitForElement This function will wait for an element to appear and then
	 * disappear
	 * 
	 * @param element        : WebElement for which we have to
	 * @param timeOutSeconds : Wait timeout
	 * @return true if found false otherwise
	 */
	public boolean waitForElementAppearAndDisapear(WebElement element, int timeOutInSeconds) {

		try {

			waitUntil(timeOutInSeconds, ExpectedConditions.visibilityOf(element));
			waitUntil(timeOutInSeconds, ExpectedConditions.elementToBeClickable(element));

			try {
				for (int i = 0; i < timeOutInSeconds; i++) {

					if (!element.isDisplayed() || element.getAttribute("style").contains("display:none"))
						return true;

					CommonUtils.manualWait(1);
				}
			} catch (NoSuchElementException e) {
				// Ignoring as element already disappeared
				return true;
			}
		} catch (Exception e) {

			Log.warn(e.getMessage());
		}

		return false;
	}

	public boolean isVisibleInViewport(WebElement element) {
		return (boolean) ((JavascriptExecutor) driver)
				.executeScript("var elem = arguments[0],box = elem.getBoundingClientRect(),"
						+ "  cx = box.left + box.width / 2,cy = box.top + box.height / 2,"
						+ "  e = document.elementFromPoint(cx, cy);for (; e; e = e.parentElement) {"
						+ "  if (e === elem)return true;" + "}return false;", element);
	}

	/**
	 * This function will mouse over on the web elements using Action class of
	 * Selenium.
	 * 
	 * @param element
	 * @return
	 */
	public boolean mouseHoverAction(WebElement element) {

		if (!isVisibleInViewport(element)) {
			Log.debug("Element not in view port. Scrolling before mouseover. Element : " + element.toString());
			scrollIntoView(element);
		}

		Actions action = new Actions(driver);
		action.moveToElement(element).build().perform();
		Log.debug("Mouse hover action using Action class on element : " + element.toString());
		return true;
	}

	/**
	 * This function will mouse over on the web elements using JS executor
	 * 
	 * @param element
	 * @return
	 */
	public boolean mouseHoverJScript(WebElement element) {

		String mouseOverScript = "var mouseEvent = document.createEvent('MouseEvents');mouseEvent.initEvent('mouseover', true, true); arguments[0].dispatchEvent(mouseEvent);";
		((JavascriptExecutor) driver).executeScript(mouseOverScript, element);
		Log.debug("Mouse hover action using JS on element : " + element.toString());
		return true;
	}

	/**
	 * Check if passed web element is present in page or not
	 * 
	 * @param element
	 * @param TimeOutSeconds
	 * @param CheckClickable
	 * @return true if element exists in page, false otherwise
	 */
	public boolean isElementExists(WebElement element, int timeOutInSeconds) {

		try {
			WebElement elementToCheck = waitUntil(timeOutInSeconds, ExpectedConditions.visibilityOf(element));
			if (null == elementToCheck) {
				Log.debug("Element not present");
				return false;
			}
		} catch (Exception e) {
			Log.debug("Element not present");
			return false;
		}

		Log.debug("Element is present");
		return true;
	}

	/**
	 * Check if passed web element is clickable in page or not
	 * 
	 * @param element
	 * @param TimeOutSeconds
	 * @param CheckClickable
	 * @return true if element exists in page, false otherwise
	 */
	public boolean isElementClickable(WebElement element, int timeOutInSeconds) {

		if (!isElementExists(element, timeOutInSeconds)) {
			Log.debug("Element not present : " + element);
			return false;
		}

		try {
			WebElement elementToCheck = waitUntil(timeOutInSeconds, ExpectedConditions.elementToBeClickable(element));
			if (null == elementToCheck) {
				Log.debug("Element not clickable : " + element);
				return false;
			}
		} catch (Exception e) {
			Log.debug("Element not clickable : " + element);
			return false;
		}

		Log.debug("Element is clickable : " + element);
		return true;
	}

	/**
	 * MouserHover on element and verify the tooltip
	 * 
	 * @param ele
	 * @param text
	 * @return
	 */
	public boolean verifyToolTipMouseHover(WebElement ele, String text) {
		scrollIntoView(ele);
		if (!mouseHoverAction(ele)) {
			Log.error("Not able to mousehover on element:-" + ele);
			return false;
		}
		String strText = text.replaceAll("(\\r|\\n|\\r\\n)+", " ");
		String elementText = ele.getAttribute("data-tooltip");
		String strElementText = elementText.replaceAll("(\\r|\\n|\\r\\n)+", " ");

		if (!strElementText.contains(strText)) {
			Log.error("Tool tip for" + "" + ele + "incorrect during moushover");
			return false;
		}
		return true;
	}

	/**
	 * Click on element and verify the tooltip
	 * 
	 * @param ele
	 * @param text
	 * @return
	 * @throws Exception
	 */
	public boolean verifyToolTipClick(WebElement ele, String text) throws Exception {

		if (!click(ele)) {
			Log.error("Not able to click on element:-" + ele);
			return false;
		}
		String strText = text.replaceAll("(\\r|\\n|\\r\\n)+", " ");
		String elementText = ele.getAttribute("data-tooltip");
		String strElementText = elementText.replaceAll("(\\r|\\n|\\r\\n)+", " ");

		if (!strElementText.contains(strText)) {
			Log.error("Tool tip for" + "" + ele + "incorrect on click");
			return false;
		}
		return true;
	}

	/**
	 * 
	 * @param inputElement
	 * @param textToEnter
	 * @param textToCheck              - NULL to select first value
	 * @param isOnlyClick
	 * @param optionElementsList
	 * @param isExactMatchToBeSelected
	 * @return
	 * @throws Exception
	 */
	public boolean setTextDynamic(WebElement inputElement, String textToEnter, String textToCheck, boolean isOnlyClick,
			List<WebElement> optionElementsList, boolean isExactMatchToBeSelected) throws Exception {

		waitForElement(inputElement, 5, true);
		int selectCounter = -1;

		if (isElementDisplayed(inputElement)) {
			scrollIntoViewVerticalMiddle(inputElement);
			CommonUtils.manualWait(1);
		}

		mouseHoverJScript(inputElement);

		if (isOnlyClick || textToEnter == null) {
			for (int i = 0; i < 5; i++) {

				try {
					click(inputElement);
				} catch (Exception e) {
					clickByJS(inputElement);
				}
				CommonUtils.manualWait(5);
				if (optionElementsList.size() > 0) {
					break;
				}

				sendKeysToElement(inputElement, Keys.RETURN);
				CommonUtils.manualWait(5);
				if (optionElementsList.size() > 0) {
					break;
				}
			}
		}

		if (!isOnlyClick && textToEnter != null) {
			if (!setText(inputElement, textToEnter, "TextBox")) {
				throw new Exception(
						"Not able to enter text '" + textToEnter + "' in dynamic input element : " + inputElement);
			}
			Log.debug("Set text in dynamic input box : " + textToEnter);
			CommonUtils.manualWait(5);
		}

		if (null != textToCheck && textToCheck.contains("#")) {
			selectCounter = Integer.parseInt(textToCheck.split("#")[1]);
			Log.debug("Selecting option index : " + selectCounter);
		}

		for (int i = 0; i < 10; i++) {
			Log.debug("Waiting for 3 seconds before checking dynamic drop down list again!");
			CommonUtils.manualWait(3);
			if (optionElementsList.size() > 0) {
				break;
			}
		}

		if (optionElementsList.size() <= 0) {
			throw new Exception(
					"No options displayed. Not able to click in dynamic input/select element : " + inputElement);
		}

		int visibleOptionCounter = -1;
		for (int i = 0; i < optionElementsList.size(); i++) {
			WebElement element = optionElementsList.get(i);
			if (isElementDisplayed(element) && isElementClickable(element, 2)) {
				visibleOptionCounter++;
				boolean isClick = false;
				if (selectCounter == -1) {
					String elementText = getText(element);
					if (null == elementText)
						elementText = "";
					if (null == textToCheck) {
						Log.debug("Clicking first option in list!");
						isClick = true;
					} else {

						Log.debug("Current option : " + elementText);
						if (isExactMatchToBeSelected) {
							if (elementText.equalsIgnoreCase(textToCheck)) {
								Log.debug("Clicking exact matching option in list!");
								isClick = true;
							}
						} else {
							if (elementText.toLowerCase().contains(textToCheck.toLowerCase())) {
								Log.debug("Clicking partial matching option in list!");
								isClick = true;
							}
						}
					}
				} else {
					if (selectCounter == visibleOptionCounter) {
						Log.debug("Selecting option at index : " + (i + 1));
						isClick = true;
					}
				}

				if (isClick) {

					if (clickByJS(element)) {
						CommonUtils.manualWait(2);
						if (!isOnlyClick) {
							if (isElementExists(inputElement, 2) && isElementDisplayed(inputElement)
									&& isElementClickable(inputElement, 2)) {
								sendKeysToElement(inputElement, Keys.TAB);
								CommonUtils.manualWait(2);
							}
						}
						return true;
					} else {
						throw new Exception(
								"Not able to click option '" + textToCheck + "' in dynamic option element list");
					}
				}
			}
		}

		throw new Exception("Not able to select '" + textToCheck + "' from dynamic option list : " + inputElement);
	}

	/**
	 * Removes an attribute from element
	 * 
	 * @param element
	 * @param attribute
	 * @throws AWTException
	 */
	public void deleteAttributeFromElement(WebElement element, String attribute) throws AWTException {

		// Execute Javascript to delete attribute from the element
		String javaScript = "arguments[0].removeAttribute('" + attribute + "')";
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript(javaScript, element);

	}

	/**
	 * 
	 * @param fileElement
	 * @param filePath
	 * @throws AWTException
	 */
	public void uploadFile(WebElement fileInputElement, String filePath) throws AWTException {

		// Execute Javascript to reveal the element
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].style.display = 'block';", fileInputElement);

		// Send keys to file input
		fileInputElement.sendKeys(filePath);
	}

	/**
	 * This function returns the Current Window URL
	 * 
	 * @return String - returns the Current Window URL
	 * @throws Exception
	 */
	public void loadURL(String url) {

		try {
			Log.debug("Launching URL : " + url);

			/**
			 * TODO Need to make this non browser specific
			 */
			String uRLBeforeLaunch = "chrome-search://local-ntp/local-ntp.html";

			boolean isFirstRun = false;
			if (driver.getCurrentUrl().equals(uRLBeforeLaunch)) {
				isFirstRun = true;
			}

			driver.get(url);
			CommonUtils.manualWait(3);
			waitForPageLoad();

			if (isFirstRun) {
				Log.debug("Deleting all cookies");
				driver.manage().deleteAllCookies();

				driver.get(url);
				CommonUtils.manualWait(3);
				waitForPageLoad();
			}

		} catch (Exception e) {
			Log.error(e);
		}
	}

	/**
	 * This function is to check whether there is any alert present.
	 * 
	 * 
	 * @return boolean - returns true if user authentication is present, else it
	 *         will return false
	 */
	public boolean userAuthentication(String userName, String password) {
		try {
			CommonUtils.manualWait(5);
			setClipboardData(userName);
			Robot robot = new Robot();
			robot.delay(1000);

			CommonUtils.manualWait(5);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.delay(1000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);

			setClipboardData(password);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.delay(1000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			robot.delay(1000);

			Log.info("Logger into ");
			return true;
		} catch (Exception e) {
			Log.error("There is no alert present ", e.fillInStackTrace());
			return false;
		}
	}

	/**
	 * Passed string variable will be copied to clipboard
	 * 
	 * @param string
	 */
	public static void setClipboardData(String string) {

		StringSelection stringSelection = new StringSelection(string);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
	}

	/**
	 * 
	 * @return
	 */
	public boolean handleAlertAfterURLLoad() {
		try {
			CommonUtils.manualWait(15);

			Robot robot = new Robot();
			robot.delay(1000);

			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			robot.delay(1000);
			return true;

		} catch (Exception e) {
			Log.error("There is no alert present ", e.fillInStackTrace());
			return false;
		}
	}
}