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
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;

public class HubDetailsAPI {

	public static List<String> seleniumHubURLList = null;

	public HubDetailsAPI() {

		seleniumHubURLList = new ArrayList<String>();

		for (String seleniumHub : Grid.seleniumHostList) {
			String hubAPIURL = "http://" + seleniumHub + "/grid/api/hub";
			seleniumHubURLList.add(hubAPIURL);
		}
	}

	private JsonObject getHubJSON(RestConnector restCon, String hubAPIURL) throws Exception {

		HttpResponse serverResponse = restCon.httpGet(hubAPIURL, null, null);
		CommonUtils.validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to get details from Grid Hub Details API");

		String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
		JsonObject jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();
		return jsonObject;
	}

	public Map<String, Integer> getPendingRequestCount() throws Exception {

		Map<String, Integer> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			try {
				JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
				returnMap.put(hubAPIURL, jsonObject.get("newSessionRequestCount").getAsInt());
			} catch (Exception e) {
				Log.error("Not able to get HUB details for URL : " + hubAPIURL);
			}
		}

		return returnMap;
	}

	public Map<String, Integer> getTotalSlotCount() throws Exception {

		Map<String, Integer> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			try {
				JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
				JsonObject slotCountsObj = jsonObject.get("slotCounts").getAsJsonObject();
				returnMap.put(hubAPIURL, slotCountsObj.get("total").getAsInt());
			} catch (Exception e) {
				Log.error("Not able to get HUB details for URL : " + hubAPIURL);
			}
		}

		return returnMap;
	}

	public Map<String, Integer> getFreeSlotCount() throws Exception {

		Map<String, Integer> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			try {
				JsonObject jsonObject = getHubJSON(restCon, hubAPIURL);
				JsonObject slotCountsObj = jsonObject.get("slotCounts").getAsJsonObject();
				returnMap.put(hubAPIURL, slotCountsObj.get("free").getAsInt());
			} catch (Exception e) {
				Log.error("Not able to get HUB details for URL : " + hubAPIURL);
			}
		}

		return returnMap;
	}
}
