package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchJobPosting extends RestBase {

	private RestConnector con;
	private Map<String, String> requestHeaders;

	private String system;

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

	}

	public SearchJobPosting(RestConnector con, String country) throws Exception {

		this.con = con;
		switch (country.toLowerCase()) {
		case "ca":
		case "canada":
			system = "Bullhorn_GS_QA";
			break;

		default:
			throw new Exception("Switch case implementation not found for Country : " + country);
		}

		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public String publishJob(String jobID, String jobTitle, String jobBoardName) throws Exception {

		JsonObject saveJobPublishingJsonData = saveJobPosting(jobID, jobTitle);
		String userID = saveJobPublishingJsonData.get("ownerID").getAsString();

		int jobPostingID = saveJobPublishingJsonData.get("id").getAsInt();
		String jobSiteID = saveJobPublishingJsonData.get("siteId").getAsString();

		Log.info("Publishing Job with publishing ID " + jobPostingID);

		int jobBoardID = 0;
		switch (jobBoardName.toLowerCase()) {
		case "adecco ca":
		case "adeccoca":
			jobBoardID = 3690;
			break;

		default:
			throw new Exception("Job Board Name to Job Board ID switch case implementation not found");
		}

		String jobPublishingStatus = null;

		JsonObject jobPublishingJsonData = jobPublishing(jobPostingID, new int[] { jobBoardID });
		JsonArray jobPublishingJsonArray = jobPublishingJsonData.get("data").getAsJsonArray();

		for (JsonElement jobPublishingJsonElement : jobPublishingJsonArray) {

			JsonObject jobPublishingJsonObject = jobPublishingJsonElement.getAsJsonObject();
			int cJobBoardID = jobPublishingJsonObject.get("jobBoardId").getAsInt();
			if (cJobBoardID == jobBoardID) {
				jobPublishingStatus = jobPublishingJsonObject.get("status").getAsString();
			}
		}

		if (jobPublishingStatus.equalsIgnoreCase("Published")) {

			Log.info("Job Published. Site ID : " + jobSiteID);
			return jobSiteID;
		} else if (jobPublishingStatus.equalsIgnoreCase("Pending Published")) {

			Log.info("Waiting for Job to Publish. Site ID : " + jobSiteID);
			// Now wait for status to become published
			int maxWaitTimerInSec = 300;
			int currentTimer = 0;
			boolean isJobPublished = false;
			while (!isJobPublished && currentTimer < maxWaitTimerInSec) {
				CommonUtils.manualWait(5);
				currentTimer += 5;
				isJobPublished = isJobPublished(jobID, userID);
			}

			if (isJobPublished) {
				Log.info("Job Status changed to Published. Site ID : " + jobSiteID);
				return jobSiteID;
			}
		}

		String errorMsg = jobPublishingJsonData.get("error").getAsString();
		Log.error("Not able to publish Job. There are some errors : " + errorMsg);
		return null;
	}

	private JsonObject saveJobPosting(String jobID, String jobPublishTitle) throws Exception {

		SearchJobOrder jobOrderSearch = new SearchJobOrder(con);
		jobOrderSearch.loadFullJobOrderFromBHID(jobID);

		JsonObject jobJsonData = jobOrderSearch.getJobData();
		if (null == jobJsonData) {
			throw new Exception("Not able to get Job details for Job ID : " + jobID);
		}

		if (null == jobPublishTitle) {
			jobPublishTitle = jobJsonData.get("title").getAsString();
		}

		JsonObject ownerJson = jobJsonData.get("owner").getAsJsonObject();
		String ownerID = ownerJson.get("id").getAsString();

		SearchCorporateUser searchCorporateuser = new SearchCorporateUser(con);
		searchCorporateuser.loadFullCorporateUserFromBHID(ownerID);
		JsonObject jobUserData = searchCorporateuser.getCorporateUserData();
		if (null == jobUserData) {
			throw new Exception("Not able to get User details for user ID : " + ownerID);
		}

		String ownerName = jobUserData.get("name").getAsString();
		String emailID = jobUserData.get("email").getAsString();

		JsonObject addressJson = jobJsonData.get("address").getAsJsonObject();
		String address1 = addressJson.get("address1").getAsString();
		String city = addressJson.get("city").getAsString();
		String state = addressJson.get("state").getAsString();

		switch (state) {
		case "ON":
			state = "Ontario";
			break;

		default:
			Log.warn("Switch case implementation not found for state name conversion from short name : " + state);
			break;
		}

		String zip = addressJson.get("zip").getAsString();
		int countryID = addressJson.get("countryID").getAsInt();

		JsonObject saveJobOrderPostingParentJsonObject = new JsonObject();

		JsonObject saveJobOrderPostingJsonObject = new JsonObject();
		saveJobOrderPostingJsonObject.add("id", JsonNull.INSTANCE);
		saveJobOrderPostingJsonObject.addProperty("jobId", jobID);
		saveJobOrderPostingJsonObject.addProperty("siteId", "");
		saveJobOrderPostingJsonObject.addProperty("title", jobPublishTitle);
		saveJobOrderPostingJsonObject.addProperty("description", jobJsonData.get("description").getAsString());
		saveJobOrderPostingJsonObject.addProperty("payPeriod", "");
		saveJobOrderPostingJsonObject.addProperty("payRateHigh", 0);
		saveJobOrderPostingJsonObject.addProperty("payRateLow", 0);
		saveJobOrderPostingJsonObject.addProperty("publishedFrom", jobJsonData.get("customTextBlock4").getAsString());
		saveJobOrderPostingJsonObject.addProperty("recruiter", ownerName);
		saveJobOrderPostingJsonObject.addProperty("isMya", false);
		saveJobOrderPostingJsonObject.addProperty("address1", address1);
		saveJobOrderPostingJsonObject.addProperty("city", city);
		saveJobOrderPostingJsonObject.addProperty("state", state);
		saveJobOrderPostingJsonObject.addProperty("zip", zip);
		saveJobOrderPostingJsonObject.addProperty("countryID", countryID);
		saveJobOrderPostingJsonObject.addProperty("numberOfOpenings", jobJsonData.get("numOpenings").getAsInt());
		saveJobOrderPostingJsonObject.addProperty("publishedByUser", emailID);
		saveJobOrderPostingJsonObject.addProperty("addedBy", ownerName);
		saveJobOrderPostingJsonObject.addProperty("updatedBy", ownerName);
		saveJobOrderPostingJsonObject.addProperty("template", "");
		saveJobOrderPostingJsonObject.addProperty("employmentType", "Pipeline");
		saveJobOrderPostingJsonObject.add("published", JsonNull.INSTANCE);

		JsonArray categoriesJsonArray = new JsonArray();
		JsonObject categoriesJsonObject = new JsonObject();
		categoriesJsonObject.addProperty("id", 1);
		categoriesJsonObject.addProperty("name", "Accounting & Finance");
		categoriesJsonObject.add("externalID", JsonNull.INSTANCE);
		categoriesJsonObject.add("description", JsonNull.INSTANCE);
		categoriesJsonObject.add("addedBy", JsonNull.INSTANCE);
		categoriesJsonObject.add("updatedBy", JsonNull.INSTANCE);
		categoriesJsonArray.add(categoriesJsonObject);

		JsonArray subCategoriesJsonArray = new JsonArray();
		JsonObject subCategoriesJsonObject = new JsonObject();
		subCategoriesJsonObject.addProperty("id", 3);
		subCategoriesJsonObject.addProperty("name", "Accountant - General");
		subCategoriesJsonObject.addProperty("dateAdded", 1533159995000l);
		subCategoriesJsonObject.addProperty("dateUpdated", 1531495742000l);
		subCategoriesJsonObject.add("externalID", JsonNull.INSTANCE);
		subCategoriesJsonObject.add("description", JsonNull.INSTANCE);
		subCategoriesJsonObject.add("addedBy", JsonNull.INSTANCE);
		subCategoriesJsonObject.add("updatedBy", JsonNull.INSTANCE);
		subCategoriesJsonArray.add(subCategoriesJsonObject);

		JsonObject businessUnitJsonObject = new JsonObject();
		businessUnitJsonObject.addProperty("id", 1);
		businessUnitJsonObject.addProperty("name", "AdeccoCAN");
		businessUnitJsonObject.addProperty("language", "EN");
		businessUnitJsonObject.addProperty("country", "Canada");
		businessUnitJsonObject.addProperty("sourceSystemID", 1);

		saveJobOrderPostingParentJsonObject.add("jobPosting", saveJobOrderPostingJsonObject);
		saveJobOrderPostingParentJsonObject.add("categories", categoriesJsonArray);
		saveJobOrderPostingParentJsonObject.add("subCategories", subCategoriesJsonArray);
		saveJobOrderPostingParentJsonObject.add("businessUnit", businessUnitJsonObject);

		StringEntity dataJsonSE = new StringEntity(saveJobOrderPostingParentJsonObject.toString());

		Map<String, String> queryMap = new HashMap<>();
		queryMap.put("apiKey", jobPostingAPIKey);
		queryMap.put("system", system);
		queryMap.put("authCode", jobPostingAuthCode);

		HttpResponse serverResponse = con.httpPost(saveJobPostingURL, queryMap, dataJsonSE, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to save Job Posting details.");

		JsonObject responseJson = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();
		JsonObject saveJobPublishingJsonData = responseJson.get("data").getAsJsonObject();
		saveJobPublishingJsonData.addProperty("ownerID", ownerID);
		return saveJobPublishingJsonData;
	}

	private JsonObject jobPublishing(int jobPostingID, int[] jobBoardIDsArray) throws Exception {

		JsonObject jobOrderPostingParentJsonObject = new JsonObject();

		Gson gson = new Gson();
		jobOrderPostingParentJsonObject.add("jobBoardIds", gson.toJsonTree(jobBoardIDsArray));
		jobOrderPostingParentJsonObject.addProperty("jobPostingId", jobPostingID);

		Log.info("Sending json Data : " + jobOrderPostingParentJsonObject.toString());
		StringEntity dataJsonSE = new StringEntity(jobOrderPostingParentJsonObject.toString());

		Map<String, String> queryMap = new HashMap<>();
		queryMap.put("apiKey", jobPostingAPIKey);
		queryMap.put("system", system);
		queryMap.put("authCode", jobPostingAuthCode);

		HttpResponse serverResponse = con.httpPost(jobPublishingURL, queryMap, dataJsonSE, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to publish Job.");

		return new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public boolean isJobPublished(String jobID, String userID) throws Exception {

		Map<String, String> queryMap = new HashMap<>();
		queryMap.put("apiKey", jobPostingAPIKey);
		queryMap.put("system", system);
		queryMap.put("authCode", jobPostingAuthCode);
		queryMap.put("JobID", jobID);
		queryMap.put("UserID", userID);

		HttpResponse serverResponse = con.httpGet(getJobPublishingStatusURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fectch job publishing status.");

		JsonObject responseJson = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();
		JsonObject responseJsonData = responseJson.get("data").getAsJsonObject();
		JsonObject cJobPublishingJson = responseJsonData.get("currentJobPosting").getAsJsonObject();
		JsonObject jobPostingJson = cJobPublishingJson.get("jobPosting").getAsJsonObject();

		return jobPostingJson.get("published").getAsBoolean();
	}
}
