package com.myapp.tests.AppName.Misc.DataMigeration;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.myapp.libraries.CommonUtils;
import com.myapp.libraries.ExcelReader;
import com.myapp.reporter.Log;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.AppName.Search.SearchCandidate;

public class CosmosCandidateEduDegreeCheck extends BaseDMScript {

	private static String query = null;

	@DataProvider(name = "cosmosDP", parallel = true)
	public Object[][] cosmosDP() throws Exception {

		query = "Select Candidate_ID from (Select RowNum as Row_Number, sysadm.fo_candidate.Candidate_ID from SYSADM.FO_CANDIDATE inner join SYSADM.FO_CANDIDATE_EDUCATION on SYSADM.FO_CANDIDATE.CANDIDATE_ID = SYSADM.FO_CANDIDATE_EDUCATION.CANDIDATE_ID where sysadm.fo_Candidate.org_unit_ID in ("
				+ officeIDsInCSV
				+ ") and SYSADM.FO_CANDIDATE_EDUCATION.IS_DELETED = 0 and SYSADM.FO_CANDIDATE_EDUCATION.IS_ACTIVE = 1 and SYSADM.FO_CANDIDATE.IS_ACTIVE=1 and SYSADM.FO_CANDIDATE.IS_DELETED=0 and ";

		if (isComapreIgnoreCase)
			query = query + "UPPER(SYSADM.FO_CANDIDATE_EDUCATION.DEGREE)=UPPER(?)";
		else
			query = query + "SYSADM.FO_CANDIDATE_EDUCATION.DEGREE=?";

		query = query + ") where Row_Number between " + sqlStartRowNumber + " and " + sqlEndRowNumber
				+ " GROUP BY Candidate_ID";
		Log.info("Prepared Statement Query : " + query);

		Log.info("Loading Excel at location : " + excelFilePath);
		ExcelReader excelHandler = new ExcelReader(excelFilePath);

		String sheetName = "Degree - Degree";
		Log.info("Fetching data from Excel Sheet with name : " + sheetName);
		excelHandler.setSheet(sheetName);

		int startRow = 1;
		int endRow = excelHandler.getLastRowCount();
		endRow--;

		Log.info("No of Data Rows in Excel : " + endRow);

		int noOfRows = endRow - startRow + 1;

		Log.info("Start Row : " + startRow);
		Log.info("End Row : " + endRow);

		Object[][] returnObj = new Object[noOfRows][2];

		for (int dataRow = 0; dataRow < noOfRows; dataRow++) {
			Log.info("[" + (dataRow + 1) + "] Getting excel data for row : " + (startRow + dataRow));
			String bhData = excelHandler.getCellData(startRow + dataRow, 1);
			String cosmosData = excelHandler.getCellData(startRow + dataRow, 0);

			if (null != bhData) {
				bhData = CommonUtils.sanitizeString(bhData);
			}

			if (null != cosmosData) {
				cosmosData = CommonUtils.sanitizeString(cosmosData);
			}

			returnObj[dataRow][0] = bhData;
			returnObj[dataRow][1] = cosmosData;
		}

		return returnObj;
	}

	@Test(groups = { "cosmos.candidate.edu.degree.dm.testing.rest" }, dataProvider = "cosmosDP")
	public void cosmosCandiadteEducationMigration(String bhEduDegree, String cosmosEduDegree) throws Exception {

		String TestCaseName = "Cosmos Candidate Edu Degree Data Migration Test. Cosmos Edu Degree [" + cosmosEduDegree
				+ "] , BH Edu Degree [" + bhEduDegree + "]";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		String candidateIDList = "";
		String executionStatus = "Fail";
		String comments = "";

		if (null != bhEduDegree && !bhEduDegree.isEmpty()) {

			boolean isException = false;
			PreparedStatement stmt = null;
			ResultSet rs = null;
			try {
				stmt = con.prepareStatement(query);
				stmt.setString(1, cosmosEduDegree);
				rs = stmt.executeQuery();
				while (rs.next()) {
					candidateIDList += rs.getString(1) + "|";
				}
			} catch (SQLException e) {
				Log.error(e.getMessage(), e);
				isException = true;
			} finally {
				if (null != rs)
					rs.close();

				if (null != stmt)
					stmt.close();
			}

			cReporter.info("Query : " + query.replace("?", "'" + cosmosEduDegree + "'"));

			if (null != candidateIDList && !candidateIDList.isEmpty()) {

				if (candidateIDList.contains("|")) {
					candidateIDList = candidateIDList.substring(0, candidateIDList.length() - 1);
				}
				cReporter.info("Candidate ID for Edu Degree '" + cosmosEduDegree + "' : " + candidateIDList);

				String[] candidateArray = candidateIDList.split("\\|");

				executionStatus = "FAIL";
				comments = "Candidate not found in BH";
				OuterFor: for (String cosmosCandidateID : candidateArray) {
					SearchCandidate candidate = new SearchCandidate(restCon);
					candidate.loadCandidateFromExternalID(cosmosCandidateID);
					List<String> candidateName = candidate.getCandidateName();
					if (null != candidateName) {
						cReporter.info("Checking Candidate Name : " + Arrays.toString(candidateName.toArray()));

						List<String> eduDegreeDetails = candidate.getCandidateEduDegree();
						if (null == eduDegreeDetails || eduDegreeDetails.isEmpty()) {
							executionStatus = "FAIL";
							comments = "Edu Degree not found in BH!";
						} else {
							for (String eduDegree : eduDegreeDetails) {

								cReporter.info("Checking Candidate Edu Degree in BH : " + eduDegree);

								if (isComapreIgnoreCase) {
									if (eduDegree.equals(bhEduDegree)) {
										executionStatus = "PASS";
										comments = "";
										candidateIDList = cosmosCandidateID;
										break OuterFor;
									}
								} else {
									if (eduDegree.equals(bhEduDegree)) {
										executionStatus = "PASS";
										comments = "";
										candidateIDList = cosmosCandidateID;
										break OuterFor;
									}
								}
							}

							executionStatus = "FAIL";
							comments = "Edu Degree not matched. Edu Degree found in BH : "
									+ Arrays.toString(eduDegreeDetails.toArray());
							break OuterFor;
						}
					}
				}
			} else {
				if (isException) {
					executionStatus = "FAIL";
					comments = "Exception while getting data from DB. See logs for details.";
				} else {
					executionStatus = "SKIP";
					comments = "SQL query returned no data!";
				}
			}
		} else {
			cReporter.info("BH Edu Degree is empty or null in input Excel");
			executionStatus = "SKIP";
			comments = "BH Edu Degree is empty or null in input Excel";
		}

		String line = cosmosEduDegree + "," + bhEduDegree + "," + candidateIDList + "," + executionStatus + ","
				+ comments;
		writeCSVLine(line);

		int cellNo = 0;

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();
		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();

		cellData.put(cosmosEduDegree, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(bhEduDegree, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(candidateIDList, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(executionStatus, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(comments, normalCellStyle);
		rowData.put(cellNo++, cellData);

		writeExcelData(rowData);

		if (executionStatus.equalsIgnoreCase("PASS")) {
			cReporter.pass("Skills matched - Passed");
		} else if (executionStatus.equalsIgnoreCase("SKIP")) {
			cReporter.skip(comments + " - Skipped", true);
		} else {
			cReporter.fail(comments + " - Failed", true);
		}
	}

	@BeforeSuite(alwaysRun = true)
	public void setUpOuputParams() throws Exception {

		Log.info("Setting test specific parameters");
		String lColumnHeaderNames = "Cosmos Edu Degree,Bullhorn Edu Degree,Cosmos ID (Candidate ID),Result,Comments";
		String lOutputFileName = "Candidate_EDU_DEGREE_SEARCH_Ouput";
		String lSheetName = "Output";

		setOutputDetails(lColumnHeaderNames, lOutputFileName, lSheetName);
	}
}
