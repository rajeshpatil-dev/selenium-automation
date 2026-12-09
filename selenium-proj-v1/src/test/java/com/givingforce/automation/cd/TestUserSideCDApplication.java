package com.givingforce.automation.cd;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.cd.CdActiveList;
import com.givingforce.automation.pages.cd.CdApplyRecord;
import com.givingforce.automation.pages.cd.CdOverview;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestUserSideCDApplication extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestUserSideCDApplication.class);

    /*
     * Modification History : Date of change : 24-Jan-19 Usage : This method is
     * used for creating CD Application From User side Modified By : Ashwini
     * Ghuge
     */
    @Test(groups = { "Bigco", "Sanity", "CD", "Barclays" }, priority = 1, dataProvider = "getUserSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Apply for donation from user side ")
    @Stories({ "CD-Apply for donation from user side" })
    @Description("This test case is used for applying for donation from user side ")
    public void test_CDApplyForDonationFromUserSide(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.AccessablityTesting(driver, "userSideCreateCdApplication", recordPage.getCurrentPageUrl());
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(), data.get("fileName1"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        CdActiveList activeListPage = overviewPage.clickCDActiveList();
        activeListPage.clickOnApplicationLink(data.get("charityName"));
    }

    @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 3, dataProvider = "getUserSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Try to Copy donation by user ")
    @Stories({ "CD-Try to Copy donation by user" })
    @Description("This test case is used for copying donation from user side")
    public void test_CDCreateCopyUserSide(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        CdActiveList activeListPage = overviewPage.clickCDActiveList();
        activeListPage.clickOnCreateCopyLink(data.get("charityName"));
        activeListPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.AccessablityTesting(driver, "userSideEditCdApplication", recordPage.getCurrentPageUrl());
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(), data.get("fileName2"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
    }

    @Test(groups = { "Validation", "Create", "CD" }, priority = 4, dataProvider = "getUserSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Validate Blank Fields in cd application from user side ")
    @Stories({ "CD-Validate Blank Fields in cd application from user side" })
    @Description("This test case is used for Validating blank fields in cd application from user side")
    public void test_validateBlankFields(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.clickOnContinueBtn();
        recordPage.validateCharityName("Please choose an organisation you wish to support");
        recordPage.validateDescription("Please provide a description  Background of the Beneficiary");
        recordPage.validateExpectedPaymentDate("Please enter expected payment date");
    }

    @Test(groups = { "Validation", "Create", "CD" }, priority = 5, dataProvider = "getUserSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Validate Expected Payment date in cd application from user side ")
    @Stories({ "CD-Validate Expected Payment date in cd application from user side" })
    @Description("This test case is used for Validating Expected Payment date in cd application from user side")
    public void test_validateExpectedPaymentDate(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.checkInvalidDate("aaaaaaaa", "expected_payment_date");
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.validateExpectedPaymentDate("Please enter expected payment date in valid format");
    }

    @Test(groups = { "Validation", "Create", "CD" }, priority = 6, dataProvider = "getUserSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Validate Donation amount in cd application from user side ")
    @Stories({ "CD-Validate Donation amount in cd application from user side" })
    @Description("This test case is used for Validating Donation amount in cd application from user side")
    public void test_validateDonationAmount(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), "-2");
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.validateDonationAmount("Please enter donated amount value greater than 0.");
    }

    @DataProvider(name = "getUserSideTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCDTestDate() + "UserSideCDData.xlsx");
    }
}
