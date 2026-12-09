/**
 *
 */
package com.givingforce.automation.bi;

import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.bi.BIHome;
import com.givingforce.automation.pages.bi.MySnapshot;
import com.givingforce.automation.pages.bi.PublishedSnapshots;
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
public class TestAdminRunVolSkillsBI extends BaseTest {

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 1)
	@Features("BI Reports")
	@Stories({ "Volunteering Skill BI" })
	@Title("Run Volunteering Skill BI Report and Save, publish & View snapshot")
	@Description("This is Save, publish & View snapshot for Volunteering Skill")
	public void test_volsavesanpshot() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSkillsLink();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.clickRunViewButton();
		bihome.selectAllField();
		String snap = bihome.getUniqueStringData("VolSkillSnapshot");
		bihome.clickSaveSnapshotButton(snap);
		MySnapshot snapshot = bihome.clickMySnapshotsLink();
		snapshot.searchMySnapsShot(snap);
		snapshot.publishSnapshot();
		PublishedSnapshots publishedsnap = bihome.clickPublishedSnapshotsLink();
		publishedsnap.searchPublishedSnapshot(snap);
		publishedsnap.viewSnapshot();
		publishedsnap.verifyReportOnSnapshot();

	}

	@Test(groups = { "Barclays", "YBS", "HSBC", "Britishgas", "ELC", "RBS", "GUCCI" }, priority = 2)
	@Features("BI Reports")
	@Stories({ "Volunteering Skill Verify Data View" })
	@Title("Run Volunteering Skill BI Report and Verify Data View with optional filter")
	@Description("This is Verify Data View for Volunteering Skill with optional filter")
	public void test_volsaveview() throws Exception {
		Overview overviewPagea = new Overview(driver);
		overviewPagea.signOut();
		new Login(driver).doLogIn("sadmin", "sadmin");
		Overview overviewPage = new Overview(driver);
		overviewPage.switchToAdmin();
		BIHome bihome = overviewPage.clickReportsLink();
		bihome.clickBusinessIntelligenceHomeLink();
		bihome.clickVolunteeringSkillsLink();
		bihome.setVolApplicationAllCheckboxField();
		bihome.setCharityDetailsCheckboxField();
		bihome.setVolContactCheckField();
		bihome.setVolunteeringOpportunityCheckboxField();
		bihome.setEmployeeDetailCheckboxField();
		bihome.setCharityAddressCheckboxField();
		bihome.setEmployeeInformationCheckboxField();
		bihome.setHoursCheckboxField();
		bihome.setOptionalFilter("Is team opportunity?");
		bihome.setSelectOption("Is Anonymous ", "Individual");
		bihome.setOptionalFilter("Is Virtual?");
		bihome.setSelectOption("Is Virtual?", "Yes");
		bihome.setOptionalFilter("Time of day");
		bihome.setSelectOption("Time of day", "All day");
		bihome.clickRunViewButton();
		bihome.selectAllField();
		bihome.getTable();
		bihome.verifyColumnValues("Is Anonymous ", "Individual");
		bihome.verifyColumnValues("Is Virtual? ", "Yes");
		bihome.verifyColumnValues("Time of day", "All day");
	}

}
