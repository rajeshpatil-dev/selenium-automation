package com.givingforce.automation.vol;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.vol.AdminVolTest;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class AdminSideTestCase extends BaseTest {

    @Test(groups = { "Bigco", "Admin", "Create" }, priority = 1, dataProvider = "getTestOpenIndData")
    @Features("Volunteering")
    @Stories({ "Create Program Limit" })
    @Title("Admin side create Program Limit")
    @Description("This test case is used for creating Admin side create Program Limit")
    public void test_createProgramLimit(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnLimit();
        adminPage.enterLimitData("50000000000", "50000000000", "50000000000", "50000000000", "50000000000");
        adminPage.clickOnUpdateLimit();
    }

    @DataProvider(name = "getTestOpenIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "OpenIndividual.xlsx");
    }

}
