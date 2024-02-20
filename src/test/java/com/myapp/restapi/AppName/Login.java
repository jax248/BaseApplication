package com.myapp.restapi.AppName;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;

public class Login extends RestBase {

	private String bhAuthorizeURL = "https://auth.bullhornstaffing.com/oauth/authorize";
	private String bhGetTokenURL = "https://auth.bullhornstaffing.com/oauth/token";
	private String bhRestLoginURL = "https://rest{{server_placeholder}}.bullhornstaffing.com/rest-services/login";

	private static String clientID = "6c9d743c-d536-459e-a5b3-02372579339c";
	private static String clientSecret = "726gQUxzG9Cid9WflxoTE20AqPctoF8Y";

	private static HashMap<String, String> userList = new HashMap<>();
	private static HashMap<String, String> passwordList = new HashMap<>();

	private RestConnector con;

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();
	}

	public Login(RestConnector con) throws Exception {

		this.con = con;

		if (Global.executionEnvironment.equals("TRN")) {
			if (Global.applicationEnvironment.equals("HLT")) {
				userList.put("rph.hc.api".toUpperCase(), "rph.hc.api.trn");
				passwordList.put("rph.hc.api".toUpperCase(), "Adecco2019!");

				userList.put("SoliantPharmacy.hc.API".toUpperCase(), "SoliantPharmacy.hc.API.trn");
				passwordList.put("SoliantPharmacy.hc.API".toUpperCase(), "Adecco2019!");

			} else {
				Log.warn("Application Environment name not found : " + Global.applicationEnvironment);
			}
		} else if (Global.executionEnvironment.equals("STG")) {
			if (Global.applicationEnvironment.equals("GS_CA")) {
				userList.put("apiusercanada.ado.gs".toUpperCase(), "Apiusercanada.ado.gs.qa");
				passwordList.put("apiusercanada.ado.gs".toUpperCase(), "Adecco2019!");
			}
			if (Global.applicationEnvironment.equals("GS")) {
				userList.put("apiuserus.ado.gs.qa".toUpperCase(), "ApiuserUS.ado.gs.qa");
				passwordList.put("apiuserus.ado.gs.qa".toUpperCase(), "Welcome2020!");
			} else {
				Log.warn("Application Environment name not found : " + Global.applicationEnvironment);
			}
		} else {
			Log.warn("Execution Environment name not found : " + Global.executionEnvironment);
		}
	}

	public void loginToBHWithGSUS() throws Exception {
		loginToBH("apiuserus.ado.gs.qa");
	}

	public void loginToBHWithGSCA() throws Exception {
		loginToBH("apiusercanada.ado.gs");
	}

	public void loginToBHWithSoliantPharma() throws Exception {
		loginToBH("SoliantPharmacy.hc.API");
	}

	public void loginToBHWithRPH() throws Exception {
		loginToBH("rph.hc.api");
	}

	public void loginToBH() throws Exception {

		if (null == userList || userList.isEmpty()) {
			throw new Exception("Not able to load UserName/Password list for Execution Environment : "
					+ Global.executionEnvironment + ", and Application Environment : " + Global.applicationEnvironment);
		}

		Map.Entry<String, String> entry = userList.entrySet().iterator().next();
		String department = entry.getKey();

		if (null == department || department.isEmpty()) {
			throw new Exception("Department value is passed as NULL or Empty!");
		}

		loginToBH(department);
	}

	public void loginToBH(String department) throws Exception {

		if (null == department || department.isEmpty()) {
			throw new Exception("Department value is passed as NULL or Empty!");
		}

		Log.info("Getting details for department : " + department);

		String userName = userList.get(department.toUpperCase());
		String password = passwordList.get(department.toUpperCase());

		loginToBH(userName, password);
	}

	public void loginToBH(String userName, String password) throws Exception {

		if (userName == null || userName.isEmpty()) {
			throw new Exception("User ID is passed as NULL or Empty!");
		}

		if (password == null || password.isEmpty()) {
			throw new Exception("Password is passed as NULL or Empty!");
		}

		Log.info("Logging in with User ID : " + userName + " and Password : " + password);

		Map<String, String> queryMap = new HashMap<>();
		queryMap.put("client_id", clientID);
		queryMap.put("response_type", "code");
		queryMap.put("action", "Login");
		queryMap.put("username", userName);
		queryMap.put("password", password);

		HttpResponse serverResponse = con.httpPost(bhAuthorizeURL, queryMap, null, null);
		validateResponse(serverResponse, HttpURLConnection.HTTP_MOVED_TEMP, "Not able to access Authorization URL");

		String oAuthCode = null;
		Header[] responseHeaders = serverResponse.getAllHeaders();
		for (Header header : responseHeaders) {
			Log.debug(header.getName() + ":" + header.getValue());
			if (header.getName().equalsIgnoreCase("Location")) {
				oAuthCode = header.getValue().split("code=")[1];
				if (oAuthCode.contains("&")) {
					oAuthCode = oAuthCode.split("&")[0];
				}
				break;
			}
		}

		if (null == oAuthCode) {
			Log.error("OAuth code not found!");
			throw new Exception("OAuth code not found!");
		}
		Log.info("OAuth code value : " + oAuthCode);

		queryMap = new HashMap<>();
		queryMap.put("client_id", clientID);
		queryMap.put("client_secret", clientSecret);
		queryMap.put("code", oAuthCode);
		queryMap.put("grant_type", "authorization_code");

		serverResponse = con.httpPost(bhGetTokenURL, queryMap, null, null);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to get access token from BH server");

		JsonObject jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity()))
				.getAsJsonObject();

		String accessToken = jsonObject.get("access_token").getAsString();
		String refreshToken = jsonObject.get("refresh_token").getAsString();

		Log.info("Access Token : " + accessToken);
		Log.info("Refresh Token : " + refreshToken);

		String serverNumber = accessToken.split(":")[0];
		bhRestLoginURL = bhRestLoginURL.replace("{{server_placeholder}}", serverNumber);

		queryMap = new HashMap<>();
		queryMap.put("version", "*");
		queryMap.put("access_token", accessToken);
		queryMap.put("ttl", "1400");

		serverResponse = con.httpPost(bhRestLoginURL, queryMap, null, null);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to get BH Rest token from BH server");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();

		String bhRestToken = jsonObject.get("BhRestToken").getAsString();
		String bhRestURL = jsonObject.get("restUrl").getAsString();

		Log.info("BH Rest Token : " + bhRestToken);
		Log.info("Rest URL : " + bhRestURL);

		updateURLAndTokenDetails(accessToken, bhRestToken, bhRestURL, refreshToken);
	}

	public boolean isAlreadyLoggedIn() throws Exception {
		String bhRestURL = getBhRestURL();
		if (null != bhRestURL && !bhRestURL.isEmpty()) {
			HttpResponse serverResponse = con.httpGet(bhRestURL + "/options", null, null);
			if (HttpURLConnection.HTTP_OK != serverResponse.getStatusLine().getStatusCode()) {
				Log.warn("Not logged in. Token expired");
				return false;
			}

			Log.info("Already logged in");
			return true;
		} else {
			Log.warn("Not logged in. Its first call.");
			return false;
		}
	}
}
