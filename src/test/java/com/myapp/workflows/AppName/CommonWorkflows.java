package com.myapp.workflows.AppName;

import org.openqa.selenium.WebDriver;

import com.myapp.base.BaseWorkflow;

public class CommonWorkflows extends BaseWorkflow {

	// Max time to wait for Job to publish and status update - 10 min
	final int maxTimerInSecForPublish = 600;
	final int loopWaitTimer = 10;

	public boolean DontSaveProfile = false;

	public CommonWorkflows(WebDriver driver) {

		super(driver);
	}
}
