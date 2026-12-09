/**
 *
 */
package com.givingforce.automation.bi;

import java.util.Map;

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
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

/**
 * @author rajeshpatil
 *
 */
public class TestAdminRunEmployee extends BaseTest {

	// @Test(groups = { "Barclays", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Employee BI" })
	@Title("Run Employee BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Employee")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickEmployeeLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("EmployeeSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
	}

	//@Test(groups = { "Barclays", "GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Employee BI save Data View" })
	@Title("Run Employee BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Employee")
	public void test_volsaveview() throws Exception {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickEmployeeLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("EmployeeView");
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

	@Test(groups = { "Barclays", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Employee BI" })
	@Title("Run Employee BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Employee")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickEmployeeLink();
		/*bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("EmployeeView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("EmployeeSnapshot");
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

	//	@Test(groups = { "Barclays", "GUCCI" }, priority = 3)
	@Features("BI Reports")
	@Stories({ "Employee BI Verify Data Based On Filter" })
	@Title("Employee BI Verify Data Based On Filter")
	@Description("This is Employee BI Verify Data Based On Filter")
	public void test_VerifyDataInEmployeeBIBasedOnFilter(@Parameter Map<String, String> data)
			throws InterruptedException {
		Overview overviewPage = new Overview(driver);
		overviewPage.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickEmployeeLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.setOptionalFilter("Active");
		bihome.setSelectOption("Active ", "No");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Active", "No");
	}
}
