package com.myapp.gridapi;

import java.net.URL;
import java.util.Arrays;
import java.util.Map;

import com.myapp.constants.Grid;
import com.myapp.libraries.CommonUtils;
import com.myapp.reporter.Log;

public class HubManager {

	public static void main(String[] args) throws Exception {

		String hubList = "10.11.227.16:4444,10.11.227.31:4444";
		String[] hubArray = hubList.split(",");
		Grid.seleniumHostList = Arrays.asList(hubArray);

		getFreeHubURLWithWait();
	}

	public static String getFreeHubURLWithWait() throws Exception {

		HubDetailsAPI hubDetailsAPI = new HubDetailsAPI();

		String hubURL = null;
		for (int i = 0; i < Grid.maxWaitForHubToFreeInSec; i = i + 10) {
			Map<String, Integer> freeSlotMap = hubDetailsAPI.getFreeSlotCount();
			Log.debug("Response Map Count : " + freeSlotMap.size());

			if (freeSlotMap.size() <= 0) {
				throw new Exception("No HUB foudn to execute tests. Please check configuration!");
			}

			for (Map.Entry<String, Integer> entry : freeSlotMap.entrySet()) {
				String hubAPIURL = entry.getKey();
				URL url = new URL(hubAPIURL);
				hubURL = "http://" + url.getHost() + ":" + url.getPort() + "/wd/hub";
				int freeSlotCount = entry.getValue();
				Log.debug("Hub URL : " + hubURL + ", Free Slot Count : " + freeSlotCount);

				if (freeSlotCount > 0)
					return hubURL;
			}

			Log.debug("No hub free now! Waiting for 10 seconds before checking again");
			CommonUtils.manualWait(10);
		}

		Log.debug("Sending request to Hub Queue");
		return hubURL;
	}
}
