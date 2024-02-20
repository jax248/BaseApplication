package com.myapp.restapi.AppName;

import java.net.HttpURLConnection;

import org.apache.http.HttpResponse;

import com.myapp.restapi.RestConnector;

public class Logout extends RestBase {

	private RestConnector con;

	public Logout(RestConnector con) throws Exception {

		this.con = con;
	}

	public void logout() throws Exception {

		HttpResponse serverResponse = con.httpGet(getBhRestURL() + "/logout", null, null);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to logout");
	}
}
