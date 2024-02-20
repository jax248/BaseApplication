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

public class SearchClientContact extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURL;

	final static String fields = "id,firstName,lastName,externalID,name,skills,skillSet,desiredSkills,customText18,status";

	public SearchClientContact(RestConnector con) {

		this.con = con;
		queryURL = buildSearchUrl("ClientContact");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public Map<Integer, String> getClientContacts(String clientContactID, String status, String roleType,
			String startFrom, String totalCount) throws Exception {

		String queryParam = null;

		if (null != clientContactID) {
			queryParam = "id:" + clientContactID;
		}

		if (null != status) {
			if (null == queryParam) {
				queryParam = "status:\"" + status + "\"";
			} else {
				queryParam = queryParam + " AND status:\"" + status + "\"";
			}
		}

		if (null != roleType) {
			if (null == queryParam) {
				queryParam = "customText18:\"" + roleType + "\"";
			} else {
				queryParam = queryParam + " AND customText18:\"" + roleType + "\"";
			}
		}

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("count", totalCount);
		queryMap.put("start", startFrom);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Contact details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();

		// int total = jsonObject.get("total").getAsInt();
		int start = jsonObject.get("start").getAsInt();
		int count = jsonObject.get("count").getAsInt();
		JsonArray jsonDataArray = jsonObject.getAsJsonArray("data");

		if (null == jsonDataArray || jsonDataArray.isJsonNull()) {
			Log.warn("Search result returned no data");
			return null;
		}

		Map<Integer, String> returnMap = new HashMap<>();
		for (int i = 0; i < count; i++) {

			JsonObject currentJsonObject = jsonDataArray.get(start + i).getAsJsonObject();
			JsonElement clientContactIDElement = currentJsonObject.get("id");
			if (null != clientContactIDElement && !clientContactIDElement.isJsonNull()) {
				JsonElement clientContactNameElement = currentJsonObject.get("name");
				if (null != clientContactNameElement && !clientContactNameElement.isJsonNull()) {
					System.out
							.println(clientContactIDElement.getAsInt() + ":" + clientContactNameElement.getAsString());
					returnMap.put(clientContactIDElement.getAsInt(), clientContactNameElement.getAsString());
				}
			}
		}

		return returnMap;
	}

	public List<JsonObject> searchClientContactsByID(List<Integer> clientContactOriginalIDList) throws Exception {

		List<JsonObject> returnList = new ArrayList<>();
		int noOfParts = (int) Math.ceil(((double) clientContactOriginalIDList.size()) / maxEntitySearchCount);
		Log.info("Searching Client Contact IDs in '" + noOfParts + "' parts.");
		for (int i = 0; i < noOfParts; i++) {

			Integer entityListSizeStart = i * maxEntitySearchCount;
			Integer entityListSizeEnd = (i + 1) * maxEntitySearchCount;
			if (i == noOfParts - 1) {
				entityListSizeEnd = clientContactOriginalIDList.size();
			}

			Log.info("Splitting List of Size '" + clientContactOriginalIDList.size() + "' from index '"
					+ entityListSizeStart + "' to index '" + entityListSizeEnd + "'");
			List<Integer> clientContactIDList = clientContactOriginalIDList.subList(entityListSizeStart,
					entityListSizeEnd);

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
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to search Client Contact");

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

	public void loadContactFromBHID(String bhContactID) throws Exception {

		String queryParam = "id:" + bhContactID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Contact details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadContactFromExternalID(String cosmosContactID) throws Exception {

		String queryParam = "externalID:" + cosmosContactID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Contact details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadContactFromExternalIDFirstNameLastName(String cosmosContactID, String fName, String lName)
			throws Exception {

		String queryParam = "externalID:" + cosmosContactID + " AND firstName:" + fName + " AND lastName:" + lName;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Contact details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
		// System.out.println("Contact JSonString : " + jsonObject.toString());
	}

	public List<String> getContactName() {
		JsonArray contactDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : contactDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("name").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactFirstName() {
		JsonArray contactDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : contactDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("firstName").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactLastName() {
		JsonArray contactDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : contactDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("lastName").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactSkills() {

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

				Log.debug("Contact Skills : " + Arrays.toString(dataList.toArray()));
				returnList.addAll(dataList);
			}
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactSkillSet() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {

			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("skillSet");

			if (null != jsonElement && !jsonElement.isJsonNull()) {
				String skillSetString = jsonElement.getAsString();

				if (null != skillSetString) {
					List<String> dataList = new ArrayList<String>();
					String skillSetData[] = skillSetString.split("<br/>");
					for (String skill : skillSetData) {
						dataList.add(skill.trim());
					}

					Log.debug("Contact skill set : " + Arrays.toString(dataList.toArray()));
					returnList.addAll(dataList);
				}
			}
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactDesiredSkills() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {

			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("desiredSkills");
			if (null != jsonElement && !jsonElement.isJsonNull()) {
				JsonObject subJsonObject = jsonElement.getAsJsonObject();
				JsonArray subDataArray = subJsonObject.getAsJsonArray("data");

				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> dataList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {
						jsonElement = jsonEelementIterator.next();
						JsonObject subDataObject = jsonElement.getAsJsonObject();
						String subDataName = subDataObject.get("name").getAsString();
						dataList.add(subDataName);
					}

					Log.debug("Contact Desired skills : " + Arrays.toString(dataList.toArray()));
					returnList.addAll(dataList);
				}
			}
		}
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getContactAllSkills() {

		List<String> skillsList = new ArrayList<String>();

		List<String> primarySkills = getContactSkills();
		List<String> secondarySkills = getContactDesiredSkills();
		List<String> skillSet = getContactSkillSet();

		if (null != primarySkills && !primarySkills.isEmpty()) {
			skillsList.addAll(primarySkills);
		}

		if (null != secondarySkills && !secondarySkills.isEmpty()) {
			skillsList.addAll(secondarySkills);
		}

		if (null != skillSet && !skillSet.isEmpty()) {
			skillsList.addAll(skillSet);
		}

		return skillsList;
	}

	public List<Integer> getCandidateBHID() {
		JsonArray contactDataArray = jsonObject.getAsJsonArray("data");
		List<Integer> returnList = new ArrayList<>();
		for (JsonElement jsonElement : contactDataArray) {
			JsonElement bhIDJsonElement = jsonElement.getAsJsonObject().getAsJsonObject().get("id");
			if (null != bhIDJsonElement && !bhIDJsonElement.isJsonNull()) {
				int contactID = bhIDJsonElement.getAsInt();
				returnList.add(contactID);
			}
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		SearchClientContact contact = new SearchClientContact(con);
		List<Integer> idList = new ArrayList<>();
		idList.add(21599214);
		idList.add(21599146);
		List<JsonObject> contactJSONList = contact.searchClientContactsByID(idList);
		if (null != contactJSONList)
			System.out.println("No of Contact IDs found : " + contactJSONList.size());
		else
			System.out.println("Not found contact ID");
	}
}
