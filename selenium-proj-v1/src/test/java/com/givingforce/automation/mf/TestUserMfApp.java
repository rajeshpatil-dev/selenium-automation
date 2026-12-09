
package com.givingforce.automation.mf;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.mf.MfOverview;
import com.givingforce.automation.pages.mf.UserSideMfApp;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestUserMfApp extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestUserMfApp.class);

    @Test(groups = { "Bigco", "MF" }, priority = 1, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for creating matching application from user side" })
    @Title("Create MF Application From User Side")
    @Description("This Test Case is for creating matching application from user side")
    public void test_CreateMFApplicationFromUserSide(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        MailClient mail = new MailClient();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        applicationPage.enterEventName(data.get("eventName"));
        applicationPage.SelectDate("eventDts", applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.AccessablityTesting(driver, "createUserSidemfApplication", applicationPage.getCurrentPageUrl());
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.executeFileToGetCss(applicationPage.getCurrentPageUrl(),
                "D:\\Appium\\createUsersidemfApp.json");
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        mail.validateEMailLog(applicationPage.getUserPrefMailID(applicationPage.getLoggedInUserID()) + ":MF-45");
    }

    @Test(groups = { "Bigco", "MF" }, priority = 2, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for editing matching application from user side" })
    @Title("Edit MF Application From User Side")
    @Description("This Test Case is for editing matching application from user side")
    public void test_EditMFApplication(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        System.out.println(applicationPage.getNoOfdays());
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate("eventDts", applicationPage.getCurrentDate(applicationPage.getNoOfdays()));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.clickOnYourApplicationLink();
        applicationPage.clickOnApplicationLink(eventName);
        applicationPage.enterCharityName(data.get("charityName2"));
        applicationPage.enterEventName(data.get("eventName2"));
        applicationPage.SelectDate("eventDts", applicationPage.getCurrentDate(5));
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.AccessablityTesting(driver, "editUserSidemfApplication", applicationPage.getCurrentPageUrl());
        applicationPage.executeFileToGetCss(applicationPage.getCurrentPageUrl(), "D:\\Appium\\editUsersidemfApp.json");
        applicationPage.clickOnContinue();
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
    }

    @DataProvider(name = "getMfAppTestData")
    public Object[][] getMFTestData() throws IOException {
        return Util.getTestData(BasePage.getMFTestData() + "MfApplicationData.xlsx");
    }
}
