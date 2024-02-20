package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchCandidateCertification extends RestBase {

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryEntityURL;
	private String queryURL;

	private final static String fields = "certification";

	public SearchCandidateCertification(RestConnector con) {

		this.con = con;
		queryEntityURL = buildEntityUrl("CandidateCertification");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Accept", "application/xml");
	}

	public void loadCertificateID(String certificateID) throws Exception {

		queryMap = new HashMap<>();
		queryMap.put("fields", fields);

		queryURL = queryEntityURL + "/" + certificateID;

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK,
				"Not able to fetch Candidate Certification details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public List<String> getCertificateName() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("certification");

			if (null != jsonElement && !jsonElement.isJsonNull()) {
				dataObject = jsonElement.getAsJsonObject();
				jsonElement = dataObject.get("name");
				if (null != jsonElement && !jsonElement.isJsonNull()) {
					returnList.add(jsonElement.getAsString());
				}
			}
		}

		Log.debug("Candidate Certificates : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "TRN";
		Global.applicationEnvironment = "HLT";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithRPH();

		String certificateID = "21178";
		SearchCandidateCertification candiadteCert = new SearchCandidateCertification(con);
		candiadteCert.loadCertificateID(certificateID);

		System.out.println(candiadteCert.getCertificateName());
	}
}
