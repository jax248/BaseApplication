package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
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
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchTearsheet extends RestBase {

	private List<JsonObject> jsonObjectList;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURLTS;
	private String queryURLTSEntity;

	final static String fields = "id,name,owner,candidates,clientContacts,jobOrders,leads,opportunities";

	public SearchTearsheet(RestConnector con) {

		this.con = con;
		queryURLTS = buildQueryUrl("Tearsheet");
		queryURLTSEntity = buildEntityUrl("Tearsheet");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");
		requestHeaders.put("Content-Type", "application/json");
	}

	public int loadTarsheet(String tsID, String tsName, Boolean isPrivate) throws Exception {

		StringBuilder whereClause = new StringBuilder();
		if (null != tsID) {
			whereClause.append("id=" + tsID);
		}

		if (null != tsName) {
			if (whereClause.length() > 0) {
				whereClause.append(" AND ");
			}

			String tsToSearch = tsName;
			if (tsName.contains("'")) {
				tsToSearch = tsName.replaceAll("'", "''");
			}

			whereClause.append("name='" + tsToSearch + "'");
		}

		if (null != isPrivate) {

			if (whereClause.length() > 0) {
				whereClause.append(" AND ");
			}

			if (isPrivate) {
				whereClause.append("isPrivate=true");
			} else {
				whereClause.append("isPrivate=false");
			}
		}

		queryMap = new HashMap<>();
		queryMap.put("fields", fields);

		JsonObject tsSearchJson = new JsonObject();
		tsSearchJson.addProperty("where", whereClause.toString());

		StringEntity dataJsonSE = new StringEntity(tsSearchJson.toString());
		dataJsonSE.setContentType("application/json");

		HttpResponse serverResponse = con.httpPost(queryURLTS, queryMap, dataJsonSE, requestHeaders);
		String errorMsg = "Not able to search Tearsheet : " + tsName;
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, errorMsg);

		JsonObject lJsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();

		int totalFound = lJsonObject.get("count").getAsInt();
		int totalFoundExactMatch = 0;
		if (totalFound > 0) {
			JsonArray jsonDataArray = lJsonObject.getAsJsonArray("data");
			List<JsonObject> returnList = new ArrayList<>();
			for (JsonElement currentJsonElement : jsonDataArray) {
				if (null != currentJsonElement && !currentJsonElement.isJsonNull()) {
					JsonObject currentJsonObject = currentJsonElement.getAsJsonObject();
					String cName = currentJsonObject.get("name").getAsString();
					if (null != cName && cName.equals(tsName)) {
						returnList.add(currentJsonObject);
						totalFoundExactMatch++;
					}
				}
			}

			jsonObjectList = returnList;
		}

		return totalFoundExactMatch;
	}

	public List<Integer> getContactIDs(int indexNumber) throws Exception {
		String entityName = "clientContacts";
		return getEntityIDs(indexNumber, entityName);
	}

	public List<Integer> getCandidateIDs(int indexNumber) throws Exception {
		String entityName = "candidates";
		return getEntityIDs(indexNumber, entityName);
	}

	public List<Integer> getJobOrderIDs(int indexNumber) throws Exception {
		String entityName = "jobOrders";
		return getEntityIDs(indexNumber, entityName);
	}

	public List<Integer> getLeadsIDs(int indexNumber) throws Exception {
		String entityName = "leads";
		return getEntityIDs(indexNumber, entityName);
	}

	public List<Integer> getOpportunitiesIDs(int indexNumber) throws Exception {
		String entityName = "opportunities";
		return getEntityIDs(indexNumber, entityName);
	}

	private List<Integer> getEntityIDs(int indexNumber, String entityName) throws Exception {

		if (indexNumber < 0 || indexNumber >= jsonObjectList.size()) {
			throw new Exception(
					"Invalid Tearsheet index number. It should be between 0 and " + (jsonObjectList.size() - 1));
		}

		JsonObject jsObj = jsonObjectList.get(indexNumber);
		int tsID = -1;
		if (null != jsObj && !jsObj.isJsonNull()) {
			tsID = jsObj.get("id").getAsInt();
		}

		if (tsID == -1) {
			throw new Exception("Not able to find Tear Sheer ID at Index : " + indexNumber);
		}

		List<Integer> returnList = new ArrayList<>();

		String urlToCall = queryURLTSEntity + "/" + tsID + "/" + entityName;

		int totalFound = 0;
		Integer entityListSizeStart = 0;

		do {

			queryMap = new HashMap<>();
			queryMap.put("count", maxEntityQueryCount.toString());
			queryMap.put("start", entityListSizeStart.toString());
			queryMap.put("fields", "*");

			HttpResponse serverResponse = con.httpGet(urlToCall, queryMap, requestHeaders);
			String errorMsg = "Not able to get Tearsheet Members details";
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, errorMsg);

			JsonObject lJsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
					.getAsJsonObject();

			totalFound = lJsonObject.get("count").getAsInt();
			if (totalFound > 0) {
				JsonArray jsonDataArray = lJsonObject.getAsJsonArray("data");
				for (JsonElement currentJsonElement : jsonDataArray) {
					if (null != currentJsonElement && !currentJsonElement.isJsonNull()) {
						JsonObject currentJsonObject = currentJsonElement.getAsJsonObject();
						int entityID = currentJsonObject.get("id").getAsInt();
						returnList.add(entityID);
					}
				}
			}

			entityListSizeStart = entityListSizeStart + maxEntityQueryCount;

		} while (totalFound > 0);

		return returnList;
	}

	public String getOwnerName(int indexNumber) throws Exception {

		if (indexNumber < 0 || indexNumber >= jsonObjectList.size()) {
			throw new Exception(
					"Invalid Tearsheet index number. It should be between 0 and " + (jsonObjectList.size() - 1));
		}

		JsonObject jsObj = jsonObjectList.get(indexNumber);
		int tsID = -1;
		if (null != jsObj && !jsObj.isJsonNull()) {
			tsID = jsObj.get("id").getAsInt();
		}

		if (tsID == -1) {
			throw new Exception("Not able to find Tear Sheer ID at Index : " + indexNumber);
		}

		String ownerName = null;

		JsonElement entityElement = jsObj.get("owner");
		if (null != entityElement && !entityElement.isJsonNull()) {
			JsonObject ownerObject = entityElement.getAsJsonObject();
			String firstName = ownerObject.get("firstName").getAsString();
			String lastName = ownerObject.get("lastName").getAsString();
			ownerName = firstName + " " + lastName;
		}

		return ownerName;
	}

	public int getContactIDsCount(int indexNumber) throws Exception {
		String entityName = "clientContacts";
		return getEntityIDCounts(entityName, indexNumber);
	}

	public int getCandidateIDsCount(int indexNumber) throws Exception {
		String entityName = "candidates";
		return getEntityIDCounts(entityName, indexNumber);
	}

	public int getJobOrderIDsCount(int indexNumber) throws Exception {
		String entityName = "jobOrders";
		return getEntityIDCounts(entityName, indexNumber);
	}

	public int getLeadsIDsCount(int indexNumber) throws Exception {
		String entityName = "leads";
		return getEntityIDCounts(entityName, indexNumber);
	}

	public int getOpportunitiesIDsCount(int indexNumber) throws Exception {
		String entityName = "opportunities";
		return getEntityIDCounts(entityName, indexNumber);
	}

	private int getEntityIDCounts(String entityName, int indexNumber) throws Exception {

		if (indexNumber < 0 || indexNumber >= jsonObjectList.size()) {
			throw new Exception(
					"Invalid Tearsheet index number. It should be between 0 and " + (jsonObjectList.size() - 1));
		}

		JsonObject jsObj = jsonObjectList.get(indexNumber);
		JsonElement entityElement = jsObj.get(entityName);
		if (null != entityElement && !entityElement.isJsonNull()) {
			JsonObject entityObject = entityElement.getAsJsonObject();
			return entityObject.get("total").getAsInt();

		}

		return -1;
	}

	public int getTearSheetID(int indexNumber) throws Exception {

		if (indexNumber < 0 || indexNumber >= jsonObjectList.size()) {
			throw new Exception("Invalid Tearsheet index number. It should be between 0 and " + jsonObjectList.size());
		}

		JsonObject jsObj = jsonObjectList.get(indexNumber);
		JsonElement idElement = jsObj.get("id");
		if (null != idElement && !idElement.isJsonNull()) {
			return idElement.getAsInt();
		}

		return -1;
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		SearchTearsheet tsSearch = new SearchTearsheet(con);
		int totalTSFound = tsSearch.loadTarsheet(null, "Test Tearsheet '001", null);
		System.out.println("Total TS Found : " + totalTSFound);

		int contactIDCount = tsSearch.getContactIDsCount(0);
		if (-1 != contactIDCount)
			System.out.println("No of Contact IDs found : " + contactIDCount);
		else
			System.out.println("Contact IDs not found");

		List<Integer> contactIDList = tsSearch.getContactIDs(0);
		System.out.println("Contact IDs found : " + Arrays.asList(contactIDList.toArray()));
	}
}
