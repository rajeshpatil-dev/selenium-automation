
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
public class TestAdminRunAdminWithOrgLevel extends BaseTest {
    @Test(groups = { "Barclays" }, priority = 1)
    @Features("BI Reports")
    @Stories({ "Admin BI" })
    @Title("Run Admin With OrgLevelLink BI Report and Save, publish & View snapshot")
    @Description("This is Save, publish & View snapshot for AdminWithOrgLevelLink")
    public void test_volsavesanpshotandview() throws Exception {
        Overview overviewPagea = new Overview(driver);
        overviewPagea.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        BIHome bihome = overviewPage.clickReportsLink();
        bihome.clickBusinessIntelligenceHomeLink();
        bihome.clickAdminWithOrgLevelLink();
        bihome.clickRunViewButton();
        bihome.selectAllField();
        String viewname = bihome.getUniqueStringData("AdminWithOrgLevelLinkView");
        bihome.clickSaveViewButton(viewname);
        Thread.sleep(5000);
        String snap = bihome.getUniqueStringData("AdminWithOrgLevelLinkSnapshot");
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
}
