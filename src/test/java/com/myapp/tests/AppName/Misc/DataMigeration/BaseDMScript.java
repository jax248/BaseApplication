package com.myapp.tests.AppName.Misc.DataMigeration;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.libraries.ExcelWriter;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;

public class BaseDMScript extends BaseAPITest {

	private static String columnHeaderNames = "Kindly set in @BeforeClass of your test class!";
	private static String opCSVFileName = "Ouput.csv";
	private static String opExcelFileName = "Ouput.xlsx";
	private static String sheetName = "Output";

	protected static ExcelWriter excelWriter = null;
	protected static Map<Integer, Map<Integer, Map<Object, XSSFCellStyle>>> excelData = null;
	protected static List<Integer> autoSizeColumnList = null;
	protected static XSSFCellStyle normalCellStyle = null;
	protected static boolean isComapreIgnoreCase = false;
	protected static int sqlEndRowNumber = 1;
	protected static int sqlStartRowNumber = 5;
	protected static int rowNo = 0;
	protected static Connection con;
	protected static RestConnector restCon;

	/**
	 * User Inputs
	 */
	protected static String ipExcelName = "Input.xlsx";
	protected static String userName = null;
	protected static String password = null;
	protected static String officeIDsInCSV = null;// 17831
	protected static String excelFilePath = null;

	protected void setOutputDetails(String lColumnHeaderNames, String lOutputFileName, String lSheetName) {
		columnHeaderNames = lColumnHeaderNames;
		opCSVFileName = lOutputFileName + ".csv";
		opExcelFileName = lOutputFileName + ".xlsx";
		sheetName = lSheetName;
	}

	@BeforeClass(alwaysRun = true)
	public void setUpExcelParam() throws Exception {

		Log.info("Validating inputs");
		userName = System.getProperty("RestUserName");
		password = System.getProperty("RestPassword");
		officeIDsInCSV = System.getProperty("OfficeIDs");

		if (userName == null || userName.isEmpty()) {
			throw new Exception("User name not found : " + userName);
		}

		if (password == null || password.isEmpty()) {
			throw new Exception("Password not found : " + password);
		}

		if (officeIDsInCSV == null || officeIDsInCSV.isEmpty()) {
			throw new Exception("Office ID(s) not found : " + officeIDsInCSV);
		}

		String sqlEndRowNumberString = System.getProperty("SQLEndRowNumber");
		String sqlStartRowNumberString = System.getProperty("SQLStartRowNumber");

		if (null == sqlStartRowNumberString || sqlStartRowNumberString.isEmpty()) {
			sqlStartRowNumberString = "1";
		}
		if (null == sqlEndRowNumberString || sqlEndRowNumberString.isEmpty()) {
			sqlEndRowNumberString = "5";
		}

		String isComapreIgnoreCaseString = System.getProperty("ComapreIgnoreCase");
		if (null != isComapreIgnoreCaseString && isComapreIgnoreCaseString.equalsIgnoreCase("yes"))
			isComapreIgnoreCase = true;

		sqlEndRowNumber = Integer.parseInt(sqlEndRowNumberString);
		sqlStartRowNumber = Integer.parseInt(sqlStartRowNumberString);

		excelFilePath = Global.WorkspaceFolderPath + File.separator + ipExcelName;
		File file = new File(excelFilePath);
		if (file.exists()) {
			excelFilePath = file.getCanonicalPath();
		} else {
			excelFilePath = CommonUtils.getCanonicalPath("data_migration/" + ipExcelName);
			file = new File(excelFilePath);
			if (file.exists()) {
				excelFilePath = file.getCanonicalPath();
			} else {
				throw new Exception("Excel file not found at path : " + excelFilePath);
			}
		}

		Log.info("Setting up excel prameters");
		String excelFileNamePath = System.getProperty("output.directory") + File.separator + opExcelFileName;
		excelWriter = new ExcelWriter(excelFileNamePath);

		Color fontBlackColor = new Color(0, 0, 0);
		XSSFColor xssfFontBlackColor = new XSSFColor(fontBlackColor, null);

		normalCellStyle = excelWriter.getNormalCellStyle("Calibri", (short) 11, xssfFontBlackColor, false);

		excelData = new LinkedHashMap<>();

		autoSizeColumnList = new ArrayList<>();
		autoSizeColumnList.add(1);
		autoSizeColumnList.add(2);
		autoSizeColumnList.add(3);
		autoSizeColumnList.add(4);
		autoSizeColumnList.add(5);
		autoSizeColumnList.add(6);

		writeCSVHeader();
		writeExcelHeader();

		String dbURL = globalProperties.getString("database_url");
		String dbUsername = globalProperties.getString("database_username");
		String dbPassword = globalProperties.getString("database_password");

		Log.debug("Connecting to DB with following details :\nDB URL : " + dbURL + "\nUser Name : " + dbUsername
				+ "\nPassword : " + dbPassword);
		Class.forName("oracle.jdbc.driver.OracleDriver");
		con = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
		Log.info("Connected to DB");

		restCon = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(restCon);
		bhLogin.loginToBH(userName, password);
	}

	@AfterClass(alwaysRun = true)
	public void writeExcelFile() throws SQLException {

		if (null != con)
			con.close();

		Log.info("Writing excel");
		excelWriter.writeNewExcelSheet(sheetName, excelData, autoSizeColumnList, true);
	}

	protected synchronized void writeExcelHeader() {

		Color fontDarkBlueColor = new Color(0, 0, 128);
		XSSFColor xssfFontDarkBlueColor = new XSSFColor(fontDarkBlueColor, null);

		Color backgroundGrayishColor = new Color(150, 150, 150);
		XSSFColor xssfBackgroundGrayishColor = new XSSFColor(backgroundGrayishColor, null);

		XSSFCellStyle headerCellStyle = excelWriter.getNormalCenterCellStyle("Arial", (short) 9, true,
				xssfFontDarkBlueColor, xssfBackgroundGrayishColor);

		Map<Integer, Map<Object, XSSFCellStyle>> rowData = new LinkedHashMap<>();

		Map<Object, XSSFCellStyle> cellData = new LinkedHashMap<>();
		int cellNo = 0;

		String[] headerArray = columnHeaderNames.split(",");

		for (String str : headerArray) {
			cellData = new LinkedHashMap<>();
			cellData.put(str, headerCellStyle);
			rowData.put(cellNo++, cellData);
		}

		writeExcelData(rowData);
	}

	protected synchronized void writeExcelData(Map<Integer, Map<Object, XSSFCellStyle>> rowData) {
		excelData.put(rowNo++, rowData);
	}

	protected synchronized void writeCSVLine(String line) throws IOException {
		CommonUtils.writeCSVFile(line, opCSVFileName);
	}

	protected synchronized void writeCSVHeader() throws IOException {
		CommonUtils.writeCSVFile(columnHeaderNames, opCSVFileName);
	}

}
