package com.myapp.gridapi;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Grid;
import com.myapp.libraries.CommonUtils;
import com.myapp.restapi.RestConnector;

public class HubStatusAPI {

	public static List<String> seleniumHubURLList = null;

	public HubStatusAPI() {

		seleniumHubURLList = new ArrayList<String>();

		for (String seleniumHub : Grid.seleniumHostList) {
			String hubAPIURL = "http://" + seleniumHub + "/wd/hub/status";
			seleniumHubURLList.add(hubAPIURL);
		}
	}

	private JsonObject getHubJSON(RestConnector restCon, String hubAPIURL) throws Exception {

		HttpResponse serverResponse = restCon.httpGet(hubAPIURL, null, null);
		CommonUtils.validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to get details from Grid Hub Status API");

		String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
		JsonObject jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();
		return jsonObject;
	}

	public Map<String, Integer> getStatus() throws Exception {

		Map<String, Integer> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
			returnMap.put(hubAPIURL, jsonObject.get("status").getAsInt());
		}

		return returnMap;
	}

	public Map<String, String> getMessage() throws Exception {

		Map<String, String> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
			JsonObject slotCountsObj = jsonObject.get("value").getAsJsonObject();
			returnMap.put(hubAPIURL, slotCountsObj.get("message").getAsString());
		}

		return returnMap;
	}

	public Map<String, Boolean> isReady() throws Exception {

		Map<String, Boolean> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
			JsonObject slotCountsObj = jsonObject.get("value").getAsJsonObject();
			returnMap.put(hubAPIURL, slotCountsObj.get("ready").getAsBoolean());
		}

		return returnMap;
	}
}
