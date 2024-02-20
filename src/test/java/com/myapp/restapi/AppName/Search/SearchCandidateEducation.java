package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchCandidateEducation extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryEntityURL;
	private String queryURL;

	private final static String fields = "degree,major";

	public SearchCandidateEducation(RestConnector con) {

		this.con = con;
		queryEntityURL = buildEntityUrl("CandidateEducation");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");
	}

	public void loadEducationID(String certificateID) throws Exception {

		queryMap = new HashMap<>();
		queryMap.put("fields", fields);

		queryURL = queryEntityURL + "/" + certificateID;

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to fetch Candidate Education Degree details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public String getDegree() {

		String returnString = null;

		JsonObject dataObject = jsonObject.getAsJsonObject("data");
		JsonElement jsonElement = dataObject.get("degree");
		if (null != jsonElement && !jsonElement.isJsonNull()) {
			returnString = jsonElement.getAsString();
		}

		Log.debug("Candidate Major : " + returnString);
		return ((returnString == null || returnString.isEmpty()) ? null : returnString);
	}

	public String getMajor() {

		String returnString = null;

		JsonObject dataObject = jsonObject.getAsJsonObject("data");
		JsonElement jsonElement = dataObject.get("major");
		if (null != jsonElement && !jsonElement.isJsonNull()) {
			returnString = jsonElement.getAsString();
		}

		Log.debug("Candidate Major : " + returnString);
		return ((returnString == null || returnString.isEmpty()) ? null : returnString);
	}

	public List<String> getAllEducations() {

		List<String> returnList = new ArrayList<String>();

		String degree = getDegree();
		String major = getMajor();

		if (null != degree) {
			returnList.add(degree);
		}

		if (null != major) {
			returnList.add(major);
		}

		return returnList;
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "TRN";
		Global.applicationEnvironment = "HLT";

		String userName = "entegee.api.qa";
		String password = "Modis@2019";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH(userName, password);

		String certificateID = "3301358";
		SearchCandidateEducation candiadteCert = new SearchCandidateEducation(con);
		candiadteCert.loadEducationID(certificateID);

		System.out.println(Arrays.toString(candiadteCert.getAllEducations().toArray()));
	}
}
