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
public class TestAdminRunCxMFBI extends BaseTest {

	//  @Test(groups = { "Barclays" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "CaptureX Matching BI" })
	@Title("Run CaptureX Matching BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for CaptureX Matching")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCXMatching();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setMatchingApplication();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("CaptureXMatchingSnapshot");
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
	@Stories({ "CaptureX Matching BI save Data View" })
	@Title("Run CaptureX Matching BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for CaptureX Matching")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCXMatching();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setMatchingApplication();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("CaptureXMatchingView");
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
	@Stories({ "CaptureX Matching BI" })
	@Title("Run CaptureX Matching BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for CaptureX Matching")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCXMatching();
		/*bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setMatchingApplication();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("CaptureXMatchingView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("CaptureXMatchingSnapshot");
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
	@Stories({ "CaptureX Matching BI save Data View" })
	@Title("Run CaptureX Matching BI Report and Verify Data View")
	@Description("This is Verify Data View for CaptureX Matching")
	public void test_volMFBIVerifyData() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCXMatching();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setMatchingApplication();
		bihome.setOptionalFilter("Event Name");
		bihome.setInputOption("Event Name", "event");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Event Name", "event");
	}
}
