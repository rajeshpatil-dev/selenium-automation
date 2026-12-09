/**
 *
 */
package com.givingforce.automation.bi;

import org.apache.log4j.Logger;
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
public class TestAdminRunUserSurvey extends BaseTest{
	Logger LOGGER = Logger.getLogger(TestAdminRunUserSurvey.class);

	//	@Test(priority = 1, groups = {"HSBC"})
	@Features("BI Reports")
	@Stories( "User Survey BI" )
	@Title("Run User Survey BI Report and Save, publish & View snapshot with Optional Filters.")
	@Description("This is Save, publish & View snapshot for User Survey with Optional Filters Country_group, Charity approved date, Legal Name")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickUserSurveyLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setOptionalFilter("Active");
		bihome.setSelectOption("Active","Yes");
		bihome.setOptionalFilter("Created Date");
		bihome.setDateOption("Created Date","Is Before",bihome.getCurrentDate(5));
		bihome.setOptionalFilter("User Name");
		bihome.setInputOption("User Name", "Test Name");
		Thread.sleep(50);
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("UserSurveySnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
		bihome.verifySelectOption("Active","Yes");
		bihome.verifyInputTextValue("User Name", "Test Name");
		Thread.sleep(50);
	}

	//	@Test(groups = { "HSBC"}, priority = 2)
	@Features("BI Reports")
	@Stories({ "User Survey BI save Data View" })
	@Title("Run User Survey BI Report and Save, publish & View Data View with Optional Filters.")
	@Description("This is Save, publish & View Data View for User Survey with Optional Filters User Type, Created Date, User Name")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickUserSurveyLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setOptionalFilter("User Type");
		bihome.setSelectOption("User Type","User");
		bihome.setOptionalFilter("Created Date");
		bihome.setDateOption("Created Date","Is Before",bihome.getCurrentDate(5));
		bihome.setOptionalFilter("User Name");
		bihome.setInputOption("User Name", "Test Name");
		Thread.sleep(50);
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("UserSurveyView");
		bihome.clickSaveViewButton(viewname);
		MyView view= bihome.clickMyViewsLink();
		view.searchMyView(viewname);
		view.publishSnapshot();
		view.signOut();
		new Login(driver).doLogIn("dhruvam", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);
		bihome.verifySelectOption("User Type","User");
		bihome.verifyInputTextValue("User Name", "Test Name");
		Thread.sleep(50);
	}

	@Test(priority = 1, groups = {"HSBC"})
	@Features("BI Reports")
	@Stories( "User Survey BI" )
	@Title("Run User Survey BI Report and Save, publish & View snapshot with Optional Filters.")
	@Description("This is Save, publish & View snapshot for User Survey with Optional Filters Country_group, Charity approved date, Legal Name")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickUserSurveyLink();
		/*bihome.setEmployeeDetailCheckboxField();
			bihome.setEmployeeInformationCheckboxField();*/
		bihome.setOptionalFilter("Active");
		bihome.setSelectOption("Active","Yes");
		bihome.setOptionalFilter("Created Date");
		bihome.setDateOption("Created Date","Is Before",bihome.getCurrentDate(5));
		bihome.setOptionalFilter("User Name");
		bihome.setInputOption("User Name", "Test Name");
		Thread.sleep(50);
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("UserSurveyView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("UserSurveySnapshot");
		bihome.clickSaveSnapshotButton(snap);
		Thread.sleep(5000);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
		bihome.verifySelectOption("Active","Yes");
		bihome.verifyInputTextValue("User Name", "Test Name");
		Thread.sleep(50);
		MyView view= bihome.clickMyViewsLink();
		view.searchMyView(viewname);
		view.publishSnapshot();
		view.signOut();
		new Login(driver).doLogIn("dhruvam", "sadmin");
		overviewPage.switchToAdmin();
		overviewPage.clickReportsLink();
		PublishedViews publishedview = bihome.clickPublishedViewsLink();
		publishedview.searchPublishedView(viewname);
		publishedview.viewSnapshot();
		publishedview.verifypublishedview(viewname);
		Thread.sleep(50);
	}
	//	@Test(groups = { "HSBC"}, priority = 3)
	@Features("BI Reports")
	@Stories({ "User Survey BI Verify Data" })
	@Title("Run User Survey BI Report and Verify Data  with Optional Filters.")
	@Description("This is Verify Data View for User Survey with Optional Filters Active,Created Date")
	public void test_volVerifyDataWithFilters() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickUserSurveyLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setOptionalFilter("User Type");
		bihome.setSelectOption("User Type","User");
		bihome.setOptionalFilter("Created Date");
		bihome.setDateOption("Created Date","Is Before",bihome.getCurrentDate(5));
		bihome.setOptionalFilter("User Name");
		bihome.setInputOption("User Name", "Test Name");
		Thread.sleep(50);
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.verifySelectOption("User Type","User");
		bihome.verifyInputTextValue("User Name", "Test Name");
		Thread.sleep(50);
	}
}
