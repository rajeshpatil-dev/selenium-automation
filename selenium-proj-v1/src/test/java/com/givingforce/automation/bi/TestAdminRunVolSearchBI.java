/**
 *
 */
package com.givingforce.automation.bi;

import java.io.IOException;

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
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

/**
 * @author rajeshpatil
 *
 */
public class TestAdminRunVolSearchBI extends BaseTest {
	// @Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Search BI" })
	@Title("Run Volunteering Search BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Search")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSearchesLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setVolunteeringSearchCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolSearchSnapshot");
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
	@Stories({ "Volunteering Search BI save Data View" })
	@Title("Run Volunteering Search BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Volunteering Search")
	public void test_volsaveview1() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSearchesLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setVolunteeringSearchCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolSearchView");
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
	@Stories({ "Volunteering Search BI" })
	@Title("Run Volunteering Search BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Search")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSearchesLink();
		/*bihome.setEmployeeDetailCheckboxField();
        bihome.setEmployeeInformationCheckboxField();
        bihome.setVolunteeringSearchCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("VolSearchView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("VolSearchSnapshot");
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

	//@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC","GUCCI" }, priority = 3, dataProvider = "getTestOpenIndData")
	@Features("BI Reports")
	@Stories({ "Volunteering Search BI Verify Data View" })
	@Title("Run Volunteering Search BI Report and Verify Data View")
	@Description("This is Verify Data View for Volunteering Search")
	public void test_volSearchBIVerifyData() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSearchesLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setVolunteeringSearchCheckboxField();
		bihome.setOptionalFilter("User Id");
		bihome.setInputOption("User Id ", "2");
		bihome.setOptionalFilter("Is Anonymous");
		bihome.setSelectOption("Is Anonymous ", "Yes");
		bihome.setOptionalFilter("Searched Date ");
		bihome.setDateOption("Start Date", "Is After", "9/Jan/2018");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("User Id ", "2");
		bihome.verifyColumnValues("Is Anonymous ", "Yes");
		bihome.verifyColumnValues("Start Date", "9/Jan/2018");
	}

	@DataProvider(name = "getTestOpenIndData")
	public Object[][] getTestData() throws IOException {
		return Util.getTestData(BasePage.getVolTestData() + "OpenIndividual.xlsx");
	}
}
