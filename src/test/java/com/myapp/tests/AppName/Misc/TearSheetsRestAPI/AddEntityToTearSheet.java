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

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.libraries.ExcelReader;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;
import com.myapp.restapi.AppName.Logout;
import com.myapp.restapi.AppName.Add.AddToTearsheet;
import com.myapp.restapi.AppName.Create.CreateTearsheet;
import com.myapp.restapi.AppName.Search.SearchCandidate;
import com.myapp.restapi.AppName.Search.SearchClientContact;
import com.myapp.restapi.AppName.Search.SearchJobOrder;
import com.myapp.restapi.AppName.Search.SearchTearsheet;

public class AddEntityToTearSheet extends BaseAPITest {

	/**
	 * Output details
	 */
	private static String opColumnHeaderAddNames = "Row #,Tear Sheet Name, Original Entity IDs, No of TS Found,Added New?, Excel Entity ID #,Entity ID Searched #,Entity ID Not Searched List,Entity ID Searched Result,Entity ID Added To TS #,Entity ID Not Added To TS List,Entity ID Not Added Result,Overall Result,Comments";
	private static String opCSVAddFileName = "OuputAdd.csv";

	/**
	 * User Inputs
	 */
	private static String ipExcelName = "TearSheetInput.xlsx";

	/**
	 * Internal Use
	 */
	private static Object[][] dataObject = null;
	private static String entityName = null;
	private static boolean isOnlySearchDefault = false;
	private static RestConnector con = null;

	@DataProvider(name = "tearSheetDP", parallel = true)
	public Object[][] tearSheetDP() throws Exception {

		return dataObject;
	}

	@Test(dataProvider = "tearSheetDP")
	public void addEntityToTearSheet(String rowNumber, String tsName, List<String> entityIDOriginalList)
			throws Exception {

		String testCaseName = "Adding " + entityName + " to Tearsheet '" + tsName + "' at row number : " + rowNumber;

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(testCaseName);

		boolean isCreatedNew = false;

		int originalEntityIDCounts = entityIDOriginalList.size();
		Log.info("Original List Size : " + originalEntityIDCounts);

		cReporter.info("Fetching Tearsheet ID based on Name : " + tsName);
		SearchTearsheet tsSearch = new SearchTearsheet(con);
		int totalTSFound = tsSearch.loadTarsheet(null, tsName, null);
		Log.debug("Total TS Found : " + totalTSFound);

		List<Integer> tsIDList = new ArrayList<Integer>();
		if (totalTSFound < 1) {
			if (isOnlySearchDefault) {
				String comments = "No tear sheet found. As only search is permitted, not creating a new one.";
				writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew,
						originalEntityIDCounts, null, null, null, null, null, null, "FAIL", comments);
				cReporter.fail(comments, true);
			} else {
				cReporter.info("Creating new as no tear sheet found by Name : " + tsName);
				isCreatedNew = true;
				CreateTearsheet addTS = new CreateTearsheet(con);
				int tsID = addTS.createNewTearsheet(tsName);
				tsIDList.add(tsID);
			}
		} else if (totalTSFound > 1) {
			String comments = totalTSFound + " tear sheets found by Name : " + tsName;
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					null, null, null, null, null, null, "FAIL", comments);
			cReporter.fail(totalTSFound + " tear sheets found by Name : " + tsName, true);
		} else {
			cReporter.pass("Single tear sheet found with name : " + tsName);

			int tsID = tsSearch.getTearSheetID(0);
			tsIDList.add(tsID);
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
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					entityIDIntList.size(), entityIDNotIntList, null, null, null, null, "FAIL", comments);
			cReporter.fail(comments, true);
		}

		List<JsonObject> entityJSONList = new ArrayList<>();
		switch (entityName.toLowerCase()) {
		case "contacts":
			SearchClientContact contactSearch = new SearchClientContact(con);
			entityJSONList = contactSearch.searchClientContactsByID(entityIDIntList);
			break;
		case "candidates":
			SearchCandidate candiadteSearch = new SearchCandidate(con);
			entityJSONList = candiadteSearch.searchCandidatesByID(entityIDIntList);
			break;
		case "jobs":
		case "orders":
			SearchJobOrder jobOrderSearch = new SearchJobOrder(con);
			entityJSONList = jobOrderSearch.searchJobOrderByID(entityIDIntList);
			break;
		default:
			String comments = "Entity name not matched in Switch Case statement : " + entityName;
			cReporter.fail(comments + " :  - Failed", true);
		}

		Log.info("Searched Json Entity Count : " + entityJSONList.size());
		List<Integer> entityIDSearchedList = new ArrayList<Integer>();
		for (JsonObject entityObj : entityJSONList) {
			JsonElement idElement = entityObj.get("id");
			if (null != idElement && !idElement.isJsonNull()) {
				entityIDSearchedList.add(idElement.getAsInt());
			}
		}

		Log.info("Searched Entity ID Count : " + entityIDSearchedList.size());
		List<Integer> entityIDNotFoundList = new ArrayList<Integer>();
		for (int entityID : entityIDIntList) {
			if (!entityIDSearchedList.contains(entityID)) {
				entityIDNotFoundList.add(entityID);
			}
		}

		String comments = null;
		Log.info("Searched Entity ID Not found Count : " + entityIDNotFoundList.size());
		if (entityIDNotFoundList.size() > 0) {

			if (entityIDSearchedList.size() == 0) {
				comments = "All of the entity IDs are not found in searching.";
				writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew,
						originalEntityIDCounts, entityIDIntList.size(), entityIDNotIntList, entityIDSearchedList.size(),
						entityIDNotFoundList, null, null, "FAIL", comments);
				cReporter.fail(comments + " Original Count : " + originalEntityIDCounts + " and Added Count : "
						+ entityIDSearchedList.size(), true);
			} else {
				comments = "Some of the entity IDs are not found in searching.";
				cReporter.fail(comments);
			}
		}

		AddToTearsheet addTS = new AddToTearsheet(con);
		cReporter.info("Adding data to tear sheets");

		Integer noOfTSUpdatedCount = null;
		switch (entityName.toLowerCase()) {
		case "contacts":
			noOfTSUpdatedCount = addTS.addContactIDsToTearSheet(tsIDList, entityIDSearchedList);
			break;
		case "candidates":
			noOfTSUpdatedCount = addTS.addCandidateIDsToTearSheet(tsIDList, entityIDSearchedList);
			break;
		case "jobs":
		case "orders":
			noOfTSUpdatedCount = addTS.addJobOrderIDsToTearSheet(tsIDList, entityIDSearchedList);
			break;
		default:
			comments = "Entity name not matched in Switch Case statement : " + entityName;
			cReporter.fail(comments + " :  - Failed", true);
		}

		if (tsIDList.size() != noOfTSUpdatedCount) {
			
			if (null != comments)
				comments += "\n";
			
			comments = "Entity IDs not added to all the Tearsheets";
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					entityIDIntList.size(), entityIDNotIntList, entityIDSearchedList.size(), entityIDNotFoundList, null,
					null, "FAIL", comments);
			cReporter.fail(
					comments + " Total TS Count : " + tsIDList.size() + " and Updated TS Count : " + noOfTSUpdatedCount,
					true);
		}

		totalTSFound = tsSearch.loadTarsheet(null, tsName, null);
		if (totalTSFound != 1) {
			if (null != comments)
				comments += "\n";
			comments = "Single tear sheet not found after adding data";
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					entityIDIntList.size(), entityIDNotIntList, entityIDSearchedList.size(), entityIDNotFoundList, null,
					null, "FAIL", comments);
			cReporter.fail(totalTSFound + " tear sheets found by Name : " + tsName, true);
		}

		int entityIDAddedFoundCount = -1;
		List<Integer> entityIDList = new ArrayList<>();
		switch (entityName.toLowerCase()) {
		case "contacts":
			entityIDAddedFoundCount = tsSearch.getContactIDsCount(0);
			entityIDList = tsSearch.getContactIDs(0);
			break;
		case "candidates":
			entityIDAddedFoundCount = tsSearch.getCandidateIDsCount(0);
			entityIDList = tsSearch.getCandidateIDs(0);
			break;
		case "jobs":
		case "orders":
			entityIDAddedFoundCount = tsSearch.getJobOrderIDsCount(0);
			entityIDList = tsSearch.getJobOrderIDs(0);
			break;
		default:
			comments = "Entity name not matched in Switch Case statement : " + entityName;
			cReporter.fail(comments + " :  - Failed", true);
		}

		Log.info("No of Added Entity IDs found : " + entityIDList.size());
		List<Integer> entityIDNotAddedList = new ArrayList<>();
		for (int entityID : entityIDSearchedList) {
			if (!entityIDList.contains(entityID)) {
				entityIDNotAddedList.add(entityID);
			}
		}

		if (entityIDAddedFoundCount != originalEntityIDCounts) {
			if (null != comments)
				comments += "\n";
			if (entityIDNotAddedList.size() > 0)
				comments = "All entity IDs are not added to TS";
			else
				comments = "Data mismatch. Entity counts are not matching but fetched data is matching.";
			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					entityIDIntList.size(), entityIDNotIntList, entityIDSearchedList.size(), entityIDNotFoundList,
					entityIDList.size(), entityIDNotAddedList, "FAIL", comments);
			cReporter.fail(
					comments + ". Searched : " + entityIDSearchedList.size() + ", Added : " + entityIDAddedFoundCount,
					true);
		} else {

			writeCSVAddLine(rowNumber, tsName, entityIDOriginalList, totalTSFound, isCreatedNew, originalEntityIDCounts,
					entityIDIntList.size(), entityIDNotIntList, entityIDSearchedList.size(), entityIDNotFoundList,
					entityIDList.size(), null, "PASS", comments);
			cReporter.pass("All entity IDs added to TS");
		}
	}

	@BeforeClass(alwaysRun = true)
	public void beforeClassSetup() throws Exception {

		Log.info("Validating inputs");
		String cIsOnlySearch = System.getProperty("isOnlySearchDefault");
		if (null != cIsOnlySearch) {
			if (cIsOnlySearch.equalsIgnoreCase("true")) {
				isOnlySearchDefault = true;
			}
		}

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

		CommonUtils.writeCSVFile("User Name," + userName, opCSVAddFileName);
		CommonUtils.writeCSVFile("Password," + password, opCSVAddFileName);
		CommonUtils.writeCSVFile("Entity," + entityName, opCSVAddFileName);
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
			Integer noOfTSFound, boolean isCreatedNew, Integer entityIDOriginalListSize, Integer entityIDIntCount,
			List<String> entityIDNotIntList, Integer entityIDSearchedCount, List<Integer> entityIDNotSearchedList,
			Integer entityIDAddedFoundCount, List<Integer> entityIDNotAddedFoundList, String overallResult,
			String comments) throws IOException {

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
		if (isCreatedNew) {
			line.append("Yes");
		} else {
			line.append("No");
		}

		line.append(",");
		if (null != entityIDOriginalListSize) {
			line.append(entityIDOriginalListSize);
		} else {
			line.append("NA");
		}

		// Convert to Int Result
		line.append(",");
		if (entityIDIntCount != null)
			line.append(entityIDIntCount);
		else
			line.append("NA");
		line.append(",");
		String intConvertResult = "NA";
		if (null != entityIDNotIntList && entityIDNotIntList.size() > 0) {
			StringBuilder csvValue = new StringBuilder();
			for (String entityID : entityIDNotIntList) {
				if (csvValue.length() > 0)
					csvValue.append(", ");
				csvValue.append(entityID);
			}
			line.append(StringEscapeUtils.escapeCsv(csvValue.toString()));
			intConvertResult = "FAIL";
		} else {
			line.append("NA");
			intConvertResult = "PASS";
		}
		line.append(",");
		line.append(intConvertResult);

		// Search Result
		line.append(",");
		if (entityIDSearchedCount != null)
			line.append(entityIDSearchedCount);
		else
			line.append("NA");
		line.append(",");
		String searchResult = "NA";
		if (null != entityIDNotSearchedList && entityIDNotSearchedList.size() > 0) {
			StringBuilder csvValue = new StringBuilder();
			for (int entityID : entityIDNotSearchedList) {
				if (csvValue.length() > 0)
					csvValue.append(", ");
				csvValue.append(entityID);
			}
			line.append(StringEscapeUtils.escapeCsv(csvValue.toString()));
			searchResult = "FAIL";
		} else {
			line.append("NA");
			searchResult = "PASS";
		}
		line.append(",");
		line.append(searchResult);

		// Add Result
		line.append(",");
		if (entityIDAddedFoundCount != null)
			line.append(entityIDAddedFoundCount);
		else
			line.append("NA");
		line.append(",");
		String addResult = "NA";
		if (null != entityIDNotAddedFoundList && entityIDNotAddedFoundList.size() > 0) {
			StringBuilder csvValue = new StringBuilder();
			for (int entityID : entityIDNotAddedFoundList) {
				if (csvValue.length() > 0)
					csvValue.append(", ");
				csvValue.append(entityID);
			}
			line.append(StringEscapeUtils.escapeCsv(csvValue.toString()));
			addResult = "FAIL";
		} else {
			line.append("NA");
			addResult = "PASS";
		}
		line.append(",");
		line.append(addResult);
		line.append(",");
		line.append(overallResult);

		line.append(",");
		if (null == comments)
			comments = " ";
		line.append(StringEscapeUtils.escapeCsv(comments));
		CommonUtils.writeCSVFile(line.toString(), opCSVAddFileName);
	}

	private synchronized void writeCSVHeader() throws IOException {
		CommonUtils.writeCSVFile(opColumnHeaderAddNames, opCSVAddFileName);
	}
}
