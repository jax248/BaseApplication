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

public class CosmosCandidateCertCheck extends BaseDMScript {

	private static String query = null;

	@DataProvider(name = "cosmosDP", parallel = true)
	public Object[][] cosmosDP() throws Exception {

		query = "Select Candidate_ID from (Select RowNum as Row_Number, SYSADM.FO_Candidate.CANDIDATE_ID from SYSADM.FO_Candidate Inner join SYSADM.FO_CANDIDATE_COMPLIANCE on SYSADM.FO_CANDIDATE_COMPLIANCE.CANDIDATE_ID = SYSADM.FO_Candidate.CANDIDATE_ID Inner Join SYSADM.FO_COMPLIANCE_ITEM on SYSADM.FO_COMPLIANCE_ITEM.COMPLIANCE_ITEM_ID = SYSADM.FO_CANDIDATE_COMPLIANCE.COMPLIANCE_ITEM_ID Inner Join SYSADM.FO_COMPLIANCE_CATEGORY on SYSADM.FO_COMPLIANCE_CATEGORY.COMPLIANCE_CATEGORY_ID = SYSADM.FO_COMPLIANCE_ITEM.COMPLIANCE_CATEGORY_ID where SYSADM.FO_Candidate.ORG_UNIT_ID in ("
				+ officeIDsInCSV
				+ ") and SYSADM.FO_CANDIDATE_COMPLIANCE.IS_CURRENT = 1 and SYSADM.FO_CANDIDATE_COMPLIANCE.IS_DELETED = 0 and ";

		if (isComapreIgnoreCase)
			query = query + "UPPER(SYSADM.FO_COMPLIANCE_ITEM.DESCRIPTION)=UPPER(?)";
		else
			query = query + "SYSADM.FO_COMPLIANCE_ITEM.DESCRIPTION=?";

		query = query + ") where Row_Number between " + sqlStartRowNumber + " and " + sqlEndRowNumber
				+ " GROUP BY Candidate_ID";
		Log.info("Prepared Statement Query : " + query);

		Log.info("Loading Excel at location : " + excelFilePath);
		ExcelReader excelHandler = new ExcelReader(excelFilePath);

		String sheetName = "Certs - Certs (ALL)";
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

	@Test(groups = { "cosmos.candidate.certification.dm.testing.rest" }, dataProvider = "cosmosDP")
	public void cosmosCandidateCertMigration(String bhCert, String cosmosCert) throws Exception {

		String TestCaseName = "Cosmos Candidate Certification Data Migration Test. Cosmos Certification [" + cosmosCert
				+ "] , BH Certification [" + bhCert + "]";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		String candidateIDList = "";
		String executionStatus = "Fail";
		String comments = "";

		if (null != bhCert && !bhCert.isEmpty()) {

			boolean isException = false;
			PreparedStatement stmt = null;
			ResultSet rs = null;
			try {
				stmt = con.prepareStatement(query);
				stmt.setString(1, cosmosCert);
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

			cReporter.info("Query : " + query.replace("?", "'" + cosmosCert + "'"));

			if (null != candidateIDList && !candidateIDList.isEmpty()) {

				if (candidateIDList.contains("|")) {
					candidateIDList = candidateIDList.substring(0, candidateIDList.length() - 1);
				}
				cReporter.info("Candidate ID for Certification '" + cosmosCert + "' : " + candidateIDList);

				String[] candidateArray = candidateIDList.split("\\|");

				executionStatus = "FAIL";
				comments = "Candidate not found in BH";
				OuterFor: for (String cosmosCandidateID : candidateArray) {
					SearchCandidate candidate = new SearchCandidate(restCon);
					candidate.loadCandidateFromExternalID(cosmosCandidateID);
					List<String> candidateName = candidate.getCandidateName();
					if (null != candidateName) {
						cReporter.info("Checking Candidate Name : " + Arrays.toString(candidateName.toArray()));

						List<String> certDetails = candidate.getCandidateCertifications();
						if (null == certDetails || certDetails.isEmpty()) {
							executionStatus = "FAIL";
							comments = "Certification not found in BH!";
						} else {
							for (String certificate : certDetails) {

								cReporter.info("Checking Candidate Certification in BH : " + certificate);

								if (isComapreIgnoreCase) {
									if (certificate.equalsIgnoreCase(bhCert)) {
										executionStatus = "PASS";
										comments = "";
										candidateIDList = cosmosCandidateID;
										break OuterFor;
									}
								} else {
									if (certificate.equals(bhCert)) {
										executionStatus = "PASS";
										comments = "";
										candidateIDList = cosmosCandidateID;
										break OuterFor;
									}
								}
							}

							executionStatus = "FAIL";
							comments = "Certification not matched. Certification found in BH : "
									+ Arrays.toString(certDetails.toArray());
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
			cReporter.info("BH Certification is empty or null in input Excel");
			executionStatus = "SKIP";
			comments = "BH Certification is empty or null in input Excel";
		}

		String line = cosmosCert + "," + bhCert + "," + candidateIDList + "," + executionStatus + "," + comments;
		writeCSVLine(line);

		int cellNo = 0;

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();
		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();

		cellData.put(cosmosCert, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(bhCert, normalCellStyle);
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
		String lColumnHeaderNames = "Cosmos Certificate,Bullhorn Certificate,Cosmos ID (Candidate ID),Result,Comments";
		String lOutputFileName = "Candidate_CERT_SEARCH_Ouput";
		String lSheetName = "Output";

		setOutputDetails(lColumnHeaderNames, lOutputFileName, lSheetName);
	}
}
