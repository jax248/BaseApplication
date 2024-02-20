package com.myapp.constants;

public class Global {

	/** Execution Details **/
	public static String operatingSystem = null;
	public static String webDriverVersion = null;
	public static String browserName = null;
	public static String browserVersion = null;
	public static String browserDim = null;
	public static String screenDim = null;

	/** Folder Locations **/
	public static String WorkspaceFolderPath;
	public static String DownloadFolderPath;
	public static String NetworkFolderLocation;

	/** Execution Flags **/
	public static int timeOutInSec;
	public static boolean isRemoteWebDriver = false;
	public static boolean isDebugMode = false;
	public static boolean isTakeEveryStepScreenshot = false;
	public static boolean isUseRestAPI = false;

	/** Environment Details **/
	public static String executionEnvironment;
	public static String applicationEnvironment;

	/** Custom Browser Profile Details **/
	public static boolean isCustomBrowserProfile;
	public static String customBrowserProfilePath;
}
