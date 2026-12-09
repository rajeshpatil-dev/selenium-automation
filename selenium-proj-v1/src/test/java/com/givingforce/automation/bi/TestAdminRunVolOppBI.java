package com.givingforce.automation.bi;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.bi.BIHome;
import com.givingforce.automation.pages.bi.MySnapshot;
import com.givingforce.automation.pages.bi.MyView;
import com.givingforce.automation.pages.bi.PublishedSnapshots;
import com.givingforce.automation.pages.bi.PublishedViews;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminRunVolOppBI extends BaseTest {

	//	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Opportunity BI" })
	@Title("Run Volunteering Opportunity BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Opportunity")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringOpportunitiesLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolunteeringContactCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();

	}

	//	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Volunteering Opportunity BI save Data View" })
	@Title("Run Volunteering Opportunity BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Volunteering Opportunity")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringOpportunitiesLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolunteeringContactCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolSnapshot");
		bihome.clickSaveViewButton(viewname);
		MyView view = bihome.clickMyViewsLink();
		view.searchMyView(viewname);
		view.publishSnapshot();
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);
	}

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Opportunity BI" })
	@Title("Run Volunteering Opportunity BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Opportunity")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringOpportunitiesLink();
		/*bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolunteeringContactCheckboxField();
		bihome.setCharityAddressCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolSnapshot");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("VolSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		Thread.sleep(5000);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
		MyView view = bihome.clickMyViewsLink();
		view.searchMyView(viewname);
		view.publishSnapshot();
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);

	}

	/*
	 * * Date of change : 26-FEB-2019 Usage : This method is used for Creating Open
	 * Team Opportunity with suggesting charity volunteering module Modification
	 * History : Changed function : Modified By * :Rajesh Patil
	 */

	@Test(dataProvider = "getTestOpenTeamData", priority = 3, groups = { "Bigco", "Admin", "ABC" })
	@Title("Create an Open Team Opportunity & verify data in BI Report")
	@Features("BI Reports")
	@Description("Create Open Team Opportunity and verify data BI Report")
	@Stories({ "Create Open Team Opportunity and verify data BI Report" })
	private void test_suggestCharityOpenTeam(@Parameter Map<String, String> data) throws Exception {

	}

	@DataProvider(name = "getTestOpenTeamData")
	public Object[][] getTestData() throws IOException {
		return Util.getTestData(BasePage.getVolTestData() + "UserOpenTeam.xlsx");
	}
}