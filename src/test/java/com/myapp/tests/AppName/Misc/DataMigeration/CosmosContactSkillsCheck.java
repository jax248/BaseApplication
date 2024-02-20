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
import com.myapp.restapi.AppName.Search.SearchClientContact;

public class CosmosContactSkillsCheck extends BaseDMScript {

	private static String query = null;

	@DataProvider(name = "cosmosDP", parallel = true)
	public Object[][] cosmosDP() throws Exception {

		query = "Select Contact_ID,ORG_UNIT_NAME from (Select RowNum as Row_Number, sysadm.fo_Contact.Contact_ID, sysadm.ORG_UNIT_PARENT_CHILD.ORG_UNIT_NAME from sysadm.fo_Contact Inner Join sysadm.fo_Contact_skill on sysadm.FO_Contact.Contact_Id = sysadm.fo_Contact_skill.Contact_ID Inner Join sysadm.fo_Skill on Sysadm.fo_Contact_skill.Description = SYSADM.FO_SKILL.Description Inner Join SYSADM.ORG_UNIT_PARENT_CHILD on SYSADM.ORG_UNIT_PARENT_CHILD.ORG_UNIT_ID = sysadm.fo_contact.org_unit_ID Where sysadm.fo_Contact.org_unit_ID in ("
				+ officeIDsInCSV + ") and fo_Contact_skill.IS_ACTIVE = 1 and fo_Contact_skill.IS_DELETED = 0 and ";

		if (isComapreIgnoreCase)
			query = query + "UPPER(SYSADM.FO_SKILL.DESCRIPTION)=UPPER(?)";
		else
			query = query + "SYSADM.FO_SKILL.DESCRIPTION=?";

		query = query + ") where Row_Number between " + sqlStartRowNumber + " and " + sqlEndRowNumber
				+ " GROUP BY Contact_ID,ORG_UNIT_NAME";
		Log.info("Prepared Statement Query : " + query);

		Log.info("Loading Excel at location : " + excelFilePath);
		ExcelReader excelHandler = new ExcelReader(excelFilePath);

		String sheetName = "Skills - Skills (ALL)";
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

	@Test(groups = { "cosmos.contact.skills.dm.testing.rest" }, dataProvider = "cosmosDP")
	public void cosmosContactSkillMigration(String bhSkill, String cosmosSkill) throws Exception {

		String TestCaseName = "Cosmos Contact Skill Data Migration Test. Cosmos Skills [" + cosmosSkill
				+ "] , BH Skill [" + bhSkill + "]";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		String contactIDList = "";
		String executionStatus = "Fail";
		String comments = "";

		if (null != bhSkill && !bhSkill.isEmpty()) {

			boolean isException = false;
			PreparedStatement stmt = null;
			ResultSet rs = null;
			try {
				stmt = con.prepareStatement(query);
				stmt.setString(1, cosmosSkill);
				rs = stmt.executeQuery();
				while (rs.next()) {
					contactIDList += rs.getString(1) + "|";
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

			cReporter.info("Query : " + query.replace("?", "'" + cosmosSkill + "'"));

			if (null != contactIDList && !contactIDList.isEmpty()) {

				if (contactIDList.contains("|")) {
					contactIDList = contactIDList.substring(0, contactIDList.length() - 1);
				}
				cReporter.info("Contact ID for Skill '" + cosmosSkill + "' : " + contactIDList);

				String[] contactArray = contactIDList.split("\\|");

				executionStatus = "FAIL";
				comments = "Contact not found in BH";
				OuterFor: for (String cosmosContactID : contactArray) {
					SearchClientContact contact = new SearchClientContact(restCon);
					contact.loadContactFromExternalID(cosmosContactID);
					List<String> contactNameList = contact.getContactName();
					if (null != contactNameList) {
						cReporter.info("Checking Contact Name(s) : " + Arrays.toString(contactNameList.toArray()));

						List<String> skillDetails = contact.getContactAllSkills();
						if (null == skillDetails || skillDetails.isEmpty()) {
							executionStatus = "FAIL";
							comments = "Skills not found in BH!";
						} else {
							for (String skill : skillDetails) {

								cReporter.info("Checking Contact Skill in BH : " + skill);

								if (isComapreIgnoreCase) {
									if (skill.equals(bhSkill)) {
										executionStatus = "PASS";
										comments = "";
										contactIDList = cosmosContactID;
										break OuterFor;
									}
								} else {
									if (skill.equals(bhSkill)) {
										executionStatus = "PASS";
										comments = "";
										contactIDList = cosmosContactID;
										break OuterFor;
									}
								}
							}

							executionStatus = "FAIL";
							comments = "Skills not matched. Skills found in BH : "
									+ Arrays.toString(skillDetails.toArray());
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
			cReporter.info("BH Skill is empty or null in input Excel");
			executionStatus = "SKIP";
			comments = "BH Skill is empty or null in input Excel";
		}

		String line = cosmosSkill + "," + bhSkill + "," + contactIDList + "," + executionStatus + "," + comments;
		writeCSVLine(line);

		int cellNo = 0;

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();
		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();

		cellData.put(cosmosSkill, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(bhSkill, normalCellStyle);
		rowData.put(cellNo++, cellData);

		cellData = new LinkedHashMap<>();
		cellData.put(contactIDList, normalCellStyle);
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
		String lColumnHeaderNames = "Cosmos Skills,Bullhorn Skills,Cosmos ID (Contact ID),Result,Comments";
		String lOutputFileName = "Contact_SKILL_SEARCH_Ouput";
		String lSheetName = "Output";

		setOutputDetails(lColumnHeaderNames, lOutputFileName, lSheetName);
	}
}
