package com.givingforce.automation.pages.cx;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class CxOverview extends BasePage {
    Logger LOGGER = Logger.getLogger(CxOverview.class);

    public CxOverview(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(partialLinkText = "Capture")
    WebElement cxmodule;

    @Step("Opening CaptureX Module Page")
    public CxOverview openOverviewPage() throws InterruptedException {
        LOGGER.info("Clicked On CaptureX Module Link");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(cxmodule));
        cxmodule.click();
        return this;
    }

    @FindBy(css = "li >a[href='/admincx/app']")
    WebElement recordLink;

    @Step("Clicking on Records Link")
    public Records clickOnRecordslink() throws InterruptedException {
        LOGGER.info("Inside click On Records in CatpureX module");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(recordLink));
            recordLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("click On Record Link");
        }
        return new Records(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Data entry')]")
    WebElement dataEntryLink;

    @Step("Clicking on Data Entry Link")
    public DataEntry clickOnDataEntrylink() throws InterruptedException {
        LOGGER.info("Inside click On Data Entry in CatpureX module");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(dataEntryLink));
            dataEntryLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("click On Data Entry Link");
        }
        return new DataEntry(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Upload data')]")
    WebElement uploadBatchLink;

    @Step("Clicking on Upload Batch Link")
    public UploadData clickOnUploadBatchlink() throws InterruptedException {
        LOGGER.info("Inside click On Data Entry in CatpureX module");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(uploadBatchLink));
            uploadBatchLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("click On Upload Batch Link");
        }
        return new UploadData(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Your records')]")
    WebElement yourRecordLink;

    @Step("Clicking on Your Record Link From Employee Side")
    public ActiveList clickOnYourRecordslink() throws InterruptedException {
        LOGGER.info("Inside click On Your Record in CatpureX module From Employee Side");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(yourRecordLink));
            yourRecordLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("Your Record Link");
        }
        return new ActiveList(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Completed/Cancelled')]")
    WebElement cancelledRecordLink;

    @Step("Clicking on Completed/Cancelled Link From Employee Side")
    public CancelledList clickOnCancelledOrCompletelink() throws InterruptedException {
        LOGGER.info("Inside click On Completed/Cancelled in CatpureX module From Employee Side");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(cancelledRecordLink));
            cancelledRecordLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("cancelledRecordLink");
        }
        return new CancelledList(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Rules')]")
    WebElement ruleLink;

    @Step("Clicking on Records Link")
    public Records clickOnRulelink() throws InterruptedException {
        LOGGER.info("Inside click On Rule in CatpureX module");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(ruleLink));
            ruleLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("click On Rule Link");
        }
        return new Records(driver);
    }

}
