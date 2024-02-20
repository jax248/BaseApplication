package com.myapp.gridapi;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Grid;
import com.myapp.libraries.CommonUtils;
import com.myapp.restapi.RestConnector;

public class TestSessionAPI {

	public static String getNodeID(String sessionId) throws Exception {

		List<String> seleniumHubURLList = new ArrayList<String>();
		for (String seleniumHub : Grid.seleniumHostList) {
			String hubAPIURL = "http://" + seleniumHub
					+ "/grid/api/testsession?session=" + sessionId;
			seleniumHubURLList.add(hubAPIURL);
		}

		RestConnector restCon = RestConnector.getInstance().init(false);
		for (String hubAPIURL : seleniumHubURLList) {
			JsonObject jsonObject = getSessionJSON(restCon, hubAPIURL);

			boolean successFlag = jsonObject.get("success").getAsBoolean();
			if (successFlag) {
				return jsonObject.get("proxyId").getAsString();
			}

		}

		return "Error";
	}

	private static JsonObject getSessionJSON(RestConnector restCon, String hubAPIURL) throws Exception {

		HttpResponse serverResponse = restCon.httpGet(hubAPIURL, null, null);
		CommonUtils.validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to get details from Grid Test Session API");

		String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
		JsonObject jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();
		return jsonObject;
	}
}
