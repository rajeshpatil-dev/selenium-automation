/**
 *
 */
package com.givingforce.automation.bi;

import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.bi.BIHome;
import com.givingforce.automation.pages.bi.MySnapshot;
import com.givingforce.automation.pages.bi.MyView;
import com.givingforce.automation.pages.bi.PublishedSnapshots;
import com.givingforce.automation.pages.bi.PublishedViews;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

/**
 * @author rajeshpatil
 *
 */

public class TestAdminRunVolAppBI extends BaseTest {

	//	@Test(groups = { "Barclays","RBS","YBS","HSBC", "Britishgas","ELC", "GUCCI"}, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Application BI" })
	@Title("Run Volunteering Application BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Application")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringApplicationsLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityDetailsCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolApplicationSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();

	}

	//	@Test(groups = { "Barclays","RBS","YBS","HSBC", "Britishgas","ELC","GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Volunteering Application BI save Data View" })
	@Title("Run Volunteering Application BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Volunteering Application")
	public void test_volsaveview() throws Exception {
		try {
			Overview overviewPagea = new Overview(driver);
			overviewPagea.signOut();
			new Login(driver).doLogIn("sadmin", "sadmin");
			Overview overviewPage = new Overview(driver);
			overviewPage.switchToAdmin();
			BIHome bihome = overviewPage.clickReportsLink();
			bihome.clickBusinessIntelligenceHomeLink();
			bihome.clickVolunteeringApplicationsLink();
			bihome.setVolunteeringOpportunityCheckboxField();
			bihome.setVolApplicationAllCheckboxField();
			bihome.setCharityDetailsCheckboxField();
			bihome.setVolContactCheckField();
			bihome.setCharityDetailsCheckboxField();
			bihome.clickRunViewButton();
			bihome.selectAllField();
			String viewname = bihome.getUniqueStringData("VolApplicationView");
			bihome.clickSaveViewButton(viewname);
			MyView view= bihome.clickMyViewsLink();
			view.searchMyView(viewname);
			view.publishSnapshot();
			overviewPage.signOut();
			new Login(driver).doLogIn("dhruvam", "sadmin");
			overviewPage.switchToAdmin();
			overviewPage.clickReportsLink();
			PublishedViews publishedview = bihome.clickPublishedViewsLink();
			publishedview.searchPublishedView(viewname);
			publishedview.viewSnapshot();
			publishedview.verifypublishedview(viewname);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Test(groups = { "Barclays","RBS","YBS","HSBC", "Britishgas","ELC", "GUCCI"}, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Application BI" })
	@Title("Run Volunteering Application BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Application")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringApplicationsLink();
		/*bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityDetailsCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolApplicationView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("VolApplicationSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		Thread.sleep(5000);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
		MyView view= bihome.clickMyViewsLink();
		view.searchMyView(viewname);
		view.publishSnapshot();
		overviewPage.signOut();
		new Login(driver).doLogIn("dhruvam", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);
	}
	/*
	 *
	 * Click on Reports Link.**@return the BIHome
	 *
	 * class instance.*@throws InterruptedException
	 */
	public BIHome clickReportsLink() throws InterruptedException {
		// reports.click();
		driver.get(TestConfig.getProperty("application_url") + "/admin/bi");
		return new BIHome(driver);
	}
}
