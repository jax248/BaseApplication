package com.myapp.tests.AppName.RestAPI;

import java.util.Map;

import org.testng.annotations.Test;

import com.myapp.base.BaseAPITest;
import com.myapp.constants.Global;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.SAFReporter;
import com.myapp.restapi.RestConnector;
import com.myapp.restapi.AppName.Login;
import com.myapp.workflows.AppName.RestWorkflow;

public class JobCreatePost extends BaseAPITest {

	@Test(groups = { "job.posting.adecco.ca" })
	public void jobPostingAdeccoCA() throws Exception {

		String TestCaseName = "Job Posting - Adecco CA";

		SAFReporter cReporter = getSAFReporter();
		cReporter.createTest(TestCaseName);

		RestConnector con = RestConnector.getInstance().init(false);
		Login bhLogin = new Login(con);
		bhLogin.loginToBHWithGSCA();

		String fileName = "JobOrderDetails_AdeccoCA";

		RestWorkflow workFlow = new RestWorkflow(con);
		Map<String, String> jobData = workFlow.createAndPublishJobOrder("CA", null, "23579370", "430168", "18657943",
				"23579370", "18657943", "2001116", "Accepting Candidates");

		String workpacePath = Global.WorkspaceFolderPath;
		workpacePath = CommonUtils.getParentFolderPath(workpacePath);
		String filePath = workpacePath + "\\ExecutionResults\\" + CommonUtils.removeInvalidCharsForFile(fileName)
				+ ".txt";

		CommonUtils.writeMapToTextFile(jobData, filePath);
		cReporter.info("Writing file to path : " + filePath);
	}
}
