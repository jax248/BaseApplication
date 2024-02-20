package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;

public class SearchCorporateUser extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURL;

	final static String fields = "id,firstName,lastName";

	public SearchCorporateUser(RestConnector con) {

		this.con = con;
		queryURL = buildEntityUrl("CorporateUser");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");
	}

	public void loadCorporateUserFromBHID(String bhUserID) throws Exception {

		queryMap = new HashMap<>();
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL + "/" + bhUserID, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Corporate User details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadFullCorporateUserFromBHID(String bhUserID) throws Exception {

		queryMap = new HashMap<>();
		queryMap.put("fields", "*");

		HttpResponse serverResponse = con.httpGet(queryURL + "/" + bhUserID, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Corporate User details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public List<String> getCorporateUserFirstName() {
		JsonArray corporateUserDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : corporateUserDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("firstName").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCorporateUserLastName() {
		JsonArray corporateUserDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : corporateUserDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("lastName").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public JsonObject getCorporateUserData() {

		return jsonObject.get("data").getAsJsonObject();
	}
}
