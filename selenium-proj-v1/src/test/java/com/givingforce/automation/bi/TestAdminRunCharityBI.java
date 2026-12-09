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
public class TestAdminRunCharityBI extends BaseTest {

	//  @Test(groups = { "Barclays", "Britishgas", "HSBC", "ELC", "RBS", "GUCCI" }, priority = 1)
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
		bihome.clickCharityLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setCharityAddressCheckboxField();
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

	//	@Test(groups = { "Barclays", "Britishgas", "HSBC", "ELC", "RBS", "GUCCI" }, priority = 1)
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
		bihome.clickCharityLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setCharityAddressCheckboxField();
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

	@Test(groups = { "Barclays", "Britishgas", "HSBC", "ELC", "RBS", "GUCCI" }, priority = 1)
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
		bihome.clickCharityLink();
		/*bihome.setCharityDetailsCheckboxField();
		bihome.setCharityAddressCheckboxField();*/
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
		/*bihome.clickOnExportButton();
		bihome.clickOnExcelToPdfButton();
		bihome.clickOnExportToExcel();*/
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
		/*bihome.clickRunViewButton();
		bihome.clickOnExportButton();
		bihome.clickOnExcelToPdfButton();
		bihome.clickOnExportToExcel();*/
	}


	//	@Test(groups = { "Barclays", "Britishgas", "HSBC", "ELC", "RBS", "GUCCI"}, priority = 3)
	@Features("BI Reports")
	@Stories({ "Charity BI Verify Data with optional filters" })
	@Title("Run Charity BI Report Verify Data with optional filters")
	@Description("This is Verify Data with optional filters for Charity")
	public void test_VerifyData() throws InterruptedException {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCharityLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setOptionalFilter("Organisation ID");
		bihome.setInputOption("Organisation ID", "1");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Organisation ID", "1");
	}

	//	@Test(groups = { "Barclays", "Britishgas", "HSBC", "ELC", "RBS", "GUCCI","aaaa"}, priority = 4)
	@Features("BI Reports")
	@Stories({ "Charity BI Export to PDF and XML" })
	@Title("Charity BI Export to PDF and XML")
	@Description("This is Charity BI Export to PDF and XML")
	public void test_ExportToPDf() throws InterruptedException {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickCharityLink();
		bihome.setCharityDetailsCheckboxField();
		bihome.setOptionalFilter("Organisation ID");
		bihome.setInputOption("Organisation ID", "1");
		bihome.setOptionalFilter("Legal Name");
		bihome.setInputOption("Legal Name", "My Giving Account");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.clickOnExportButton();
		//bihome.clickOnExcelToPdfButton();
		bihome.clickOnExportToExcel();
	}
}
