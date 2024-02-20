package com.myapp.tests.AppName.Misc.JobPostingCatSubCat;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.myapp.base.BaseSeleniumTest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.libraries.ExcelReader;
import com.myapp.libraries.ExcelWriter;
import com.myapp.pageobjects.AppName.Home_Page;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;
import com.myapp.workflows.AppName.Login;

public class JobPostingFromBH extends BaseSeleniumTest {

	private static String header = "S.No.,Business Unit,Category,Sub Category,Publish Any Open Job?,Job Board,Job Posting Result,Job ID,Comments";
	private static String ipExcelName = "IPJobPosting_AGSCA_FR.xlsx";
	private static String opCSVFileName = "BHJobPosting_Ouput.csv";
	private static String opExcelFileName = "BHJobPosting_Ouput.xlsx";

	private static ExcelWriter excelWriter = null;
	private static String sheetName = "Output";
	private static Map<Integer, Map<Integer, Map<Object, XSSFCellStyle>>> excelData = null;
	private static List<Integer> autoSizeColumnList = null;

	XSSFCellStyle normalCellStyle = null;

	@DataProvider(name = "jobPostingBHDP", parallel = true)
	public Object[][] jobPostingBHDP() throws Exception {

		String startRowString = System.getProperty("ExcelRowStart");
		String endRowString = System.getProperty("ExcelRowEnd");

		if (null == startRowString || startRowString.isEmpty())
			startRowString = "1";

		if (null == endRowString || endRowString.isEmpty())
			endRowString = "1";

		int startRow = Integer.parseInt(startRowString);
		int endRow = Integer.parseInt(endRowString);

		Log.info("Input Start Row : " + startRow);
		Log.info("Input End Row : " + endRow);

		if (startRow < 1) {
			Log.error("Excel start row is invalid. Please provide value starting from 1 (0 is header)");
			Assert.fail("Excel start row is invalid. Please provide value starting from 1 (0 is header)");
		}

		String excelFilePath = Global.WorkspaceFolderPath + File.separator + ipExcelName;
		File file = new File(excelFilePath);
		if (file.exists()) {
			excelFilePath = file.getCanonicalPath();
		} else {
			excelFilePath = CommonUtils.getCanonicalPath("CatSubCat/" + ipExcelName);
		}
		Log.info("Loading Excel at location : " + excelFilePath);

		ExcelReader excelHandler = new ExcelReader(excelFilePath);

		Log.info("Fetching data from Excel Sheet at index : 0");
		excelHandler.setSheet(0);

		int excelRowCount = excelHandler.getLastRowCount();
		excelRowCount--;
		if (endRow == -1)
			endRow = excelRowCount;

		if (endRow > excelRowCount) {
			Log.error("Excel end row is invalid. Maximum rows are " + excelRowCount);
			Assert.fail("Excel end row is invalid. Maximum rows are " + excelRowCount);
		}

		Log.info("No of Data Rows in Excel : " + excelRowCount);

		int noOfRows = endRow - startRow + 1;
		Object[][] returnObj = new Object[noOfRows][6];
		for (int i = 0; i < noOfRows; i++) {
			Log.info("Getting excel data for row : " + (startRow + i));
			returnObj[i][0] = new Integer(i + 1);
			returnObj[i][1] = excelHandler.getCellData(startRow + i, 0);
			returnObj[i][2] = excelHandler.getCellData(startRow + i, 1);
			returnObj[i][3] = excelHandler.getCellData(startRow + i, 2);
			returnObj[i][4] = excelHandler.getCellData(startRow + i, 3);
			returnObj[i][5] = excelHandler.getCellData(startRow + i, 4);
		}

		return returnObj;
	}

	@Test(groups = { "job.posting.from.excel" }, dataProvider = "jobPostingBHDP")
	public void bhJobPostCategory(Integer lineNo, String sNo, String businessUnit, String category, String subCategory,
			String isPublishAnyOpenJob) throws Exception {

		String testCaseName = "Job posting for [BU = " + businessUnit + "][Category : " + category + "][Sub Category : "
				+ subCategory + "]";

		WebDriver driver = getDriver();
		SAFReporter cReporter = getSAFReporter();

		String jobID = "NA";
		String jobPostingResult = "FAIL";
		String comments = "";
		String line = sNo + "," + businessUnit + "," + category + "," + subCategory + "," + isPublishAnyOpenJob;
		String jobBoard = null;

		try {

			cReporter.createTest(testCaseName);

			String userName = null;
			String userID = null;

			switch (businessUnit) {

			case "AdeccoUSA":
				jobBoard = "Adecco USA";
				userName = "Raquel.Tyler.gs.ado.qa";
				userID = "Welcome2017!";
				break;
			case "AdeccoCAN":
				jobBoard = "Adecco CAN";
				userName = "Simon.dao.ado.qa";
				userID = "Welcome2019!";
				break;
			case "AdeccoCAN_FR":
				jobBoard = "Adecco CAN";
				businessUnit = "AdeccoCAN_FR";
				userName = "francois.laplante.ado.qa";
				userID = "Adecco2019!";
				break;
			case "ModisUSA":
				jobBoard = "Modis USA";
				userName = "tgrim.mod.qa";
				userID = "Welcome2019!";
				break;
			case "ModisCAN":
				jobBoard = "Modis Canada";
				userName = "tgrim.mod.qa";
				userID = "Welcome2018@!";
				break;
			case "API":
			case "Accounting Principals":
				jobBoard = "API";
				businessUnit = "Accounting Principals";
				userName = "sheena.wright.sp.train";
				userID = "Adecco2018!";
				break;
			case "APS":
			case "Ajilon":
				jobBoard = "Ajilon";
				userName = "jennifer.monger.sp.train";
				userID = "Adecco2018!";
				break;
			case "PnL":
			case "ParkerLynch":
			case "Parker + Lynch":
				jobBoard = "ParkerLynch";
				businessUnit = "Parker + Lynch";
				userName = "angelita.muhr.sp.train";
				userID = "Adecco2018!";
				break;
			case "Olsten":
				jobBoard = "Olsten";
				userName = "Raquel.Tyler.gs.ado.qa";
				userID = "Welcome2018@!";
				break;
			case "Roevin":
				jobBoard = "Roevin";
				userName = "Raquel.Tyler.gs.ado.qa";
				userID = "Welcome2018@!";
				break;
			default:
				Assert.fail("Login credentials not found for BU : " + businessUnit);
			}

			line += "," + jobBoard;

			Log.info("Login to BH with credentials : " + userName + "/" + userID);
			Login OLPage = new Login(driver);
			Home_Page bhHomePage = OLPage.LoginToBullhorn(userName, userID);
			if (!bhHomePage.PageLoadResult) {
				comments = "Not able to login to BH.";
				line += "," + jobPostingResult + "," + jobID + "," + comments;
				cReporter.fail("1) Cannot find home page for bullhorn application - Failed");
				Assert.fail("1) Cannot find home page for bullhorn application - Failed");
			}
			cReporter.pass("1) Successfully Logged in to Bullhorn - Passed");

			Map<String, String> jobData = null;

			if (null == jobData) {
				comments = "Not able post Job";
				line += "," + jobPostingResult + "," + jobID + "," + comments;
				cReporter.fail("3) Not able to post Job - Failed", true);
			}
			cReporter.pass("3) Job posted - Passed");

			jobPostingResult = "PASS";
			jobID = jobData.get("JobOrderID");
			comments = "";
			line += "," + jobPostingResult + "," + jobID + "," + comments;
		} catch (Exception ex) {
			Log.error("Erorr occurred while executing  test : " + testCaseName, ex);
			cReporter.fail("Erorr occurred while executing test : " + testCaseName, true);
		} finally {

			writeCSVLine(line);
			writeExcelData(lineNo, sNo, businessUnit, category, subCategory, isPublishAnyOpenJob, jobBoard,
					jobPostingResult, jobID, comments);
		}
	}

	@BeforeClass(alwaysRun = true)
	public void setUpExcelParam() throws IOException {

		Log.info("Setting up excel prameters");
		String workpacePath = Global.WorkspaceFolderPath;
		workpacePath = CommonUtils.getParentFolderPath(workpacePath);

		String excelFileNamePath = workpacePath + "\\ExecutionResults\\" + opExcelFileName;

		Log.info("Excel file path : " + excelFileNamePath);
		excelWriter = new ExcelWriter(excelFileNamePath);

		Color fontBlackColor = new Color(0, 0, 0);
		XSSFColor xssfFontBlackColor = new XSSFColor(fontBlackColor, null);

		normalCellStyle = excelWriter.getNormalCellStyle("Calibri", (short) 11, xssfFontBlackColor, false);

		excelData = new TreeMap<>();

		autoSizeColumnList = new ArrayList<>();
		autoSizeColumnList.add(1);
		autoSizeColumnList.add(2);
		autoSizeColumnList.add(3);
		autoSizeColumnList.add(4);
		autoSizeColumnList.add(5);
		autoSizeColumnList.add(6);

		Log.info("Write CSV header");
		writeCSVHeader();
	}

	@AfterClass(alwaysRun = true)
	public void writeExcelFile() {

		Log.info("Writing excel Header");
		writeExcelHeader();

		Log.info("Writing excel Data");
		Log.info("No of rows : " + excelData.size());
		excelWriter.writeNewExcelSheet(sheetName, excelData, autoSizeColumnList, true);
	}

	private synchronized void writeExcelHeader() {

		Color fontDarkBlueColor = new Color(0, 0, 128);
		XSSFColor xssfFontDarkBlueColor = new XSSFColor(fontDarkBlueColor, null);

		Color backgroundGrayishColor = new Color(150, 150, 150);
		XSSFColor xssfBackgroundGrayishColor = new XSSFColor(backgroundGrayishColor, null);

		XSSFCellStyle headerCellStyle = excelWriter.getNormalCenterCellStyle("Arial", (short) 9, true,
				xssfFontDarkBlueColor, xssfBackgroundGrayishColor);

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();

		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();
		int cellNo = 0;

		String[] headerArray = header.split(",");

		for (String str : headerArray) {
			cellData = new LinkedHashMap<>();
			cellData.put(str, headerCellStyle);
			rowData.put(cellNo++, cellData);
		}

		excelData.put(0, rowData);
	}

	private synchronized void writeExcelData(int rowNumber, String sNo, String bUnit, String category,
			String subCategory, String isPublishAnyOpenJob, String jobBoard, String jobPostingResult, String jobID,
			String comments) {

		int cellNo = 0;

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();
		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();

		cellData.put(sNo, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(bUnit, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(category, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(subCategory, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(isPublishAnyOpenJob, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(jobBoard, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(jobPostingResult, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(jobID, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(comments, normalCellStyle);
		rowData.put(cellNo++, cellData);

		excelData.put(rowNumber, rowData);
	}

	private synchronized void writeCSVLine(String line) throws IOException {
		CommonUtils.writeCSVFile(line, opCSVFileName);
	}

	private synchronized void writeCSVHeader() throws IOException {
		CommonUtils.writeCSVFile(header, opCSVFileName);
	}
}
