package com.myapp.restapi.AppName.Search;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.RestBase;
import com.myapp.restapi.AppName.Login;

public class SearchCandidate extends RestBase {

	private final int maximumWaitSeconds = 60 * 5;

	private JsonObject jsonObject;

	private RestConnector con;
	private Map<String, String> queryMap;
	private Map<String, String> requestHeaders;
	private String queryURL;

	final static String fields = "id,externalID,name,primarySkills,secondarySkills,certifications,certificationList,educationDegree,skillSet,degreeList,educations";

	public SearchCandidate(RestConnector con) {

		this.con = con;
		queryURL = buildSearchUrl("Candidate");
		requestHeaders = new HashMap<String, String>();
		requestHeaders.put("Content-Type", "application/json");
	}

	public List<JsonObject> searchCandidatesByID(List<Integer> candidateOriginalIDList) throws Exception {

		List<JsonObject> returnList = new ArrayList<>();
		int noOfParts = (int) Math.ceil(((double) candidateOriginalIDList.size()) / maxEntitySearchCount);
		Log.info("Searching Candidates IDs in '" + noOfParts + "' parts.");
		for (int i = 0; i < noOfParts; i++) {

			Integer entityListSizeStart = i * maxEntitySearchCount;
			Integer entityListSizeEnd = (i + 1) * maxEntitySearchCount;
			if (i == noOfParts - 1) {
				entityListSizeEnd = candidateOriginalIDList.size();
			}

			Log.info("Splitting List of Size '" + candidateOriginalIDList.size() + "' from index '"
					+ entityListSizeStart + "' to index '" + entityListSizeEnd + "'");
			List<Integer> clientContactIDList = candidateOriginalIDList.subList(entityListSizeStart, entityListSizeEnd);

			queryMap = new HashMap<>();
			queryMap.put("count", maxEntitySearchCount.toString());
			queryMap.put("start", "0");
			queryMap.put("fields", fields);

			StringBuilder clientContactIDSearchString = new StringBuilder();
			for (int id : clientContactIDList) {
				if (clientContactIDSearchString.length() > 0) {
					clientContactIDSearchString.append(" ");
				}
				clientContactIDSearchString.append(id);
			}

			Log.info("Round " + (i + 1) + " Contacts Query : " + clientContactIDSearchString);
			JsonObject queryString = new JsonObject();
			queryString.addProperty("query", "id:" + clientContactIDSearchString.toString());

			StringEntity data = new StringEntity(queryString.toString());
			data.setContentType("application/json");

			HttpResponse serverResponse = con.httpPost(queryURL, queryMap, data, requestHeaders);
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to search Candidates");

			String serverResponseString = EntityUtils.toString(serverResponse.getEntity());
			// Log.info("Round " + (i + 1) + "Server response String : " +
			// serverResponseString);

			jsonObject = new JsonParser().parse(serverResponseString).getAsJsonObject();

			int total = jsonObject.get("total").getAsInt();
			Log.info("Round " + (i + 1) + " Total Contacts : " + total);
			// Log.info("Round " + (i + 1) + " Contacts Json : \n" + jsonObject.toString());
			JsonArray jsonDataArray = jsonObject.getAsJsonArray("data");
			if (null == jsonDataArray || jsonDataArray.isJsonNull() || jsonDataArray.size() == 0) {
				Log.warn("Round " + (i + 1) + "Search result returned no data");
				continue;
			}

			// Log.info("Round " + (i + 1) + " Contacts Data Size : " +
			// jsonDataArray.size());
			for (JsonElement currentJsonElement : jsonDataArray) {
				if (null != currentJsonElement && !currentJsonElement.isJsonNull()) {
					JsonObject currentJsonObject = currentJsonElement.getAsJsonObject();
					returnList.add(currentJsonObject);
				}
			}

			Log.info("Round " + (i + 1) + " Contact Return List size : " + returnList.size());
		}

		return returnList;
	}

	public boolean waitForCandidateToSynch(String email) throws Exception {

		String queryParam = "email:" + email;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		int totalCount = 0;
		int loopCounter = 0;
		do {
			HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Candidate details.");

			jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();

			if (null != jsonObject) {
				JsonElement totalElement = jsonObject.get("total");
				if (null != totalElement)
					totalCount = totalElement.getAsInt();
			}

			if (totalCount > 0) {
				Log.info("Candiadte found");
				return true;
			}

			int loopWaitTimer = 15;
			Log.info("BH ID not found. Trying after another " + loopWaitTimer + " sec");
			loopCounter = loopCounter + loopWaitTimer;
			CommonUtils.manualWait(loopWaitTimer);

		} while (loopCounter < maximumWaitSeconds);

		Log.error("Candiadte not found.");
		return false;
	}

	public boolean waitForCandidateExternalID(int bhID) throws Exception {

		String queryParam = "id:" + bhID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		String externalID = null;
		int loopCounter = 0;
		do {
			HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
			validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Candidate details.");

			jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();

			if (null != jsonObject) {
				Log.info("Wait For Candidate External ID : " + jsonObject.toString());
				JsonArray candidateDataArray = jsonObject.getAsJsonArray("data");
				for (JsonElement jsonElement : candidateDataArray) {
					JsonElement externalJsonIDElement = jsonElement.getAsJsonObject().get("externalID");
					if (null != externalJsonIDElement && !externalJsonIDElement.isJsonNull()) {
						externalID = externalJsonIDElement.getAsString();
						if (null != externalID && !externalID.isEmpty()) {
							Log.info("External ID found");
							return true;
						}
					}
				}
			}

			int loopWaitTimer = 15;
			Log.info("External ID not found. Trying after another " + loopWaitTimer + " sec");
			loopCounter = loopCounter + loopWaitTimer;
			CommonUtils.manualWait(loopWaitTimer);
		} while (loopCounter < maximumWaitSeconds);

		Log.error("External ID not found.");
		return false;
	}

	public void loadCandidateFromBHID(String bhCandidateID) throws Exception {

		String queryParam = "id:" + bhCandidateID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Candidate details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public void loadCandidateFromExternalID(String externalID) throws Exception {

		String queryParam = "externalID:" + externalID;

		queryMap = new HashMap<>();
		queryMap.put("query", queryParam);
		queryMap.put("fields", fields);

		HttpResponse serverResponse = con.httpGet(queryURL, queryMap, requestHeaders);
		validateResponse(serverResponse, HttpURLConnection.HTTP_OK, "Not able to fetch Candidate details.");

		jsonObject = new JsonParser().parse(EntityUtils.toString(serverResponse.getEntity())).getAsJsonObject();
	}

	public List<Integer> getCandidateBHID() {
		JsonArray candidateDataArray = jsonObject.getAsJsonArray("data");
		List<Integer> returnList = new ArrayList<>();
		for (JsonElement jsonElement : candidateDataArray) {
			int candidateID = jsonElement.getAsJsonObject().get("id").getAsInt();
			returnList.add(candidateID);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateExternalID() {
		JsonArray candidateDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : candidateDataArray) {
			String candidateExternalID = jsonElement.getAsJsonObject().get("externalID").getAsString();
			returnList.add(candidateExternalID);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateName() {
		JsonArray candidateDataArray = jsonObject.getAsJsonArray("data");
		List<String> returnList = new ArrayList<>();
		for (JsonElement jsonElement : candidateDataArray) {
			String candidateName = jsonElement.getAsJsonObject().get("name").getAsString();
			returnList.add(candidateName);
		}

		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateCertifications() throws Exception {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("certifications");
			if (null != jsonElement && !jsonElement.isJsonNull()) {
				JsonArray subDataArray = jsonElement.getAsJsonArray();
				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> dataList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {
						jsonElement = jsonEelementIterator.next();
						String subDataName = jsonElement.getAsString();
						dataList.add(subDataName);
					}

					returnList.addAll(dataList);
				}
			} else {
				JsonObject subJsonObject = dataObject.get("certificationList").getAsJsonObject();
				JsonArray subDataArray = subJsonObject.getAsJsonArray("data");

				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> idList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {
						jsonElement = jsonEelementIterator.next();
						JsonObject subDataObject = jsonElement.getAsJsonObject();
						String subDataName = subDataObject.get("id").getAsString();
						idList.add(subDataName);
					}

					List<String> dataList = new ArrayList<String>();
					SearchCandidateCertification candiadteCert = new SearchCandidateCertification(con);
					for (String certificateID : idList) {
						candiadteCert.loadCertificateID(certificateID);
						List<String> certificatename = candiadteCert.getCertificateName();
						if (null != certificatename && !certificatename.isEmpty()) {
							dataList.addAll(certificatename);
						}
					}
					returnList.addAll(dataList);
				}
			}
		}
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateEduDegree() throws Exception {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();

			// educations
			JsonElement jsonElement = dataObject.get("educations");
			if (null != jsonElement && !jsonElement.isJsonNull()) {
				JsonObject subJsonObject = jsonElement.getAsJsonObject();
				JsonArray subDataArray = subJsonObject.getAsJsonArray("data");
				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> idList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {
						jsonElement = jsonEelementIterator.next();
						JsonObject subDataObject = jsonElement.getAsJsonObject();
						String subDataName = subDataObject.get("id").getAsString();
						idList.add(subDataName);
					}

					List<String> dataList = new ArrayList<String>();
					SearchCandidateEducation candiadteEducation = new SearchCandidateEducation(con);
					for (String educationID : idList) {
						candiadteEducation.loadEducationID(educationID);
						List<String> educationName = candiadteEducation.getAllEducations();
						if (null != educationName && !educationName.isEmpty()) {
							dataList.addAll(educationName);
						}
					}
					returnList.addAll(dataList);
				}
			}

			// educationDegree
			jsonElement = dataObject.get("educationDegree");
			if (null != jsonElement && !jsonElement.isJsonNull()) {
				String educationDegree = jsonElement.getAsString();
				returnList.add(educationDegree);
			}

			// degreeList
			jsonElement = dataObject.get("degreeList");
			if (null != jsonElement && !jsonElement.isJsonNull()) {
				JsonArray subDataArray = jsonElement.getAsJsonArray();
				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> dataList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {

						jsonElement = jsonEelementIterator.next();
						String subDataName = jsonElement.getAsString();

						String[] splittedDataArray = subDataName.split("<br/>");
						for (String str : splittedDataArray) {
							dataList.add(str);
						}
					}

					returnList.addAll(dataList);
				}
			}
		}
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidatePrimarySkills() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonObject subJsonObject = dataObject.get("primarySkills").getAsJsonObject();
			JsonArray subDataArray = subJsonObject.getAsJsonArray("data");

			if (null != subDataArray && subDataArray.size() > 0) {
				Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
				List<String> dataList = new ArrayList<String>();
				while (jsonEelementIterator.hasNext()) {
					JsonElement jsonElement = jsonEelementIterator.next();
					JsonObject subDataObject = jsonElement.getAsJsonObject();
					String subDataName = subDataObject.get("name").getAsString();
					dataList.add(subDataName);
				}

				returnList.addAll(dataList);
			}
		}

		Log.debug("Candidate primary skills : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateSkillSet() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("skillSet");

			if (null != jsonElement && !jsonElement.isJsonNull()) {
				String skillSetString = jsonElement.getAsString();

				if (null != skillSetString) {
					List<String> dataList = new ArrayList<String>();
					String skillSetData[] = skillSetString.split("<br/>");
					for (String skill : skillSetData) {
						dataList.add(skill.trim());
					}

					returnList.addAll(dataList);
				}
			}
		}

		Log.debug("Candidate Skill set : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateSecondarySkills() {

		List<String> returnList = new ArrayList<>();

		JsonArray dataArray = jsonObject.getAsJsonArray("data");
		for (JsonElement jsonDataElement : dataArray) {
			JsonObject dataObject = jsonDataElement.getAsJsonObject();
			JsonElement jsonElement = dataObject.get("secondarySkills");
			if (null != jsonElement) {
				JsonObject subJsonObject = jsonElement.getAsJsonObject();
				JsonArray subDataArray = subJsonObject.getAsJsonArray("data");

				if (null != subDataArray && subDataArray.size() > 0) {
					Iterator<JsonElement> jsonEelementIterator = subDataArray.iterator();
					List<String> dataList = new ArrayList<String>();
					while (jsonEelementIterator.hasNext()) {
						jsonElement = jsonEelementIterator.next();
						JsonObject subDataObject = jsonElement.getAsJsonObject();
						String subDataName = subDataObject.get("name").getAsString();
						dataList.add(subDataName);
					}

					returnList.addAll(dataList);
				}
			}
		}

		Log.debug("Candidate secondary skills : " + Arrays.toString(returnList.toArray()));
		return ((returnList == null || returnList.isEmpty()) ? null : returnList);
	}

	public List<String> getCandidateAllSkills() {

		List<String> skillsList = new ArrayList<String>();

		List<String> primarySkills = getCandidatePrimarySkills();
		List<String> secondarySkills = getCandidateSecondarySkills();
		List<String> skillSet = getCandidateSkillSet();

		if (null != primarySkills && !primarySkills.isEmpty()) {
			skillsList.addAll(primarySkills);
		}

		if (null != secondarySkills && !secondarySkills.isEmpty()) {
			skillsList.addAll(secondarySkills);
		}

		if (null != skillSet && !skillSet.isEmpty()) {
			skillsList.addAll(skillSet);
		}

		return skillsList;
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		String candidateExternalID = "19890369";
		SearchCandidate candidate = new SearchCandidate(con);
		candidate.loadCandidateFromExternalID(candidateExternalID);

		List<String> dataList = candidate.getCandidateEduDegree();
		System.out.println(Arrays.toString(dataList.toArray()));
	}
}
