package com.myapp.tests.AppName.Misc.TearSheetsRestAPI;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringEscapeUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.libraries.ExcelReader;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;
import com.myapp.restapi.AppName.Logout;
import com.myapp.restapi.AppName.Search.SearchTearsheet;

public class VerifyEntityInTearSheet extends BaseAPITest {

	/**
	 * Output details
	 */
	private static String opColumnHeaderAddNames = "Row #,Tear Sheet Name, Original Entity IDs, No of TS Found,Added By User, Excel Entity ID #, Entity ID Found In TS #,Entity ID Not Found In TS List,Result,Comments";
	private static String opCSVFileName = "OuputVerify.csv";

	/**
	 * User Inputs
	 */
	private static String ipExcelName = "TearSheetInput.xlsx";

	/**
	 * Internal Use
	 */
	private static Object[][] dataObject = null;
	private static String entityName = null;
	private static RestConnector con = null;

	@DataProvider(name = "tearSheetDP", parallel = true)
	public Object[][] tearSheetDP() throws Exception {

		return dataObject;
	}

	@Test(dataProvider = "tearSheetDP")
	public void verifyEntityInTearSheet(String rowNumber, String tsName, List<String> entityIDOriginalList)
			throws Exception {

		String testCaseName = "Verifying " + entityName + " in Tearsheet '" + tsName + "' at row number : " + rowNumber;

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(testCaseName);

		int originalEntityIDCounts = entityIDOriginalList.size();
		Log.info("Original List Size : " + originalEntityIDCounts);

		cReporter.info("Fetching Tearsheet ID based on Name : " + tsName);
		SearchTearsheet tsSearch = new SearchTearsheet(con);
		int totalTSFound = tsSearch.loadTarsheet(null, tsName, null);
		Log.debug("Total TS Found : " + totalTSFound);

		if (totalTSFound < 1) {
			String comments = "No tear sheet found.";
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, null, originalEntityIDCounts, null,
					null, "FAIL", comments);
			cReporter.fail(comments, true);
		}

		List<Integer> entityIDIntList = new ArrayList<Integer>();
		List<String> entityIDNotIntList = new ArrayList<String>();
		for (String entityID : entityIDOriginalList) {
			entityID = entityID.trim();
			try {
				int entityIDInt = Integer.parseInt(entityID);
				entityIDIntList.add(entityIDInt);
			} catch (Exception e) {
				entityIDNotIntList.add(entityID);
			}
		}

		if (null != entityIDNotIntList && entityIDNotIntList.size() > 0) {
			String comments = "Some Entity IDs not converted to Integer : "
					+ Arrays.toString(entityIDNotIntList.toArray());
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, null, originalEntityIDCounts, null,
					null, "FAIL", comments);
			cReporter.fail(
					"Some Entity IDs not converted to Integer : " + Arrays.toString(entityIDNotIntList.toArray()),
					true);
		}

		boolean isFail = false;
		for (int i = 0; i < totalTSFound; i++) {

			int entityIDFoundInTSCount = -1;
			String addedByUser = tsSearch.getOwnerName(i);
			List<Integer> entityIDList = new ArrayList<>();
			switch (entityName.toLowerCase()) {
			case "contacts":
				entityIDFoundInTSCount = tsSearch.getContactIDsCount(i);
				entityIDList = tsSearch.getContactIDs(i);
				break;
			case "candidates":
				entityIDFoundInTSCount = tsSearch.getCandidateIDsCount(i);
				entityIDList = tsSearch.getCandidateIDs(i);
				break;
			case "jobs":
			case "orders":
				entityIDFoundInTSCount = tsSearch.getJobOrderIDsCount(i);
				entityIDList = tsSearch.getJobOrderIDs(i);
				break;
			default:
				String comments = "Entity name not matched in Switch Case statement : " + entityName;
				cReporter.fail(comments + " :  - Failed", true);
			}

			Log.info("No of Entity IDs found in TS : " + entityIDList.size());
			List<Integer> entityIDNotAddedList = new ArrayList<>();
			for (int entityID : entityIDIntList) {
				if (!entityIDList.contains(entityID)) {
					entityIDNotAddedList.add(entityID);
				}
			}

			if (entityIDFoundInTSCount == originalEntityIDCounts) {

				String comments = null;
				if (entityIDNotAddedList.size() > 0) {
					comments = "Counts matched but some entity IDs from excel are not added to TS";
					writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, addedByUser,
							originalEntityIDCounts, entityIDFoundInTSCount, entityIDNotAddedList, "FAIL", comments);
					isFail = true;
				} else {
					comments = "Counts matched and all entity IDs from excel are added to TS";
					writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, addedByUser,
							originalEntityIDCounts, entityIDFoundInTSCount, entityIDNotAddedList, "PASS", comments);
					cReporter.pass(comments);
				}

			} else if (entityIDFoundInTSCount > originalEntityIDCounts) {

				String comments = null;
				if (entityIDNotAddedList.size() > 0) {
					comments = "Entity IDs count found in TS is greater than that in Excel and some entty IDs from excel are not added to TS";
					writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, addedByUser,
							originalEntityIDCounts, entityIDFoundInTSCount, entityIDNotAddedList, "FAIL", comments);
					isFail = true;
				} else {
					comments = "Entity IDs count found in TS is greater than that in Excel but all entity IDs from excel are added to TS";
					writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, addedByUser,
							originalEntityIDCounts, entityIDFoundInTSCount, entityIDNotAddedList, "PASS", comments);
					cReporter.pass(comments);
				}
			} else {

				String comments = null;
				comments = "Entity IDs count found in TS is less than that in Excel and some entty IDs from excel are not added to TS";
				writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, addedByUser,
						originalEntityIDCounts, entityIDFoundInTSCount, entityIDNotAddedList, "FAIL", comments);
				isFail = true;
			}
		}

		if (isFail) {
			cReporter.fail("There are some failures. Please check " + opCSVFileName + " for more details.", true);
		}
	}

	@BeforeClass(alwaysRun = true)
	public void beforeClassSetup() throws Exception {

		Log.info("Validating inputs");
		String inputExcelFilePath = Global.WorkspaceFolderPath + File.separator + ipExcelName;
		File file = new File(inputExcelFilePath);
		if (file.exists()) {
			inputExcelFilePath = file.getCanonicalPath();
		} else {
			inputExcelFilePath = CommonUtils.getCanonicalPath("TearSheets/" + ipExcelName);
			file = new File(inputExcelFilePath);
			if (file.exists()) {
				inputExcelFilePath = file.getCanonicalPath();
			} else {
				throw new Exception("Excel file not found at path : " + inputExcelFilePath);
			}
		}

		Log.info("Loading Excel at location : " + inputExcelFilePath);
		ExcelReader excelHandler = new ExcelReader(inputExcelFilePath);

		Log.info("Fetching data from Excel Sheet at index : 0");
		excelHandler.setSheet(0);

		int startRow = 4;
		int endRow = excelHandler.getLastRowCount();
		endRow--;

		Log.info("Sheet '0'. No of Data Rows in Excel : " + endRow);

		int noOfRows = endRow - startRow + 1;

		Log.info("Sheet '0'. Start Row : " + startRow);
		Log.info("Sheet '0'. End Row : " + endRow);

		String userName = excelHandler.getCellData(0, 1);
		String password = excelHandler.getCellData(1, 1);
		entityName = excelHandler.getCellData(2, 1);

		dataObject = new Object[noOfRows][3];

		for (int dataRow = 0; dataRow < noOfRows; dataRow++) {
			Log.info("[" + (dataRow + 1) + "] Getting excel data for row : " + (startRow + dataRow));
			String rowNumber = excelHandler.getCellData(startRow + dataRow, 0);
			String tearSheetName = excelHandler.getCellData(startRow + dataRow, 1);
			String entityIDs = excelHandler.getCellData(startRow + dataRow, 2);

			List<String> originalEntityIDList = new ArrayList<>();
			if (null != entityIDs) {
				String[] entityIDArray = entityIDs.split(",");
				for (String cEntityID : entityIDArray) {
					cEntityID = cEntityID.trim();
					originalEntityIDList.add(cEntityID);
				}
			}

			dataObject[dataRow][0] = rowNumber;
			dataObject[dataRow][1] = tearSheetName;
			dataObject[dataRow][2] = originalEntityIDList;
		}

		CommonUtils.writeCSVFile("User Name," + userName, opCSVFileName);
		CommonUtils.writeCSVFile("Password," + password, opCSVFileName);
		CommonUtils.writeCSVFile("Entity," + entityName, opCSVFileName);
		writeCSVHeader();

		Log.info("Creating new connection");
		con = RestConnector.getInstance().init(false);

		Login bhLogin = new Login(con);
		Log.info("Logging into BH");
		bhLogin.loginToBH(userName, password);
	}

	@AfterClass(alwaysRun = true)
	public void afterClassCleanup() throws Exception {
		Logout bhLogout = new Logout(con);
		Log.info("Logging out of BH");
		bhLogout.logout();
	}

	private synchronized void writeCSVAddLine(String rowNumber, String tearSheetName, List<String> entityIDOriginalList,
			Integer noOfTSFound, String addedByUser, Integer entityIDOriginalCount, Integer entityIDFoundInTSCount,
			List<Integer> entityIDNotFoundInTSList, String result, String comments) throws IOException {

		StringBuilder line = new StringBuilder();
		line.append(rowNumber);
		line.append(",");
		line.append(StringEscapeUtils.escapeCsv(tearSheetName));
		line.append(",");
		if (null != entityIDOriginalList && entityIDOriginalList.size() > 0) {
			StringBuilder csvValue = new StringBuilder();
			for (String entityID : entityIDOriginalList) {
				if (csvValue.length() > 0)
					csvValue.append(", ");
				csvValue.append(entityID);
			}
			line.append(StringEscapeUtils.escapeCsv(csvValue.toString()));
		} else {
			line.append("NA");
		}
		line.append(",");
		if (null != noOfTSFound) {
			line.append(noOfTSFound);
		} else {
			line.append("NA");
		}
		line.append(",");
		if (null != addedByUser) {
			line.append(addedByUser);
		} else {
			line.append("NA");
		}
		line.append(",");
		if (null != entityIDOriginalCount) {
			line.append(entityIDOriginalCount);
		} else {
			line.append("NA");
		}
		line.append(",");
		if (entityIDFoundInTSCount != null)
			line.append(entityIDFoundInTSCount);
		else
			line.append("NA");
		line.append(",");
		if (null != entityIDNotFoundInTSList && entityIDNotFoundInTSList.size() > 0) {
			StringBuilder csvValue = new StringBuilder();
			for (int entityID : entityIDNotFoundInTSList) {
				if (csvValue.length() > 0)
					csvValue.append(", ");
				csvValue.append(entityID);
			}
			line.append(StringEscapeUtils.escapeCsv(csvValue.toString()));
		} else {
			line.append("NA");
		}
		line.append(",");
		line.append(result);

		line.append(",");
		if (null == comments)
			comments = " ";
		line.append(StringEscapeUtils.escapeCsv(comments));
		CommonUtils.writeCSVFile(line.toString(), opCSVFileName);
	}

	private synchronized void writeCSVHeader() throws IOException {
		CommonUtils.writeCSVFile(opColumnHeaderAddNames, opCSVFileName);
	}
}
