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

public class ProxyAPI {

	public static Map<String, Boolean> isProxyUp(String nodeID) throws Exception {

		List<String> seleniumHubURLList = new ArrayList<String>();
		for (String seleniumHub : Grid.seleniumHostList) {
			String hubAPIURL = "http://" + seleniumHub + "grid/api/proxy?id=" + nodeID;
			seleniumHubURLList.add(hubAPIURL);
		}

		Map<String, Boolean> returnMap = new HashMap<>();
		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			JsonObject jsonObject = getProxyJSON(restCon, hubAPIURL);
			returnMap.put(hubAPIURL, jsonObject.get("success").getAsBoolean());
		}

		return returnMap;
	}

	private static JsonObject getProxyJSON(RestConnector restCon, String hubAPIURL) throws Exception {

		HttpResponse serverResponse = restCon.httpGet(hubAPIURL, null, null);
		CommonUtils.validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to get details from Grid Proxy API");

		String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
		JsonObject jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();
		return jsonObject;
	}
}
