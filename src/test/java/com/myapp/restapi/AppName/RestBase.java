package com.myapp.restapi.AppName;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

public class RestBase {

	private static String bhRestURL;
	private static String bhRestToken;
	private static String accessToken;
	private static String refreshToken;

	// To be used in case of Job Posting or getting Job Posting status
	protected String jobPostingAPIKey = "F35BEBBF-E8D6-5D1B-0B6B3D55C9BCE819";
	protected String jobPostingAuthCode = "cxMi49s2QzMQ0aEuMivqGA==";
	protected String bhCloudURL = "https://adeccomultitenantqa.bullhorncloud.com";
	protected String saveJobPostingURL = bhCloudURL + "/jobposting/job/saveJobPosting";
	protected String jobPublishingURL = bhCloudURL + "/jobposting/job/publish";
	protected String getJobPublishingStatusURL = bhCloudURL + "/jobposting/job/init";

	public Integer maxEntityQueryCount = 500;
	public Integer maxEntitySearchCount = 200;
	public Integer maxEntityAddCount = 1000;

	/**
	 * @param path
	 *            on the server to use
	 * @return a url on the server for the path parameter
	 */
	public String buildSearchUrl(String path) {
		return String.format("%1$s/%2$s", bhRestURL, "search/" + path);
	}

	/**
	 * @param path
	 *            on the server to use
	 * @return a url on the server for the path parameter
	 */
	public String buildQueryUrl(String path) {
		return String.format("%1$s/%2$s", bhRestURL, "query/" + path);
	}

	/**
	 * @param path
	 *            on the server to use
	 * @return a url on the server for the path parameter
	 */
	public String buildMassUpdateUrl(String path) {
		return String.format("%1$s/%2$s", bhRestURL, "massUpdate/" + path);
	}

	/**
	 * @param path
	 *            on the server to use
	 * @return a url on the server for the path parameter
	 */
	public String buildEntityUrl(String path) {
		return String.format("%1$s/%2$s", bhRestURL, "entity/" + path);
	}

	public String getBhRestURL() {
		return bhRestURL;
	}

	public String getBhRestToken() {
		return bhRestToken;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void updateURLAndTokenDetails(String lAccessToken, String lRestToken, String lRestURL,
			String lRefreshToken) {
		accessToken = lAccessToken;
		bhRestToken = lRestToken;
		bhRestURL = lRestURL;
		refreshToken = lRefreshToken;
	}

	public void validateResponse(HttpResponse serverResponse, int statusCode, String errorMsg) throws Exception {

		if (statusCode != serverResponse.getStatusLine().getStatusCode()) {

			int responseCode = serverResponse.getStatusLine().getStatusCode();
			HttpEntity responseEntity = serverResponse.getEntity();
			String responseString = "NA";
			if (null != responseEntity) {
				responseString = EntityUtils.toString(responseEntity);
			}
			throw new Exception(errorMsg + "\nResponse code as : " + responseCode + "\nResponse : " + responseString);
		}
	}
}
