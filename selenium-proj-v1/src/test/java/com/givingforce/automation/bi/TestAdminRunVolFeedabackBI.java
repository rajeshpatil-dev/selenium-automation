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
public class TestAdminRunVolFeedabackBI extends BaseTest {

	//  @Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback BI" })
	@Title("Run Volunteering Feedback BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Feedback")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolFeedbackSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
	}

	// @Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback BI save Data View" })
	@Title("Run Volunteering Feedback BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Volunteering Feedback")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolFeedbackView");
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

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback BI" })
	@Title("Run Volunteering Feedback BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Feedback")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackLink();
		/*bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolFeedbackView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("VolFeedbackSnapshot");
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

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 3)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback BI Report And Validate Data Based on Optional Filter" })
	@Title("Run Volunteering Feedback BI Report And Validate Data Based on Optional Filter")
	@Description("This is Run Volunteering Feedback BI Report And Validate Data Based on Optional Filter")
	public void test_volFeedBackBIDataValidation() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackLink();
		/*bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();*/
		bihome.setOptionalFilter("Opportuntity ID");
		bihome.setInputOption("Opportuntity ID", "1");
		bihome.setSelectOption("Is Anonymous ", "Yes");
		bihome.verifySelectOption("Is Anonymous ", "Yes");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Is Anonymous ", "Yes");
		bihome.verifyColumnValues("Opportuntity ID", "1");
	}
}
