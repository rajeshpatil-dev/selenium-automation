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
public class TestAdminRunPayrollLogBI extends BaseTest{


	//	@Test(groups = { "Barclays","YBS","ELC"}, priority = 1)
	@Features("BI Reports")
	@Stories({ "Payroll Log BI" })
	@Title("Run Payroll Log BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Payroll Log")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickPayrollLogLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setPayrollDepartmentCheckboxField();
		bihome.setPayrollDonationCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("PayrollLogSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();
	}

	//@Test(groups = { "Barclays","YBS","ELC" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Payroll Log BI save Data View" })
	@Title("Run Payroll Log BI Report and Save, publish & View Data View")
	@Description("This is Save, publish & View Data View for Payroll Log")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickPayrollLogLink();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setPayrollDepartmentCheckboxField();
		bihome.setPayrollDonationCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("PayrollLogView");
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
	}

	@Test(groups = { "Barclays","YBS","ELC"}, priority = 1)
	@Features("BI Reports")
	@Stories({ "Payroll Log BI" })
	@Title("Run Payroll Log BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Payroll Log")
	public void test_volsavesanpshotandview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickPayrollLogLink();
		/*bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setPayrollDepartmentCheckboxField();
		bihome.setPayrollDonationCheckboxField();*/
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String viewname = bihome.getUniqueStringData("PayrollLogView");
		bihome.clickSaveViewButton(viewname);
		Thread.sleep(5000);
		String snap = bihome.getUniqueStringData("PayrollLogSnapshot");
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


	//	@Test(groups = { "Barclays","YBS","ELC"}, priority = 3)
	@Features("BI Reports")
	@Stories({ "Payroll Log BI save Data View" })
	@Title("Run Payroll Log BI Report and Verify Data View")
	@Description("This is Verify Data View for Payroll Log")
	public void test_VerifyData() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickPayrollLogLink();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setPayrollDepartmentCheckboxField();
		bihome.setPayrollDonationCheckboxField();
		bihome.setOptionalFilter("Deduction Type");
		bihome.setSelectOption("Deduction Type", "PD");
		bihome.setOptionalFilter("Active");
		bihome.setSelectOption("Active", "Yes");
		bihome.setOptionalFilter("Payroll Start Date");
		bihome.setDateOption("Payroll Start Date", "Equals", "6/Feb/2019");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Deduction Type", "PD");
		bihome.verifyColumnValues("Active", "Y");
		bihome.verifyColumnValues("Payroll Start Date", "6/Feb/2019");
	}

}
