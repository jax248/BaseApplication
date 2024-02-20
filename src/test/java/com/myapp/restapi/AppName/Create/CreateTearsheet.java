package com.myapp.restapi.AppName.Create;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class CreateTearsheet extends RestBase {

	private RestConnector con;
	private Map<String, String> requestHeaders;
	private String entityURL;

	public CreateTearsheet(RestConnector con) {

		this.con = con;
		entityURL = buildEntityUrl("Tearsheet");
		Log.info("Create Mass Update tear sheet URL : " + entityURL);
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public int createNewTearsheet(String tsName) throws Exception {

		JsonObject tsNameJson = new JsonObject();
		tsNameJson.addProperty("name", tsName);

		StringEntity dataJsonSE = new StringEntity(tsNameJson.toString());
		dataJsonSE.setContentType("application/json");

		HttpResponse serverResponse = con.httpPut(entityURL, dataJsonSE, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to add new Tear Sheet");

		JsonObject responseJson = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();
		return responseJson.get("changedEntityId").getAsInt();
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		CreateTearsheet addTS = new CreateTearsheet(con);
		int tsID = addTS.createNewTearsheet("Test Tearsheet '002");

		Log.info("Added TS ID : " + tsID);
	}
}
