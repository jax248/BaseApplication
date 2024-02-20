package com.myapp.workflows.AppName;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;

import com.myapp.base.BaseWorkflow;
import com.myapp.constants.AppURLs;
import com.myapp.constants.Global;
import com.myapp.pageobjects.AppName.Home_Page;
import com.myapp.pageobjects.AppName.Login_Page;
import com.myapp.reporter.Log;

public class Login extends BaseWorkflow {

	private Login_Page OLPage;
	private Home_Page OHPage;

	private HashMap<String, String> OStandardUserList = new HashMap<>();
	private HashMap<String, String> OAdminUserList = new HashMap<>();
	private HashMap<String, String> OLevel5UserList = new HashMap<>();
	private HashMap<String, String> OSuperAdminUserList = new HashMap<>();

	private static String loggedInUserName = null;

	public Login(WebDriver driver) throws Exception {

		super(driver);

		Log.debug("Inside Login Page Constructor");
		OLPage = new Login_Page(driver);
		OHPage = new Home_Page(driver);

		loadURL(AppURLs.bhURL);

		// Generate the UserHashmap

		if (Global.executionEnvironment.equals("DEV")) {
			///// @@@@@@@@@@@@@@@@@@@@ For Dev Environment
			///// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

			if (Global.applicationEnvironment.equals("HLT")) {
				// For standard users
				OStandardUserList.put("Sunbelt Nursing".toUpperCase(), "sunbelt.hc.adecco.dev");
				OStandardUserList.put("Soliant Nursing".toUpperCase(), "soliant.hc.adecco.dev");
				OStandardUserList.put("VocoVision".toUpperCase(), "vocovision.hc.adecco.dev");
				OStandardUserList.put("Bilingual Therapies".toUpperCase(), "bilingualtherapies.hc.adecco.dev");
				OStandardUserList.put("ProCare".toUpperCase(), "procare.hc.adecco.dev");
				OStandardUserList.put("Healthcare IT".toUpperCase(), "healthcareIT.hc.adecco.dev");
				OStandardUserList.put("Soliant Schools".toUpperCase(), "soliantschools.hc.adecco.dev");
				OStandardUserList.put("Sunbelt Schools".toUpperCase(), "sunbeltschools.hc.adecco.dev");
				OStandardUserList.put("Soliant Physicians".toUpperCase(), "soliantphysicians.hc.adecco.dev");

				// For Admin Users
				OAdminUserList.put("Healthcare Management".toUpperCase(), "hcmanagement.hc.adecco.dev");
			} else if (Global.applicationEnvironment.equals("GS")) {
				OStandardUserList.put("Raquel.Tyler".toUpperCase(), "Raquel.Tyler.gs.ado.dev");
				OStandardUserList.put("trivera.TEST8.ado.gs".toUpperCase(), "trivera.TEST8.ado.gs.dev");
				OStandardUserList.put("Charlotte.Yates".toUpperCase(), "Charlotte.Yates.gs.ado.dev");

				// For Admin Users
				OSuperAdminUserList.put("super.admin".toUpperCase(), "Adecco.SAU.ado.gs.dev");
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {

				OStandardUserList.put("canadasecurityofficer".toUpperCase(), "canadasecurityofficer.dev");
				OStandardUserList.put("canadamodisstandard".toUpperCase(), "canadamodisstandard.dev");
				OStandardUserList.put("modismanager".toUpperCase(), "modismanager.dev");
				OStandardUserList.put("modisNAM".toUpperCase(), "modisNAM.dev");
				OStandardUserList.put("modisops".toUpperCase(), "modisops.dev");
				OStandardUserList.put("modisGAM".toUpperCase(), "modisGAM.dev");
				OStandardUserList.put("modissales".toUpperCase(), "modissales.dev");
				OStandardUserList.put("modisreadonly".toUpperCase(), "modisreadonly.dev");
				OStandardUserList.put("modisrecruiter".toUpperCase(), "modisrecruiter.dev");
				OStandardUserList.put("modisrecruitercanvas".toUpperCase(), "modisrecruitercanvas.dev");
				OStandardUserList.put("modisuscanada".toUpperCase(), "modisuscanada.dev");
				OStandardUserList.put("modisroe".toUpperCase(), "modisroe.dev");

				// Prime user
				OStandardUserList.put("breistad".toUpperCase(), "breistad.dev");

				// Enterprise user
				OStandardUserList.put("ttorrance".toUpperCase(), "ttorrance.dev");

				// modisroe.dev

				// For Admin Users
				OAdminUserList.put("modissystemadmin".toUpperCase(), "modissystemadmin.dev");
				OAdminUserList.put("frontoffice".toUpperCase(), "frontoffice.dev");
			} else {
				throw new Exception("BH Environment name not found : " + Global.applicationEnvironment);
			}
		} else if (Global.executionEnvironment.equals("TRN")) {
			if (Global.applicationEnvironment.equals("GS")) {
				OStandardUserList.put("Rachel.Hawkins".toUpperCase(), "Rachel.Hawkins.gs.ado.train");
				OStandardUserList.put("automationuat1".toUpperCase(), "automationuat1");
				OStandardUserList.put("automationuat2".toUpperCase(), "automationuat2");
				OStandardUserList.put("automationuat3".toUpperCase(), "automationuat3");
				OStandardUserList.put("gs.standard.no.branch".toUpperCase(), "Kimberly.Garcia.gs.ado.qa");
				OStandardUserList.put("gs.standard.job.posting".toUpperCase(), "Nadja.AnthonyGatlin.gs.ado.qa");
				OStandardUserList.put("Charlotte.Yates".toUpperCase(), "Charlotte.Yates.gs.ado.dev");

				// For Admin Users
				OAdminUserList.put("gs.admin".toUpperCase(), "Raquel.Tyler.gs.ado.qa");

				OSuperAdminUserList.put("sautomationuat1".toUpperCase(), "sautomationuat1");
				OSuperAdminUserList.put("sautomationuat2".toUpperCase(), "sautomationuat2");
				OSuperAdminUserList.put("sautomationuat3".toUpperCase(), "sautomationuat3");
			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				OStandardUserList.put("Stephanie.Kempel".toUpperCase(), "stephanie.kempel.ado.ca.train");
			} else if (Global.applicationEnvironment.equals("HLT_SOLPH")) {
				OStandardUserList.put("Soliant Pharmacy".toUpperCase(), "soliantphar.hc.adecco.trn");

				OAdminUserList.put("Healthcare Management".toUpperCase(), "qatrainadmin.trn");
				OAdminUserList.put("Healthcare IT".toUpperCase(), "autohcITAdmin.trn");

				// For Levl5 Users
				OLevel5UserList.put("Healthcare IT".toUpperCase(), "autohcITlvl5.trn");
				OLevel5UserList.put("Level 5".toUpperCase(), "Level5.hc.adecco.trn");
			} else if (Global.applicationEnvironment.equals("HLT_RPH")) {
				OStandardUserList.put("RPH Pharmacy".toUpperCase(), "rph.hc.adecco.trn");

				OAdminUserList.put("Healthcare Management".toUpperCase(), "qatrainadmin.trn");
				OAdminUserList.put("Healthcare IT".toUpperCase(), "autohcITAdmin.trn");

				// For Levl5 Users
				OLevel5UserList.put("Healthcare IT".toUpperCase(), "autohcITlvl5.trn");
				OLevel5UserList.put("Level 5".toUpperCase(), "Level5.hc.adecco.trn");
			} else if (Global.applicationEnvironment.equals("HLT")) {
				OStandardUserList.put("Sunbelt Healthcare".toUpperCase(), "autosunhc.trn");
				OStandardUserList.put("Soliant Healthcare".toUpperCase(), "AutoSolhc.trn");
				OStandardUserList.put("VocoVision".toUpperCase(), "Autovocovision.trn");
				OStandardUserList.put("Bilingual Therapies".toUpperCase(), "Autobilitherapies.trn");
				OStandardUserList.put("ProCare".toUpperCase(), "Autoprocare.trn");
				OStandardUserList.put("Healthcare IT".toUpperCase(), "Autohcit.trn");
				OStandardUserList.put("Soliant Education".toUpperCase(), "Autosoledu.trn");
				OStandardUserList.put("Sunbelt Education".toUpperCase(), "Autosunbedu.trn");
				OStandardUserList.put("Soliant Physicians".toUpperCase(), "AutoSolPhy.trn");
				OStandardUserList.put("Soliant Pharmacy".toUpperCase(), "soliantphar.hc.adecco.trn");
				OStandardUserList.put("RPH Pharmacy".toUpperCase(), "rph.hc.adecco.trn");

				OLevel5UserList.put("Healthcare IT".toUpperCase(), "autohcITlvl5.trn");

				OAdminUserList.put("Healthcare Management".toUpperCase(), "qatrainadmin.trn");
				OAdminUserList.put("Healthcare IT".toUpperCase(), "autohcITAdmin.trn");

				// For Levl5 Users
				OLevel5UserList.put("Healthcare IT".toUpperCase(), "autohcITlvl5.trn");
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {

				OStandardUserList.put("canadasecurityofficer".toUpperCase(), "canadasecurityofficer.qa");
				OStandardUserList.put("canadamodisstandard".toUpperCase(), "canadamodisstandard.qa");
				OStandardUserList.put("modismanager".toUpperCase(), "modismanager.qa");
				OStandardUserList.put("modisNAM".toUpperCase(), "modisNAM.qa");
				OStandardUserList.put("modisops".toUpperCase(), "modisops.qa");
				OStandardUserList.put("modisGAM".toUpperCase(), "modisGAM.qa");
				OStandardUserList.put("modissales".toUpperCase(), "modissales.qa");
				OStandardUserList.put("modisreadonly".toUpperCase(), "modisreadonly.qa");
				OStandardUserList.put("modisrecruiter".toUpperCase(), "modisrecruiter.qa");
				OStandardUserList.put("modisrecruitercanvas".toUpperCase(), "modisrecruitercanvas.qa");
				OStandardUserList.put("modisuscanada".toUpperCase(), "modisuscanada.qa");
				OStandardUserList.put("modisroe".toUpperCase(), "modisroe.qa");

				// Prime user
				OStandardUserList.put("breistad".toUpperCase(), "breistad.qa");

				// Enterprise user
				OStandardUserList.put("ttorrance".toUpperCase(), "ttorrance.qa");

				// modisroe.dev

				// For Admin Users
				OAdminUserList.put("modissystemadmin".toUpperCase(), "modissystemadmin.qa");
				OAdminUserList.put("frontoffice".toUpperCase(), "frontoffice.qa");
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {
				OStandardUserList.put("standard".toUpperCase(), "qaFOStandard.sp.train");
				OStandardUserList.put("sheena.wright.sp".toUpperCase(), "sheena.wright.sp.train");
				OStandardUserList.put("standard.legal".toUpperCase(), "qaLegalStandard.sp.train");
				OStandardUserList.put("no.fo.legal".toUpperCase(), "Level1.hc.adecco.trn");
				OStandardUserList.put("tracy.roberts.sp".toUpperCase(), "tracy.roberts.sp.train");
				OStandardUserList.put("specialityops".toUpperCase(), "qaFOSpecialtyOps.sp.train");
				OStandardUserList.put("specialityapi".toUpperCase(), "qaFOSpecialtyAPI.sp.train");
				OStandardUserList.put("nationalops".toUpperCase(), "qaFONationalOps.sp.train");
				OAdminUserList.put("admin".toUpperCase(), "manish.agrawal.sp.train");
			} else if (Global.applicationEnvironment.equals("PS_LW5")) {
				OStandardUserList.put("standard".toUpperCase(), "qaLegalStandard.sp.train");
				OStandardUserList.put("advanceops".toUpperCase(), "qaLegalEnterprise.sp.train");

				// For Admin Users
				OAdminUserList.put("admin".toUpperCase(), "manish.agrawal.sp.train");
			} else if (Global.applicationEnvironment.equals("PS_FOW4_TAD")) {
				OStandardUserList.put("standard".toUpperCase(), "qaFOTADStandard.sp.train");
				OStandardUserList.put("specialityops".toUpperCase(), "qaFOTADSpecialtyOps.sp.train");
				OStandardUserList.put("nationalops".toUpperCase(), "qaFOTADNationalOps.sp.train");
				OStandardUserList.put("sheena.wright.sp".toUpperCase(), "qaFOTADStandard.sp.train");

				OAdminUserList.put("admin".toUpperCase(), "qaFOTADNationalOps.sp.train");
			} else if (Global.applicationEnvironment.equals("PS_LW5_TAD")) {
				OStandardUserList.put("standard".toUpperCase(), "qaLegalTADStandard.sp.train");
				OStandardUserList.put("advanceops".toUpperCase(), "qaLegalTADAdvancedOps.sp.train");

				// For Admin Users
				OAdminUserList.put("admin".toUpperCase(), "qaLegalTADSpecialtyOp.sp.train");
			} else {
				throw new Exception("BH Environment name not found : " + Global.applicationEnvironment);
			}
		} else if (Global.executionEnvironment.equals("STG")) {

			if (Global.applicationEnvironment.equals("HLT")) {
				// For standard users
				OStandardUserList.put("Sunbelt Healthcare".toUpperCase(), "sunbelt2.hc.adecco");

				// For Admin Users
				OAdminUserList.put("Healthcare Management".toUpperCase(), "adminlevel5.hc.ado.dev");
				OAdminUserList.put("Sunbelt Healthcare".toUpperCase(), "sunbeltadmin.adecco");

				// For Levl5 Users
				OLevel5UserList.put("ProCare".toUpperCase(), "L5Procare.hc.ado.dev");
			} else if (Global.applicationEnvironment.equals("GS")) {
				OStandardUserList.put("Nicole.Wolff".toUpperCase(), "Nicole.Wolff.gs.ado.qa");
				OStandardUserList.put("Nicole.Allen".toUpperCase(), "Nicole.Allen.gs.ado.qa");
				OStandardUserList.put("Carla.Lee".toUpperCase(), "Carla.Lee.gs.ado.qa");
				OStandardUserList.put("Raquel.Tyler".toUpperCase(), "Raquel.Tyler.gs.ado.qa");
				OStandardUserList.put("Lauren.Rotondo".toUpperCase(), "Lauren.Rotondo.gs.ado.qa");
				OStandardUserList.put("Charlotte.Yates".toUpperCase(), "Charlotte.Yates.gs.ado.dev");

				OAdminUserList.put("gs.admin".toUpperCase(), "QA.Admin.ado.qa");

				OSuperAdminUserList.put("super.admin".toUpperCase(), "adecco.SuperAdminUser.gs.qa");
			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				OStandardUserList.put("heather.malcolm".toUpperCase(), "heather.malcolm.ado.qa");
				OStandardUserList.put("amy.clemens".toUpperCase(), "amy.clemens.ado.qa");
				OStandardUserList.put("richard.wells".toUpperCase(), "richard.wells.ado.qa");
				OStandardUserList.put("sohail.dossani".toUpperCase(), "sohail.dossani.ado.qa");
				OStandardUserList.put("theresa.bell".toUpperCase(), "theresa.bell.ado.qa");
				OStandardUserList.put("bhview".toUpperCase(), "bhview.ado.gs.qa");
				OStandardUserList.put("bhpower".toUpperCase(), "bhpower.ado.qs.qa");
				OStandardUserList.put("francois.laplante".toUpperCase(), "francois.laplante.ado.qa");
				OStandardUserList.put("Joseph.Caporicci".toUpperCase(), "Joseph.Caporicci.ado.qa");

				OAdminUserList.put("QA.Admin".toUpperCase(), "QA.Admin.ado.qa");
				OSuperAdminUserList.put("super.admin".toUpperCase(), "adecco.SuperAdminUser.gs.qa");
			} else if (Global.applicationEnvironment.equals("GS_CA_FPL")) {
				OStandardUserList.put("genevieve.ferlatte".toUpperCase(), "genevieve.ferlatte.ado.qa");
				OStandardUserList.put("francois.laplante".toUpperCase(), "francois.laplante.ado.qa");

				OAdminUserList.put("QA.Admin".toUpperCase(), "QA.Admin.ado.qa");
				OAdminUserList.put("QAFrenchmanager".toUpperCase(), "QAFrenchmanager.ca.ado.qa");
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {

				OStandardUserList.put("canadasecurityofficer".toUpperCase(), "canadasecurityofficer.qa");
				OStandardUserList.put("canadamodisstandard".toUpperCase(), "canadamodisstandard.qa");
				OStandardUserList.put("modismanager".toUpperCase(), "modismanager.qa");
				OStandardUserList.put("modisNAM".toUpperCase(), "modisNAM.qa");
				OStandardUserList.put("modisops".toUpperCase(), "modisops.qa");
				OStandardUserList.put("modisGAM".toUpperCase(), "modisGAM.qa");
				OStandardUserList.put("modissales".toUpperCase(), "modissales.qa");
				OStandardUserList.put("modisreadonly".toUpperCase(), "modisreadonly.qa");
				OStandardUserList.put("modisrecruiter".toUpperCase(), "usmodisstandard.qa");
				OStandardUserList.put("modisrecruitercanvas".toUpperCase(), "modisrecruitercanvas.qa");
				OStandardUserList.put("modisroe".toUpperCase(), "modisroe.qa");
				OStandardUserList.put("modisuscanada".toUpperCase(), "modisuscanada.qa");
				// tgrim.mod.qa/Welcome2018@!
				OStandardUserList.put("modis".toUpperCase(), "tgrim.mod.qa");

				// Prime user
				OStandardUserList.put("breistad".toUpperCase(), "breistad.qa");

				// Enterprise user
				OStandardUserList.put("ttorrance".toUpperCase(), "ttorrance.qa");

				// For Admin Users
				OAdminUserList.put("modissystemadmin".toUpperCase(), "modissystemadmin.qa");
				OAdminUserList.put("frontoffice".toUpperCase(), "modisfrontoffice.qa");
				// blynch.mod.qa/Welcome2018@!
				OAdminUserList.put("blynch.mod".toUpperCase(), "blynch.mod.qa");
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {

				OStandardUserList.put("standard".toUpperCase(), "qaFOProduction.sp.qa");
				OStandardUserList.put("specialityops".toUpperCase(), "qaFOSpecialtyOps.sp.qa");
				OStandardUserList.put("specialityapi".toUpperCase(), "qaFOSpecialtyAPI.sp.qa");
				OStandardUserList.put("nationalops".toUpperCase(), "qaFONationalOps.sp.qa");

				// qaFONationalOps.sp.qa

				// For Admin Users
				OAdminUserList.put("admin".toUpperCase(), "manish.agrawal.sp.qa");

			} else if (Global.applicationEnvironment.equals("PS_LW5")) {

				OStandardUserList.put("standard".toUpperCase(), "qaLegalStandard.sp.qa");
				OStandardUserList.put("advanceops".toUpperCase(), "qaLegalAdvancedOps.sp.qa");

				// For Admin Users
				OAdminUserList.put("admin".toUpperCase(), "manish.agrawal.sp.qa");
			} else {
				throw new Exception("BH Environment name not found : " + Global.applicationEnvironment);
			}
		} else {
			throw new Exception("Global Environment name not found : " + Global.executionEnvironment);
		}

	}

	public Home_Page LoginToBullhornWithStandardUser() throws Exception {
		return LoginToBullhornWithStandardUser("ANY");
	}

	public Home_Page LoginToBullhornWithSuperAdmin() throws Exception {
		return LoginToBullhornWithSuperAdmin("ANY");
	}

	public Home_Page LoginToBullhornWithAdminUser() throws Exception {
		return LoginToBullhornWithAdminUser("ANY");
	}

	public Home_Page LoginToBullhornWithLevel5User() throws Exception {
		return LoginToBullhornWithLevel5User("ANY");
	}

	public Home_Page LoginToBullhorn(String UserName, String Password) throws Exception {

		Log.debug("Going to login with the user name  :: " + UserName + " and Password :: " + Password);
		boolean result;

		OLPage.get();
		result = OLPage.LoginToBullhorn(UserName, Password);
		if (result) {
			OHPage.get();
			if (!OHPage.PageLoadResult)
				cReporter.fail("Login failed. Home page not loaded");
			else
				Log.debug("Login success. Loaded home page");
			return OHPage;
		} else {

			cReporter.fail("Login failed.");
			return null;

		}
	}

	/* Work flow with variable user name and password Level5 User Type */
	public Home_Page LoginToBullhornWithLevel5User(String DepartmentName) throws Exception {

		Home_Page result;

		switch (DepartmentName.toUpperCase()) {
		case "ANY":
			result = LoginToBullhorn(OLevel5UserList.get("Healthcare IT".toUpperCase()), "Adecco2017!");
			break;
		default:
			result = LoginToBullhorn(OLevel5UserList.get(DepartmentName.toUpperCase()), "Adecco2017!");
			break;
		}

		return result;
	}

	/* Work flow with variable user name and password Standard User Type */
	public Home_Page LoginToBullhornWithStandardUser(String departmentName) throws Exception {

		String userName = null;
		String password = null;

		switch (departmentName.toUpperCase()) {
		case "ANY":
			if (Global.applicationEnvironment.equals("HLT")) {
				userName = OStandardUserList.get("Sunbelt Healthcare".toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("HLT_SOLPH")) {
				userName = OStandardUserList.get("Soliant Pharmacy".toUpperCase());
				password = "Adecco2018!";
			} else if (Global.applicationEnvironment.equals("HLT_RPH")) {
				userName = OStandardUserList.get("RPH Pharmacy".toUpperCase());
				password = "Adecco2018!";
			} else if (Global.applicationEnvironment.equals("GS")) {
				if (Global.executionEnvironment.equalsIgnoreCase("TRN")) {
					userName = OStandardUserList.get("Rachel.Hawkins".toUpperCase());
					password = "Adecco2020!";
				} else {
					userName = OStandardUserList.get("Lauren.Rotondo".toUpperCase());
					password = "Welcome2019!";
					loggedInUserName = "Lauren Rotondo";
				}
			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				if (Global.executionEnvironment.equalsIgnoreCase("TRN")) {
					userName = OStandardUserList.get("Stephanie.Kempel".toUpperCase());
					password = "TempPass5678!";
				} else {
					userName = OStandardUserList.get("amy.clemens".toUpperCase());
					password = "Adecco2019!";
					loggedInUserName = "Amy Clemens";
				}
			} else if (Global.applicationEnvironment.equals("GS_CA_FPL")) {
				userName = OStandardUserList.get("genevieve.ferlatte".toUpperCase());
				password = "Adecco2019!";
				loggedInUserName = "Genevieve Ferlatte";
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {
				userName = OStandardUserList.get("modis".toUpperCase());
				password = "Welcome2019!";
				loggedInUserName = "Trisha Grim";
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {
				userName = OStandardUserList.get("standard".toUpperCase());
				password = "AdeccoFOL2019!";
			} else if (Global.applicationEnvironment.equals("PS_LW5")) {
				userName = OStandardUserList.get("standard".toUpperCase());
				password = "AdeccoFOL2020!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4_TAD")) {
				userName = OStandardUserList.get("standard".toUpperCase());
				password = "TAD@2019";
			} else if (Global.applicationEnvironment.equals("PS_LW5_TAD")) {
				userName = OStandardUserList.get("standard".toUpperCase());
				password = "TAD@2019";
			}
			break;
		default:
			if (Global.applicationEnvironment.equals("HLT")) {
				password = "Adecco2019!";
				if (departmentName.equals("Soliant Pharmacy") || departmentName.equals("RPH Pharmacy")) {
					password = "Adecco2018!";
				}
				userName = OStandardUserList.get(departmentName.toUpperCase());
			} else if (Global.applicationEnvironment.equals("GS")) {

				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "Welcome2019!";
				if (departmentName.contains("Nicole.Wolff")) {
					password = "Welcome2018!";
				}

			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("GS_CA_FPL")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "Welcome2019!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				if (Global.executionEnvironment.equals("TRN")) {
					String depName = departmentName.toLowerCase();
					password = null;
					switch (depName) {
					case "standard.legal":
					case "specialityops":
					case "standard":
						password = "AdeccoFOL2019!";
						break;
					case "no.fo.legal":
						password = "Adecco2019!";
						break;
					case "sheena.wright.sp":
						password = "Adecco2018!";
						break;
					case "tracy.roberts.sp":
						password = "Adecco2018!";
						break;
					default:
						password = "AdeccoFOL2018!";
						break;
					}
				} else {

					password = "AdeccoFOL2018!";
				}
			} else if (Global.applicationEnvironment.equals("PS_LW5")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "AdeccoFOL2018!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4_TAD")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "TAD@2019";
			} else if (Global.applicationEnvironment.equals("PS_LW5_TAD")) {
				userName = OStandardUserList.get(departmentName.toUpperCase());
				password = "TAD@2019";
			}
			break;
		}

		if (null == userName) {
			cReporter.fail("Username not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		if (null == password) {
			cReporter.fail("Password not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		cReporter.info("Loggin in with User name [" + userName + "] and Password [" + password + "]");
		return LoginToBullhorn(userName, password);
	}

	public Home_Page LoginToBullhornWithSuperAdmin(String departmentName) throws Exception {

		String userName = null;
		String password = null;

		switch (departmentName.toUpperCase()) {
		case "ANY":
			if (Global.applicationEnvironment.equals("GS")) {
				if (Global.executionEnvironment.equals("TRN")) {
					userName = OSuperAdminUserList.get("super.admin".toUpperCase());
					password = "Welcome2018!";
				} else if (Global.executionEnvironment.equals("DEV")) {
					userName = OSuperAdminUserList.get("super.admin".toUpperCase());
					password = "Welcome2018!";
				} else if (Global.executionEnvironment.equals("STG")) {
					userName = OSuperAdminUserList.get("super.admin".toUpperCase());
					password = "Welcome2019!";
				}
			}

			if (Global.applicationEnvironment.equals("GS_CA")) {
				if (Global.executionEnvironment.equals("STG")) {
					userName = OSuperAdminUserList.get("super.admin".toUpperCase());
					password = "Welcome2019!";
				}
			}

			break;
		default:
			if (Global.applicationEnvironment.equals("GS")) {
				userName = OSuperAdminUserList.get(departmentName.toUpperCase());
				password = "Welcome2019!";
			}
			if (Global.applicationEnvironment.equals("GS_CA")) {
				userName = OSuperAdminUserList.get(departmentName.toUpperCase());
				password = "Welcome2019!";
			}
			break;
		}

		if (null == userName) {
			cReporter.fail("Username not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		if (null == password) {
			cReporter.fail("Password not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		cReporter.info("Loggin in with User name [" + userName + "] and Password [" + password + "]");
		return LoginToBullhorn(userName, password);
	}

	/* Work flow with variable user name and password Admin user type */
	public Home_Page LoginToBullhornWithAdminUser(String departmentName) throws Exception {

		String userName = null;
		String password = null;

		switch (departmentName.toUpperCase()) {
		case "ANY":
			if (Global.applicationEnvironment.equals("HLT")) {
				userName = OAdminUserList.get("Healthcare Management".toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {
				userName = OAdminUserList.get("modissystemadmin".toUpperCase());
				password = "Welcome2019!";
			} else if (Global.applicationEnvironment.equals("GS")) {
				userName = OAdminUserList.get("gs.admin".toUpperCase());
				password = "Adecco2019!";
				loggedInUserName = "QA.Admin.ado.qa";
			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				userName = OAdminUserList.get("QA.Admin".toUpperCase());
				password = "Adecco2019!";
				loggedInUserName = "QA.Admin.ado.qa";
			} else if (Global.applicationEnvironment.equals("GS_CA_FPL")) {
				userName = OAdminUserList.get("QA.Admin".toUpperCase());
				password = "Adecco2019!";
				loggedInUserName = "QA.Admin.ado.qa";
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {
				userName = OAdminUserList.get("admin".toUpperCase());
				password = "AdeccoFOL2019!";
			} else if (Global.applicationEnvironment.equals("PS_LW5")) {
				userName = OAdminUserList.get("admin".toUpperCase());
				password = "AdeccoFOL2019!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4_TAD")) {
				userName = OAdminUserList.get("admin".toUpperCase());
				password = "TAD@2019";
			} else if (Global.applicationEnvironment.equals("PS_LW5_TAD")) {
				userName = OAdminUserList.get("admin".toUpperCase());
				password = "TAD@2019";
			}
			break;
		default:
			if (Global.applicationEnvironment.equals("HLT")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "Adecco2017!";
			} else if (Global.applicationEnvironment.equals("PS_MW2")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "Welcome2019!";
			} else if (Global.applicationEnvironment.equals("GS")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "Welcome2017!";
			} else if (Global.applicationEnvironment.equals("GS_CA")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("GS_CA_FPL")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "Adecco2019!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "AdeccoFOL2019!";
			} else if (Global.applicationEnvironment.equals("PS_LW5")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "AdeccoFOL2018!";
			} else if (Global.applicationEnvironment.equals("PS_FOW4_TAD")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "TAD@2019";
			} else if (Global.applicationEnvironment.equals("PS_LW5_TAD")) {
				userName = OAdminUserList.get(departmentName.toUpperCase());
				password = "TAD@2019";
			}
			break;
		}

		if (null == userName) {
			cReporter.fail("Username not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		if (null == password) {
			cReporter.fail("Password not found. Execution environemnt : " + Global.executionEnvironment
					+ ", Application environment : " + Global.applicationEnvironment + ", and Department : "
					+ departmentName, true);
			return null;
		}

		cReporter.info("Loggin in with User name [" + userName + "] and Password [" + password + "]");
		return LoginToBullhorn(userName, password);
	}

	public static String getLoggedInUserName() throws Exception {
		if (loggedInUserName == null) {
			throw new Exception("Logged In User name not found. Please add this in Login workflow");
		}
		return loggedInUserName;
	}
}
