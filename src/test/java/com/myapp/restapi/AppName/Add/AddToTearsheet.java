package com.myapp.restapi.AppName.Add;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class AddToTearsheet extends RestBase {

	private RestConnector con;
	private Map<String, String> requestHeaders;
	private String entityURL;

	public AddToTearsheet(RestConnector con) {

		this.con = con;
		entityURL = buildMassUpdateUrl("Tearsheet");
		Log.info("Create Mass Update tear sheet URL : " + entityURL);
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public int addContactIDsToTearSheet(List<Integer> tsIDList, List<Integer> entityIDList) throws Exception {

		String entityname = "clientContacts";
		return addEntityIDsToTearSheet(entityname, tsIDList, entityIDList);
	}

	public int addCandidateIDsToTearSheet(List<Integer> tsIDList, List<Integer> entityIDList) throws Exception {

		String entityname = "candidates";
		return addEntityIDsToTearSheet(entityname, tsIDList, entityIDList);
	}

	public int addJobOrderIDsToTearSheet(List<Integer> tsIDList, List<Integer> entityIDList) throws Exception {

		String entityname = "jobOrders";
		return addEntityIDsToTearSheet(entityname, tsIDList, entityIDList);
	}

	public int addLeadsIDsToTearSheet(List<Integer> tsIDList, List<Integer> entityIDList) throws Exception {

		String entityname = "leads";
		return addEntityIDsToTearSheet(entityname, tsIDList, entityIDList);
	}

	public int addOpportunitiesIDsToTearSheet(List<Integer> tsIDList, List<Integer> entityIDList) throws Exception {

		String entityname = "opportunities";
		return addEntityIDsToTearSheet(entityname, tsIDList, entityIDList);
	}

	private int addEntityIDsToTearSheet(String entityname, List<Integer> tsIDList, List<Integer> entityIDOriginalList)
			throws Exception {

		JsonObject tsMassUpdateEntityJson = new JsonObject();
		int totalEntityIDsUpdated = 0;
		int noOfParts = (int) Math.ceil(((double) entityIDOriginalList.size()) / maxEntityAddCount);
		Log.info("Adding Entity IDs to Tearsheet in '" + noOfParts + "' parts.");
		for (int i = 0; i < noOfParts; i++) {

			int entityListSizeStart = i * maxEntityAddCount;
			int entityListSizeEnd = (i + 1) * maxEntityAddCount;
			if (i == noOfParts - 1) {
				entityListSizeEnd = entityIDOriginalList.size();
			}

			Log.info("Splitting List of Size '" + entityIDOriginalList.size() + "' from index '" + entityListSizeStart
					+ "' to index '" + entityListSizeEnd + "'");
			List<Integer> entityIDList = entityIDOriginalList.subList(entityListSizeStart, entityListSizeEnd);

			JsonArray entityIDArray = new JsonArray();
			for (int entityID : entityIDList) {
				entityIDArray.add(entityID);
			}
			tsMassUpdateEntityJson.add("add", entityIDArray);

			JsonObject tsMassUpdateJson = new JsonObject();
			tsMassUpdateJson.add(entityname, tsMassUpdateEntityJson);
			JsonArray tsIDArray = new JsonArray();
			for (int tsID : tsIDList) {
				tsIDArray.add(tsID);
			}
			tsMassUpdateJson.add("ids", tsIDArray);

			Log.info("TS Add Entity Input JSON (" + (i + 1) + "/" + noOfParts + ") : " + tsMassUpdateJson.toString());
			StringEntity dataJsonSE = new StringEntity(tsMassUpdateJson.toString());
			dataJsonSE.setContentType("application/json");

			HttpResponse serverResponse = con.httpPost(entityURL, null, dataJsonSE, requestHeaders);
			String errorMsg = "Not able to add " + entityname + " to Tear Sheet.";
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, errorMsg);

			JsonObject responseJson = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
					.getAsJsonObject();

			totalEntityIDsUpdated += responseJson.get("count").getAsInt();
		}

		return totalEntityIDsUpdated / noOfParts;
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		List<Integer> tsIDList = new ArrayList<Integer>();
		tsIDList.add(125909);

		List<Integer> entityIDList = new ArrayList<Integer>();
		entityIDList.add(21599146);

		AddToTearsheet addTS = new AddToTearsheet(con);
		int addedCount = addTS.addContactIDsToTearSheet(tsIDList, entityIDList);

		Log.info("Added Count : " + addedCount);
	}
}
