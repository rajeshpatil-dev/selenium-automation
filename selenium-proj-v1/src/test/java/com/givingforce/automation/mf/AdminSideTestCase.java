package com.givingforce.automation.mf;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.mf.AdminLimit;
import com.givingforce.automation.pages.mf.MfOverview;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class AdminSideTestCase extends BaseTest {
    /*
     * Modification History : Usage : This method is used for creating limits
     * from admin-side in MF module Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "MF", "Admin", "Barclays", "ELC", "YBS" }, priority = 1, dataProvider = "getMFRuleData")
    @Features("MatchedFundraising")
    @Stories({ "Create MF Program rule" })
    @Title("Admin side create MF Program rule")
    @Description("This test case is used for creating Admin side MF Program rule")
    public void test_createLimits(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.clickOnMFLimit();
        AdminLimit limitspage = new AdminLimit(driver);
        limitspage.updateEmployeeMatchingLimits(data.get("SoftLimit"), data.get("HardLimit"),
                data.get("MoneySoftLimit"), data.get("MoneyHardLimit"));
        limitspage.softLimitSetting(data.get("SoftAmountValue"), data.get("SoftAppsValue"), data.get("SoftAllEmpValue"),
                data.get("SoftFrequencyValue"));
        limitspage.hardLimitSetting(data.get("HardAmountValue"), data.get("HardAppsValue"), data.get("HardAllEmpValue"),
                data.get("HardFrequencyValue"));
        limitspage.updateSoftMFGlobalLimits(data.get("SoftLimitValue"), data.get("SoftLimitFrequencyValue"));
        limitspage.updateHardMFGlobalLimits(data.get("HardLimitValue"), data.get("HardLimitFrequencyValue"));
        limitspage.submitMFLimits(data.get("Limits_Success_Msg"));
    }

    @DataProvider(name = "getMFRuleData")
    public Object[][] getMFRuleTestData() throws IOException {
        return Util.getTestData(BasePage.getMFTestData() + "MFLimits.xlsx");
    }
}
