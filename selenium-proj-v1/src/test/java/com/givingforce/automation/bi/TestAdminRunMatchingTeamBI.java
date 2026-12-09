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

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

/**
 * @author rajeshpatil
 *
 */
public class TestAdminRunMatchingTeamBI extends BaseTest {

	//@Test(groups = { "Barclays" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Matching Team BI" })
	@Title("Run Matching Team BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Matching Team")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickMatchTeamingLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setMatchingApplication();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("MatchingTeamSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
	}

	//@Test(groups = { "Barclays" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Matching Team BI save Data View" })
	@Title("Run Matching Team BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Matching Team")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickMatchTeamingLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setMatchingApplication();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("MatchingTeamView");
		bihome.clickSaveViewButton(viewname);
		MyView view = bihome.clickMyViewsLink();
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

	@Test(groups = { "Barclays" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Matching Team BI" })
	@Title("Run Matching Team BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Matching Team")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickMatchTeamingLink();
		/*bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setMatchingApplication();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		Thread.sleep(5000);
		String viewname = bihome.getUniqueStringData("MatchingTeamView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("MatchingTeamSnapshot");
		bihome.clickSaveSnapshotButton(snap);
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
		new Login(driver).doLogIn("dhruvam", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);
	}


	//	@Test(groups = { "Barclays" }, priority = 3)
	@Features("BI Reports")
	@Stories({ "Matching Team BI Verify Data Based On Filter" })
	@Title("Matching Team BI Verify Data Based On Filter")
	@Description("This is Matching Team BI Verify Data Based On Filter")
	public void test_VerifyData() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickMatchTeamingLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setMatchingApplication();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.setOptionalFilter("Organisation ID");
		bihome.setInputOption("Organisation ID ", "1");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Organisation ID", "1");
	}
}
