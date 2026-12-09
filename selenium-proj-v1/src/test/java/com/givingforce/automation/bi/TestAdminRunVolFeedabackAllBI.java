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

public class TestAdminRunVolFeedabackAllBI extends BaseTest {

	//  @Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback All BI" })
	@Title("Run Volunteering Feedback All BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Feedback All")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackAllLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolFeedbackAllSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();

	}

	//  @Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback All BI save Data View" })
	@Title("Run Volunteering Feedback All BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Volunteering Feedback All")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackAllLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolFeedbackAllView");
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

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback All BI" })
	@Title("Run Volunteering Feedback All BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Feedback All")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackAllLink();
		/*bihome.setCharityDetailsCheckboxField();
        bihome.setVolContactCheckField();
        bihome.setVolunteeringOpportunityCheckboxField();
        bihome.setVolApplicationAllCheckboxField();
        bihome.setEmployeeDetailCheckboxField();
        bihome.setCharityAddressCheckboxField();
        bihome.setEmployeeInformationCheckboxField();
        bihome.setHoursCheckboxField();
        bihome.setQuestionsCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolFeedbackAllView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("VolFeedbackAllSnapshot");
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

	//	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "GUCCI","Bigco" }, priority = 3)
	@Features("BI Reports")
	@Stories({ "Volunteering Feedback All  BI Report And Validate Data Based on Optional Filter" })
	@Title("Run Volunteering Feedback All BI Report and Save, publish & View Data View")
	@Description("This is Run Volunteering Feedback All  BI Report And Validate Data Based on Optional Filter")
	public void test_volFeedbackAllVerifyData() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringFeedbackAllLink();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setQuestionsCheckboxField();
		bihome.setDateOption("Start Date", "Is After", "12/Mar/2019");
		bihome.setSelectOption("Status ", "Active");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Start Date", "12/Mar/2019");
		bihome.verifyColumnValues("Status", "Active");
	}
}
