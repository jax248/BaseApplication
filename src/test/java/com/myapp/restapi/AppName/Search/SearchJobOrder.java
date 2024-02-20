package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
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
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchJobOrder extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURL;

	private final static String fields = "id,title,skills,skillList";

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		SearchJobOrder searchJobOrder = new SearchJobOrder(con);
		searchJobOrder.loadFullJobOrderFromBHID("2146847");

		System.out.println(searchJobOrder.getJobData().toString());
	}

	public SearchJobOrder(RestConnector con) {

		this.con = con;
		queryURL = buildSearchUrl("JobOrder");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public List<JsonObject> searchJobOrderByID(List<Integer> jobOrderOriginalIDList) throws Exception {

		List<JsonObject> returnList = new ArrayList<>();
		int noOfParts = (int) Math.ceil(((double) jobOrderOriginalIDList.size()) / maxEntitySearchCount);
		Log.info("Searching Jobs/Orders IDs in '" + noOfParts + "' parts.");
		for (int i = 0; i < noOfParts; i++) {

			Integer entityListSizeStart = i * maxEntitySearchCount;
			Integer entityListSizeEnd = (i + 1) * maxEntitySearchCount;
			if (i == noOfParts - 1) {
				entityListSizeEnd = jobOrderOriginalIDList.size();
			}

			Log.info("Splitting List of Size '" + jobOrderOriginalIDList.size() + "' from index '" + entityListSizeStart
					+ "' to index '" + entityListSizeEnd + "'");
			List<Integer> clientContactIDList = jobOrderOriginalIDList.subList(entityListSizeStart, entityListSizeEnd);

			queryMap = new HashMap<>();
			queryMap.put("count", maxEntitySearchCount.toString());
			queryMap.put("start", "0");
			queryMap.put("fields", fields);

			StringBuilder clientContactIDSearchString = new StringBuilder();
			for (int id : clientContactIDList) {
				if (clientContactIDSearchString.length() > 0) {
					clientContactIDSearchString.append(" ");
				}
				clientContactIDSearchString.append(id);
			}

			Log.info("Round " + (i + 1) + " Contacts Query : " + clientContactIDSearchString);
			JsonObject queryString = new JsonObject();
			queryString.addProperty("query", "id:" + clientContactIDSearchString.toString());

			StringEntity data = new StringEntity(queryString.toString());
			data.setContentType("application/json");

			HttpResponse serverResponse = con.httpPost(queryURL, queryMap, data, requestHeaders);
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to search Jobs/Orders");

			String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
			// Log.info("Round " + (i + 1) + "Server response String : " +
			// serverResponseString);

			jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();

			int total = jsonObject.get("total").getAsInt();
			Log.info("Round " + (i + 1) + " Total Contacts : " + total);
			// Log.info("Round " + (i + 1) + " Contacts Json : \n" + jsonObject.toString());
			JsonArray jsonDataArray = jsonObject.getAsJsonArray("data");
			if (null == jsonDataArray || jsonDataArray.isJsonNull() || jsonDataArray.size() == 0) {
				Log.warn("Round " + (i + 1) + "Search result returned no data");
				continue;
			}

			// Log.info("Round " + (i + 1) + " Contacts Data Size : " +
			// jsonDataArray.size());
			for (JsonElement currentJsonElement : jsonDataArray) {
				if (null != currentJsonElement && !currentJsonElement.isJsonNull()) {
					JsonObject currentJsonObject = currentJsonElement.getAsJsonObject();
					returnList.add(currentJsonObject);
				}
			}

			Log.info("Round " + (i + 1) + " Contact Return List size : " + returnList.size());
		}

		return returnList;
	}

	public void loadJobOrderFromBHID(String bhJobOrderID) throws Exception {

		String queryParam = "id:" + bhJobOrderID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Job/Order details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadFullJobOrderFromBHID(String bhJobOrderID) throws Exception {

		String queryParam = "id:" + bhJobOrderID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", "*");

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Job/Order details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadJobOrderFromExternalID(String externalJobOrderID) throws Exception {

		String queryParam = "externalID:" + externalJobOrderID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Job/Order details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public List<String> getJobOrderTitle() {
		JsonArray contactDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : contactDataArray) {
			String candidateName = jsonElement.getAsJsonObject().get("title").getAsString();
			returnList.add(candidateName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getJobhOrderSkillList() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("skillList");

			if (null != jsonElement && !jsonElement.isJsonNull()) {
				String skillSetString = jsonElement.getAsString();

				if (null != skillSetString) {
					List<String> dataList = new ArrayList<String>();
					String skillSetData[] = skillSetString.split("<br/>");
					for (String skill : skillSetData) {
						dataList.add(skill.trim());
					}
					returnList.addAll(dataList);
				}
			}
		}

		Log.debug("Job Order skill list : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getJobOrderSkills() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonObject subJsonObject = dataObject.get("skills").getAsJsonObject();
			JsonArray subDataArray = subJsonObject.getAsJsonArray("data");

			if (null != subDataArray && subDataArray.size() > 0) {
				Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
				List<String> dataList = new ArrayList<String>();
				while (jsonEelementIterator.hasNext()) {
					JsonElement jsonElement = jsonEelementIterator.next();
					JsonObject subDataObject = jsonElement.getAsJsonObject();
					String subDataName = subDataObject.get("name").getAsString();
					dataList.add(subDataName);
				}

				returnList.addAll(dataList);
			}
		}

		Log.debug("Job Order skills : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getJobOrderAllSkills() {

		List<String> skillsList = new ArrayList<String>();

		List<String> jobOrderSkills = getJobOrderSkills();
		List<String> jobOrderSkillList = getJobhOrderSkillList();

		if (null != jobOrderSkills && !jobOrderSkills.isEmpty()) {
			skillsList.addAll(jobOrderSkills);
		}

		if (null != jobOrderSkillList && !jobOrderSkillList.isEmpty()) {
			skillsList.addAll(jobOrderSkillList);
		}

		return skillsList;
	}

	public JsonObject getJobData() {

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		return dataArray.get(0).getAsJsonObject();
	}
}
