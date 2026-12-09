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
public class TestAdminRunVGBI extends BaseTest {

	//  @Test(groups = { "Barclays" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Charity BI" })
	@Title("Run Charity BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Charity")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringGrantApplicationsLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityAddressCheckboxField();
		bihome.setVolGrantApplications();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("CharitySnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
	}

	// @Test(groups = { "Barclays" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Charity BI save Data View" })
	@Title("Run Charity BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Charity")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringGrantApplicationsLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityAddressCheckboxField();
		bihome.setVolGrantApplications();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("CharityView");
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
	@Stories({ "Charity BI" })
	@Title("Run Charity BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Charity")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringGrantApplicationsLink();
		/*bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityAddressCheckboxField();
		bihome.setVolGrantApplications();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("CharityView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("CharitySnapshot");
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
	@Stories({ "Charity BI Verify Data View" })
	@Title("Run Charity BI Report and Verify Data View")
	@Description("This is Verify Data View for Charity")
	public void test_VGBIVerifyData() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringGrantApplicationsLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setCharityAddressCheckboxField();
		bihome.setVolGrantApplications();
		bihome.setOptionalFilter("VG ID");
		bihome.setInputOption("VG ID  ", "1");
		bihome.setOptionalFilter("Currency");
		bihome.setInputOption("Currency", "GBP");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("VG ID ", "1");
		bihome.verifyColumnValues("Currency", "GBP");
	}
}
