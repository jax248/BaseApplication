package com.myapp.tests.AppName.RestAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;
import com.myapp.restapi.AppName.Search.SearchCandidate;

public class VerifyWebApplyCandidate extends BaseAPITest {

	@Test(groups = { "verify.active.apply.candidate.adecco.ca" })
	public void verifyActiveApplyCandidateAdeccoCA() throws Exception {

		String TestCaseName = "Verify Active Apply candidate - Adecco CA";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithGSCA();

		String fileName = "AdeccoCA_BH_Active";
		searchCandidate(con, fileName);
	}

	@Test(groups = { "verify.passive.apply.candidate.adecco.ca" })
	public void verifyPassiveApplyCandidateAdeccoCA() throws Exception {

		String TestCaseName = "Verify Passive Apply candidate - Adecco CA";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithGSCA();

		String fileName = "AdeccoCA_BH_Passive";
		searchCandidate(con, fileName);
	}

	@Test(groups = { "verify.active.apply.candidate.adecco.us" })
	public void verifyActiveApplyCandidateAdeccoUS() throws Exception {

		String TestCaseName = "Verify Active Apply candidate - Adecco US";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithGSUS();

		String fileName = "AdeccoUS_BH_Active";
		searchCandidate(con, fileName);
	}

	@Test(groups = { "verify.passive.apply.candidate.adecco.us" })
	public void verifyPassiveApplyCandidateAdeccoUS() throws Exception {

		String TestCaseName = "Verify Passive Apply candidate - Adecco US";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithGSUS();

		String fileName = "AdeccoUS_BH_Passive";
		searchCandidate(con, fileName);
	}

	private void searchCandidate(RestConnector con, String fileName) throws Exception {

		SAFReporter cReporter = getSAFReporter();

		// Read from file
		String workpacePath = Global.WorkspaceFolderPath;
		workpacePath = CommonUtils.getParentFolderPath(workpacePath);
		String readFilePath = workpacePath + "\\ExecutionResults\\" + CommonUtils.removeInvalidCharsForFile(fileName)
				+ ".txt";

		cReporter.info("Reading file from Path : " + readFilePath);
		Map<String, String> candidateData = CommonUtils.readTextFile(readFilePath);
		String emailID = candidateData.get("Email");

		if (null == emailID) {
			cReporter.fail("Not able to get Email ID for Web Applied candidate", true);
		}

		SearchCandidate can = new SearchCandidate(con);
		if (!can.waitForCandidateToSynch(emailID)) {
			cReporter.fail("Candidate not synched to BH - Failed. WebApplied Email ID : " + emailID, true);
		}
		cReporter.pass("Candidate synched to BH - Passed. WebApplied Email ID : " + emailID);

		List<Integer> bhIDList = can.getCandidateBHID();
		if (null == bhIDList || bhIDList.isEmpty()) {
			cReporter.fail("BH ID not found - Failed. WebApplied Email ID : " + emailID, true);
		}
		cReporter.pass("BH ID found - Passed. BH ID List: " + Arrays.toString(bhIDList.toArray()));
	}
}
