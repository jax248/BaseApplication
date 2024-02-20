package com.myapp.restapi.AppName.Create;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.libraries.TestDataGenerator;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;
import com.myapp.restapi.AppName.Search.SearchClientContact;
import com.myapp.restapi.AppName.Search.SearchClientCorporation;
import com.myapp.restapi.AppName.Search.SearchCorporateUser;

public class CreateJobOrder extends RestBase {

	private RestConnector con;
	private Map<String, String> requestHeaders;
	private String entityURL;

	public CreateJobOrder(RestConnector con) {

		this.con = con;
		entityURL = buildEntityUrl("JobOrder");
		Log.info("Create Job Order Entity URL : " + entityURL);
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public String createJobOrder(String country, String title, String clientContactID, String clientCorporationID,
			String ownerID, String reportToClientContactID, String responseUserID, String categoryID, String status)
			throws Exception {

		// Client Contact details by ID
		JsonObject clientContactJsonObject = new JsonObject();

		SearchClientContact contact = new SearchClientContact(con);
		contact.loadContactFromBHID(clientContactID);
		List<String> contactFirstNameList = contact.getContactFirstName();
		List<String> contactLastNameList = contact.getContactLastName();
		if (contactFirstNameList == null || contactFirstNameList.isEmpty() || contactLastNameList == null
				|| contactLastNameList.isEmpty()) {
			throw new Exception("Client Contact first name or last name not found");
		}

		String contactFirstName = contactFirstNameList.get(0);
		String contactLastName = contactLastNameList.get(0);

		clientContactJsonObject.addProperty("id", clientContactID);
		clientContactJsonObject.addProperty("firstName", contactFirstName);
		clientContactJsonObject.addProperty("lastName", contactLastName);

		// Client Corporation details by ID
		JsonObject clientCorporationJsonObject = new JsonObject();

		SearchClientCorporation clientCorporation = new SearchClientCorporation(con);
		clientCorporation.loadClientCorporationFromBHID(clientCorporationID);
		List<String> clientCorporationNameList = clientCorporation.getClientCorporationName();
		if (clientCorporationNameList == null || clientCorporationNameList.isEmpty()) {
			throw new Exception("Client Corporation name not found");
		}

		String clientCorporationName = clientCorporationNameList.get(0);

		clientCorporationJsonObject.addProperty("id", clientCorporationID);
		clientCorporationJsonObject.addProperty("name", clientCorporationName);

		// Owner details by ID
		JsonObject ownerJsonObject = new JsonObject();

		SearchCorporateUser corporateUser = new SearchCorporateUser(con);
		corporateUser.loadCorporateUserFromBHID(ownerID);
		List<String> corporateUserFirstNameList = contact.getContactFirstName();
		List<String> corporateUserLastNameList = contact.getContactLastName();
		if (corporateUserFirstNameList == null || corporateUserFirstNameList.isEmpty()
				|| corporateUserLastNameList == null || corporateUserLastNameList.isEmpty()) {
			throw new Exception("Corporate User first name or last name not found");
		}

		String corporateUserFirstName = corporateUserFirstNameList.get(0);
		String corporateUserLastName = corporateUserLastNameList.get(0);

		ownerJsonObject.addProperty("id", ownerID);
		ownerJsonObject.addProperty("firstName", corporateUserFirstName);
		ownerJsonObject.addProperty("lastName", corporateUserLastName);

		// Report To Client Contact details by ID
		JsonObject reportToClientContactJsonObject = new JsonObject();

		contact = new SearchClientContact(con);
		contact.loadContactFromBHID(reportToClientContactID);
		contactFirstNameList = contact.getContactFirstName();
		contactLastNameList = contact.getContactLastName();
		if (contactFirstNameList == null || contactFirstNameList.isEmpty() || contactLastNameList == null
				|| contactLastNameList.isEmpty()) {
			throw new Exception("Report to Client Contact first name or last name not found");
		}

		contactFirstName = contactFirstNameList.get(0);
		contactLastName = contactLastNameList.get(0);

		reportToClientContactJsonObject.addProperty("id", reportToClientContactID);
		reportToClientContactJsonObject.addProperty("firstName", contactFirstName);
		reportToClientContactJsonObject.addProperty("lastName", contactLastName);

		// Response User details by ID
		JsonObject responseUserJsonObject = new JsonObject();

		corporateUser = new SearchCorporateUser(con);
		corporateUser.loadCorporateUserFromBHID(responseUserID);
		corporateUserFirstNameList = contact.getContactFirstName();
		corporateUserLastNameList = contact.getContactLastName();
		if (corporateUserFirstNameList == null || corporateUserFirstNameList.isEmpty()
				|| corporateUserLastNameList == null || corporateUserLastNameList.isEmpty()) {
			throw new Exception("Corporate User first name or last name not found");
		}

		corporateUserFirstName = corporateUserFirstNameList.get(0);
		corporateUserLastName = corporateUserLastNameList.get(0);

		responseUserJsonObject.addProperty("id", responseUserID);
		responseUserJsonObject.addProperty("firstName", corporateUserFirstName);
		responseUserJsonObject.addProperty("lastName", corporateUserLastName);

		if (null == title) {
			TestDataGenerator tdGen = new TestDataGenerator();
			title = "RestAPIJob " + tdGen.getWord(2);
		}

		JsonObject createJobOrderJsonObject = new JsonObject();
		createJobOrderJsonObject.addProperty("title", title);
		createJobOrderJsonObject.add("clientContact", clientContactJsonObject);
		createJobOrderJsonObject.add("clientCorporation", clientCorporationJsonObject);
		createJobOrderJsonObject.add("owner", ownerJsonObject);
		createJobOrderJsonObject.add("reportToClientContact", reportToClientContactJsonObject);
		createJobOrderJsonObject.add("responseUser", responseUserJsonObject);
		createJobOrderJsonObject.addProperty("status", status);

		// Adding country specific default values to order
		JsonObject addressJsonObject = new JsonObject();
		JsonObject branchJsonObject = new JsonObject();

		switch (country.toLowerCase()) {
		case "canada":
		case "ca":

			addressJsonObject.addProperty("address1", "401 BAY STREET");
			addressJsonObject.addProperty("city", "TORONTO");
			addressJsonObject.addProperty("state", "ON");
			addressJsonObject.addProperty("zip", "A1A 1A1");
			addressJsonObject.addProperty("countryID", 2216);

			branchJsonObject.addProperty("id", 30019);

			createJobOrderJsonObject.addProperty("jobBoardList", "Adecco Canada");
			createJobOrderJsonObject.addProperty("customTextBlock3", "16169671");
			createJobOrderJsonObject.addProperty("customTextBlock4", "026501 Toronto Downtown ON");
			break;

		default:
			throw new Exception("Switch case statement not implemented for Country value : " + country);
		}

		createJobOrderJsonObject.add("address", addressJsonObject);
		createJobOrderJsonObject.add("branch", branchJsonObject);
		createJobOrderJsonObject.addProperty("clientBillRate", 77);
		createJobOrderJsonObject.addProperty("customDate1", 157816800000l);
		createJobOrderJsonObject.addProperty("customInt3", 10);
		createJobOrderJsonObject.addProperty("customText1", "12542792");
		createJobOrderJsonObject.addProperty("dateEnd", 1577336400000l);
		createJobOrderJsonObject.addProperty("description", "Test Description");
		createJobOrderJsonObject.addProperty("payRate", 70);
		createJobOrderJsonObject.addProperty("numOpenings", 10);
		createJobOrderJsonObject.addProperty("startDate", 1574744400000l);
		createJobOrderJsonObject.addProperty("status", status);
		createJobOrderJsonObject.addProperty("externalCategoryID", 0);
		createJobOrderJsonObject.addProperty("billRateCategoryID", 0);
		createJobOrderJsonObject.addProperty("customText8", "1123");
		createJobOrderJsonObject.addProperty("customText20", "Researcher");
		createJobOrderJsonObject.addProperty("source", "1");
		createJobOrderJsonObject.addProperty("publicDescription", "Job created using BH Rest APIs");

		StringEntity dataJsonSE = new StringEntity(createJobOrderJsonObject.toString());
		HttpResponse serverResponse = con.httpPut(entityURL, dataJsonSE, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to create Job/Order");

		String jobOrderID = validateResponse(serverResponse);
		if (null == jobOrderID || jobOrderID.isEmpty()) {
			throw new Exception("Not able to create Job/Order. Job/Order ID string not found.");
		}

		// Add Category
		if (!addCategoryToJob(jobOrderID, categoryID)) {
			throw new Exception("Not able to add category to Job/Order. Job/Order ID : " + jobOrderID
					+ ", Category ID : " + categoryID);
		}

		return jobOrderID;
	}

	private boolean addCategoryToJob(String jobID, String categoryID) throws Exception {

		String categoriesURL = entityURL + "/" + jobID + "/categories/" + categoryID;

		HttpResponse serverResponse = con.httpPut(categoriesURL, null, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to add categories to Job/Order");

		String jobOrderID = validateResponse(serverResponse);
		if (null == jobOrderID || jobOrderID.isEmpty()) {
			throw new Exception("Not able to add categories to Job/Order. Job/Order ID string not found.");
		}

		return true;
	}

	private String validateResponse(HttpResponse serverResponse) throws Exception {

		JsonObject responseJsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();
		JsonElement jobOrderIDElement = responseJsonObject.get("changedEntityId");

		JsonElement messageElement = responseJsonObject.get("messages");
		if (null != messageElement && !messageElement.isJsonNull()) {

			String warningMessageString = null;
			JsonArray messageArray = messageElement.getAsJsonArray();
			for (JsonElement nthMessageElement : messageArray) {
				JsonElement detailMessageElement = nthMessageElement.getAsJsonObject().get("detailMessage");
				if (null != detailMessageElement && !detailMessageElement.isJsonNull()) {
					String msgString = detailMessageElement.getAsString();
					if (null != warningMessageString && !warningMessageString.isEmpty()) {
						warningMessageString = warningMessageString + "\n\r" + msgString;
					} else {
						warningMessageString = msgString;
					}
				}
			}

			if (null != warningMessageString && !warningMessageString.isEmpty()) {
				Log.warn(warningMessageString);
			}
		}

		if (null == jobOrderIDElement || jobOrderIDElement.isJsonNull()) {
			throw new Exception(
					"Not able to create Job/Order. Job/Order ID element not found : " + responseJsonObject.toString());
		}

		return jobOrderIDElement.getAsString();
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		CreateJobOrder createJobOrder = new CreateJobOrder(con);
		String bhJobID = createJobOrder.createJobOrder("CA", null, "23579370", "430168", "18657943", "23579370",
				"18657943", "2001116", "Accepting Candidates");

		Log.info("Job ID : " + bhJobID);
	}
}
