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
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;

public class SearchClientCorporation extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURL;

	final static String fields = "id,name,status,customText1,clientContacts";

	public SearchClientCorporation(RestConnector con) {

		this.con = con;
		queryURL = buildSearchUrl("ClientCorporation");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");
	}

	public void loadClientCorporationFromBHID(String bhContactID) throws Exception {

		String queryParam = "id:" + bhContactID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Corporation details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public Map<Integer, List<Integer>> getClientCorporationContacts(String clientCorporationID,
			String clientCustomerType, String status, String officeID, String startFrom, String totalCount)
			throws Exception {

		String queryParam = null;

		if (null != clientCorporationID) {
			queryParam = "id:" + clientCorporationID;
		}

		if (null != clientCustomerType) {
			if (null == queryParam) {
				queryParam = "customText1:" + clientCustomerType;
			} else {
				queryParam = queryParam + " AND customText1:" + clientCustomerType;
			}
		}

		if (null != status) {
			if (null == queryParam) {
				queryParam = "status:" + status;
			} else {
				queryParam = queryParam + " AND status:" + status;
			}
		}

		if (null != officeID) {
			if (null == queryParam) {
				queryParam = "customText14:" + officeID;
			} else {
				queryParam = queryParam + " AND customText14:" + officeID;
			}
		}

		queryParam = queryParam + "&count=" + totalCount + "&start=" + startFrom;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Client Corporation details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();

		// int total = jsonObject.get("total").getAsInt();
		int start = jsonObject.get("start").getAsInt();
		int count = jsonObject.get("count").getAsInt();
		JsonArray jsonDataArray = jsonObject.getAsJsonArray("data");

		if (null == jsonDataArray || jsonDataArray.isJsonNull()) {
			Log.warn("Search result returned no data");
			return null;
		}

		Map<Integer, List<Integer>> returnMap = new HashMap<>();
		for (int i = 0; i < count; i++) {

			JsonObject currentJsonObject = jsonDataArray.get(start + i).getAsJsonObject();
			JsonElement clientCorporationIDElement = currentJsonObject.get("id");
			if (null != clientCorporationIDElement && !clientCorporationIDElement.isJsonNull()) {
				JsonElement clientContactElement = currentJsonObject.get("clientContacts");
				if (null != clientContactElement && !clientContactElement.isJsonNull()) {
					JsonArray clientContactDataArray = clientContactElement.getAsJsonObject().getAsJsonArray("data");
					List<Integer> contactIDList = new ArrayList<>();
					for (JsonElement arrayElement : clientContactDataArray) {
						JsonElement clientContactIDElement = arrayElement.getAsJsonObject().get("id");
						if (null != clientContactIDElement && !clientContactIDElement.isJsonNull()) {
							contactIDList.add(clientContactIDElement.getAsInt());
						}
					}

					returnMap.put(clientCorporationIDElement.getAsInt(), contactIDList);
				}
			}
		}

		return returnMap;
	}

	public List<String> getClientCorporationName() {
		JsonArray corporateUserDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : corporateUserDataArray) {
			String contactName = jsonElement.getAsJsonObject().get("name").getAsString();
			returnList.add(contactName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}
}
