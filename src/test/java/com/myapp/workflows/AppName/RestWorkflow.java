package com.myapp.workflows.AppName;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;
import com.myapp.restapi.AppName.Create.CreateJobOrder;
import com.myapp.restapi.AppName.Create.CreateJobPosting;
import com.myapp.restapi.AppName.Search.SearchClientContact;
import com.myapp.restapi.AppName.Search.SearchClientCorporation;

public class RestWorkflow {

	private RestConnector con;
	private SAFReporter cReporter;

	public RestWorkflow(RestConnector con) throws Exception {
		if (null == con) {
			con = RestConnector.getInstance().init(false);
			Login bhLogin = new Login(con);
			bhLogin.loginToBH();
		}

		this.con = con;
		cReporter = BaseAPITest.getSAFReporter();
	}

	public static void main(String[] args) throws Exception {

		Global.executionEnvironment = "STG";
		Global.applicationEnvironment = "GS_CA";

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBH();

		RestWorkflow workflow = new RestWorkflow(con);
		String contactID = workflow.getValidContactForJobOrderCreation("CA", null, null);

		System.out.println("Contact ID : " + contactID);
	}

	public Map<String, String> createAndPublishJobOrder(String country, String title, String clientContactID,
			String clientCorporationID, String ownerID, String reportToClientContactID, String responseUserID,
			String categoryID, String status) throws Exception {

		CreateJobOrder createJO = new CreateJobOrder(con);
		String jobID = createJO.createJobOrder(country, title, clientContactID, clientCorporationID, ownerID,
				reportToClientContactID, responseUserID, categoryID, status);
		cReporter.info("Created Job ID : " + jobID);

		// Added so that newly created Job is searched while publishing. If removed, job
		// is not searched
		CommonUtils.manualWait(5);

		String jobTitle = null;
		String jobBoardName = "Adecco CA";

		CreateJobPosting cJobPosting = new CreateJobPosting(con, country);
		String jobPostingSiteID = cJobPosting.publishJob(jobID, jobTitle, jobBoardName);
		if (null != jobPostingSiteID) {
			cReporter.pass("Job Published. Site ID : " + jobPostingSiteID);
		} else {
			cReporter.fail("Job Not published. Some errors!", true);
		}

		Map<String, String> returnMap = new HashMap<String, String>();
		returnMap.put("JobPostingSiteID", jobPostingSiteID);
		return returnMap;
	}

	public String getValidContactForJobOrderCreation(String country, String clientCustomerType, String officeID)
			throws Exception {

		if (null == country) {
			throw new Exception("Country value is NULL");
		}

		if (null == officeID) {
			switch (country.toLowerCase()) {
			case "canada":
			case "ca":
				officeID = "020603*";
				break;
			case "usa":
			case "us":
				officeID = "020001*";
				break;

			default:
				throw new Exception("Switch case implementation not found for Country : " + country);
			}
		}

		SearchClientCorporation clientCorporation = new SearchClientCorporation(con);

		Map<Integer, List<Integer>> clientCorporationContactMap = clientCorporation.getClientCorporationContacts(null,
				clientCustomerType, "Active", officeID, "0", "20");

		SearchClientContact clientContact = new SearchClientContact(con);
		for (Integer clientCorporationID : clientCorporationContactMap.keySet()) {

			List<Integer> contactList = clientCorporationContactMap.get(clientCorporationID);

			for (Integer clientID : contactList) {
				Map<Integer, String> contactDetails = clientContact.getClientContacts("" + clientID, "Active",
						"Orderer", "0", "10");
				if (null != contactDetails && !contactDetails.isEmpty()) {
					cReporter.info("Contact found " + clientID);
					return "" + clientID;
				}
			}
		}
		return null;
	}
}
